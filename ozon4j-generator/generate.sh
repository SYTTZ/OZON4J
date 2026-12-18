#!/usr/bin/env bash
# 重新生成 ozon4j-model（POJO/Enum）与 ozon4j-core（client 子 Service + 门面）。
#
# 用法（任意目录）：
#   ./ozon4j-generator/generate.sh                 # 生成 Seller API（默认，中文版）
#   ./ozon4j-generator/generate.sh --performance   # 生成 Performance 营销 API
#   ./ozon4j-generator/generate.sh --lotmi         # 生成 LOTMI 卖家 API
#   ./ozon4j-generator/generate.sh --models-only   # 只生成模型
#   ./ozon4j-generator/generate.sh --dry-run       # 只看统计，不写文件
# 其它参数原样传给 GeneratorMain。
# 环境变量：OZON_SPEC=ozon|lotmi 选择文档来源（默认 ozon）。
set -euo pipefail

here="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
root="$(dirname "$here")"
cd "$root"

# 定位 Maven：优先环境变量 MVN，其次命令行上能找到的，最后尝试 IDE 自带的 Maven（macOS）
if [ -n "${MVN:-}" ]; then
  :
elif command -v mvn >/dev/null 2>&1; then
  MVN="$(command -v mvn)"
elif [ -x "/Applications/IntelliJ IDEA.app/Contents/plugins/maven/lib/maven3/bin/mvn" ]; then
  MVN="/Applications/IntelliJ IDEA.app/Contents/plugins/maven/lib/maven3/bin/mvn"
else
  echo "找不到 mvn，请安装 Maven 或设置环境变量 MVN=/path/to/mvn" >&2
  exit 1
fi
echo "使用 Maven：$MVN"

echo "[1/2] 编译生成器..."
"$MVN" -q -o -am -pl ozon4j-generator compile -DskipTests 2>/dev/null \
  || "$MVN" -q -am -pl ozon4j-generator compile -DskipTests

# 生成器运行时只需要 Jackson：从本机 Maven 仓库直接取 jar，避免依赖 dependency-plugin
echo "[2/2] 生成代码"
cp_file="$here/target/generator-classpath.txt"
repo="$(awk -F'[<>]' '/<localRepository>/{print $3; exit}' "$HOME/.m2/settings.xml" 2>/dev/null || true)"
repo="${repo:-$HOME/.m2/repository}"
jar() { ls "$repo"/com/fasterxml/jackson/core/"$1"/2.17.1/"$1"-2.17.1.jar 2>/dev/null | head -1; }
: > "$cp_file"
for a in jackson-databind jackson-core jackson-annotations; do
  j="$(jar "$a")"
  if [ -z "$j" ]; then
    echo "找不到 $a，请先执行：mvn -am -pl ozon4j-generator compile" >&2
    exit 1
  fi
  printf '%s:' "$j" >> "$cp_file"
done

# 解析 --performance / --lotmi 开关（消费掉，不传给 GeneratorMain）
spec="${OZON_SPEC:-ozon}"
mode="seller"
args=()
for a in "$@"; do
  case "$a" in
    --performance) mode="performance" ;;
    --lotmi) spec="lotmi" ;;
    *) args+=("$a") ;;
  esac
done

res="$here/src/main/resources"
if [ "$mode" = "performance" ]; then
  # Performance API：独立包前缀，避免与 Seller 的 model 包冲突
  java -cp "$here/target/classes:$(cat "$cp_file")" \
       io.github.syttz.ozon4j.generator.GeneratorMain \
       --input  "$res/$spec/performance.json" \
       --output ozon4j-model/src/main/java \
       --package io.github.syttz.ozon4j.model.performance \
       --client-output  ozon4j-core/src/main/java \
       --client-package io.github.syttz.ozon4j.performance \
       --support-package io.github.syttz.ozon4j.core.impl \
       "${args[@]}"
else
  java -cp "$here/target/classes:$(cat "$cp_file")" \
       io.github.syttz.ozon4j.generator.GeneratorMain \
       --input  "$res/$spec/seller.zh-CN.json" \
       --output ozon4j-model/src/main/java \
       --package io.github.syttz.ozon4j.model \
       --client-output  ozon4j-core/src/main/java \
       --client-package io.github.syttz.ozon4j.core \
       "${args[@]}"
fi
