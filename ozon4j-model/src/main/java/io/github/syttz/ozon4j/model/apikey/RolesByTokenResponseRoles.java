package io.github.syttz.ozon4j.model.apikey;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RolesByTokenResponseRoles {

    /**
     * 角色的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 能使用的方法.
     */
    @JsonProperty("methods")
    private List<String> methods;
}
