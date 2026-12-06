package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于快递信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryCourier {

    /**
     * 这是一间公寓.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("apartment")
    private String apartment;

    /**
     * 城市.
     *
     * 长度：最多 500 个字符。
     */
    @JsonProperty("city")
    private String city;

    /**
     * 评论.
     *
     * 长度：最多 1000 个字符。
     */
    @JsonProperty("comment")
    private String comment;

    @JsonProperty("coordinates")
    private CourierCoordinates coordinates;

    /**
     * 现在,我在这个国家.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("country")
    private String country;

    /**
     * 进口.
     *
     * 长度：最多 10 个字符。
     */
    @JsonProperty("entrance")
    private String entrance;

    /**
     * 楼层.
     *
     * 长度：最多 10 个字符。
     */
    @JsonProperty("floor")
    private String floor;

    /**
     * 房间是房间.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("house_number")
    private String houseNumber;

    /**
     * 这是一个家庭电话代码.
     *
     * 长度：最多 50 个字符。
     */
    @JsonProperty("intercom")
    private String intercom;

    /**
     * 地区.
     *
     * 长度：最多 500 个字符。
     */
    @JsonProperty("region")
    private String region;

    /**
     * 路上.
     *
     * 长度：最多 500 个字符。
     */
    @JsonProperty("street")
    private String street;

    /**
     * 标记
     *
     * 长度：最多 10 个字符。
     */
    @JsonProperty("zip_code")
    private String zipCode;
}
