package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 无法获得的原因: - {@code UNSPECIFIED}  交付可用; - {@code UNKNOWN}  不知原因; - {@code OUT_OF_STOCK}  商品已结束; - {@code BANNED_FOR_AREA}  商品已被封锁用于该领域; - {@code BANNED_FOR_LEGAL}  商品已被封锁给法人; - {@code BANNED}  商品已被封锁; - {@code BANNED_FOR_NOT_PREMIUM}  商品已被封锁给买家没有Premium订阅; - {@code DELIVERY_UNAVAILABLE} 送货不可,例如快递员过载; - {@code BANNED_FOR_INDIVIDUAL} 货物被封锁给个人; - {@code INVALID_WEIGHT} 货物重量未显示; - {@code INVALID_MULTIPLICITY} 货物不允许的重量; - {@code NOT_FOUND_POINTS_DARK_STORES} 暗区群中的点未找到; - {@code INVALID_MULTI_WAREHOUSES} 货物有不同的送货方案的订单不正确分配; - {@code MIN_PRICE} 分不过最低价格; - {@code OZONE_DELIVERY_UNAVAILABLE}  Ozon 运输不可; - {@code RFBS_DELIVERY_UNAVAILABLE}  rFBS 系统的运输不可; - {@code HACK_COURIER_TAGS}  运输方式是优先游标规则下排除的; - {@code NO_SLA}  装配规范不存在; - {@code DELIVERY_VARIANT_IS_CLOSING}  运输方式不适合; - {@code TPL_NOT_INTEGRATED}  无法返回的点; - {@code NOT_ALL_WAREHOUSES_ARE_SERVED}  运输库没有; - {@code DELIVERY_SLOTS_NOT_FOUND} 时段没有; - {@code NO_ROUTE} 路线未找到; - {@code CAPACITY_LIMIT} 时段因容量充满而被切断; - {@code PACKAGE_MAX_VOLUME_WEIGHT_RESTRICTION} 限制包裹最大体积重量; - {@code PACKAGE_MAX_WEIGHT_RESTRICTION} 限制包裹最大体积重量,以千克为数; - {@code MAX_COST_RESTRICTION} 限制订单的最大价值,包括商品的价值,它们的运输,但不包括保险收费; - {@code MIN_PACKAGE_WEIGHT_RESTRICTION} 限制包裹的最小体质量在千克里gram; - {@code MIN_COST_RESTRICTION} 限制订单的商品的最小价值在卢布里; - {@code MAX_DIMENSIONS_RESTRICTION} 限制包裹的最大尺寸在厘米; - {@code PRODUCT_TYPES_RESTRICTION} 限制订单中允许的商品类目; - {@code PRODUCT_TAGS_RESTRICTION} 限制订单中允许的商品标签; - {@code SELECTED_DELIVERY_METHOD_UNAVAILABLE} 选择的运输方式无法获得; - {@code SELECTED_DELIVERY_TIMESLOT_UNAVAILABLE} 选择的时时机不适合; - {@code MARKETPLACE_UNAVAILABLE} 订单的商品有几个市场;订单只能从1个; - {@code INVALID_PVZ_FOR_KGT} 选择的电动车不适合KGT; - {@code LEGAL_USER_PREMIUM_SPLIT}  禁止合法人购买Premium订阅; - {@code USER_ALREADY_HAS_PREMIUM} 用户已经拥有Premium订阅,并且不是礼物; - {@code WAIT_FOR_PAY_SUBSCRIPTION} 用户购买了Premium订阅,但还没有支付订单或订阅尚未进入活跃状态; - {@code ADDRESS_NOT_SET } 地址未确定; - {@code PICKUP_POINT_DISABLED}   电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动电动 - {@code DELIVERY_TYPE_FOR_PREORDER} 送货类型无法预订; - {@code CROSS_BORDER_PICKUP}  CrossBorder货物不到出货地点; - {@code ORDER_CUSTOMS_TYPES} 限制关税类型; - {@code PACKAGE_MAX_COST} 限制包裹的最高价格,考虑到货物价格和它们的送货; - {@code SUPER_ECONOM} 不可到达超级经济; - {@code ECONOM_NOT_FULL_QUANT} 不完整的量子; - {@code EMPTY_DELIVERY_METHODS} 没有可用的送货方式;
 */
public enum DeliveryCheckoutResponseUnavailableReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    UNKNOWN("UNKNOWN"),
    OUT_OF_STOCK("OUT_OF_STOCK"),
    BANNED_FOR_AREA("BANNED_FOR_AREA"),
    BANNED_FOR_LEGAL("BANNED_FOR_LEGAL"),
    BANNED("BANNED"),
    BANNED_FOR_NOT_PREMIUM("BANNED_FOR_NOT_PREMIUM"),
    DELIVERY_UNAVAILABLE("DELIVERY_UNAVAILABLE"),
    BANNED_FOR_INDIVIDUAL("BANNED_FOR_INDIVIDUAL"),
    INVALID_WEIGHT("INVALID_WEIGHT"),
    INVALID_MULTIPLICITY("INVALID_MULTIPLICITY"),
    NOT_FOUND_POINTS_DARK_STORES("NOT_FOUND_POINTS_DARK_STORES"),
    INVALID_MULTI_WAREHOUSES("INVALID_MULTI_WAREHOUSES"),
    MIN_PRICE("MIN_PRICE"),
    OZONE_DELIVERY_UNAVAILABLE("OZONE_DELIVERY_UNAVAILABLE"),
    RFBS_DELIVERY_UNAVAILABLE("RFBS_DELIVERY_UNAVAILABLE"),
    HACK_COURIER_TAGS("HACK_COURIER_TAGS"),
    NO_SLA("NO_SLA"),
    DELIVERY_VARIANT_IS_CLOSING("DELIVERY_VARIANT_IS_CLOSING"),
    TPL_NOT_INTEGRATED("TPL_NOT_INTEGRATED"),
    NOT_ALL_WAREHOUSES_ARE_SERVED("NOT_ALL_WAREHOUSES_ARE_SERVED"),
    DELIVERY_SLOTS_NOT_FOUND("DELIVERY_SLOTS_NOT_FOUND"),
    NO_ROUTE("NO_ROUTE"),
    CAPACITY_LIMIT("CAPACITY_LIMIT"),
    PACKAGE_MAX_VOLUME_WEIGHT_RESTRICTION("PACKAGE_MAX_VOLUME_WEIGHT_RESTRICTION"),
    PACKAGE_MAX_WEIGHT_RESTRICTION("PACKAGE_MAX_WEIGHT_RESTRICTION"),
    MAX_COST_RESTRICTION("MAX_COST_RESTRICTION"),
    MIN_PACKAGE_WEIGHT_RESTRICTION("MIN_PACKAGE_WEIGHT_RESTRICTION"),
    MIN_COST_RESTRICTION("MIN_COST_RESTRICTION"),
    MAX_DIMENSIONS_RESTRICTION("MAX_DIMENSIONS_RESTRICTION"),
    PRODUCT_TYPES_RESTRICTION("PRODUCT_TYPES_RESTRICTION"),
    PRODUCT_TAGS_RESTRICTION("PRODUCT_TAGS_RESTRICTION"),
    SELECTED_DELIVERY_METHOD_UNAVAILABLE("SELECTED_DELIVERY_METHOD_UNAVAILABLE"),
    SELECTED_DELIVERY_TIMESLOT_UNAVAILABLE("SELECTED_DELIVERY_TIMESLOT_UNAVAILABLE"),
    MARKETPLACE_UNAVAILABLE("MARKETPLACE_UNAVAILABLE"),
    INVALID_PVZ_FOR_KGT("INVALID_PVZ_FOR_KGT"),
    LEGAL_USER_PREMIUM_SPLIT("LEGAL_USER_PREMIUM_SPLIT"),
    USER_ALREADY_HAS_PREMIUM("USER_ALREADY_HAS_PREMIUM"),
    WAIT_FOR_PAY_SUBSCRIPTION("WAIT_FOR_PAY_SUBSCRIPTION"),
    ADDRESS_NOT_SET("ADDRESS_NOT_SET"),
    PICKUP_POINT_DISABLED("PICKUP_POINT_DISABLED"),
    LEGAL_PREORDER("LEGAL_PREORDER"),
    DELIVERY_TYPE_FOR_PREORDER("DELIVERY_TYPE_FOR_PREORDER"),
    CROSS_BORDER_PICKUP("CROSS_BORDER_PICKUP"),
    ORDER_CUSTOMS_TYPES("ORDER_CUSTOMS_TYPES"),
    PACKAGE_MAX_COST("PACKAGE_MAX_COST"),
    SUPER_ECONOM("SUPER_ECONOM"),
    ECONOM_NOT_FULL_QUANT("ECONOM_NOT_FULL_QUANT"),
    EMPTY_DELIVERY_METHODS("EMPTY_DELIVERY_METHODS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryCheckoutResponseUnavailableReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryCheckoutResponseUnavailableReasonEnum fromValue(String value) {
        for (DeliveryCheckoutResponseUnavailableReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
