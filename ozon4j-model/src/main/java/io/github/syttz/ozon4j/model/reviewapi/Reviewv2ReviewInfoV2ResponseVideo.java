package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Reviewv2ReviewInfoV2ResponseVideo {

    /**
     * 它们是高的.
     */
    @JsonProperty("height")
    private Long height;

    /**
     * 视频预览链接.
     */
    @JsonProperty("preview_url")
    private String previewUrl;

    /**
     * 链接到一个短视频.
     */
    @JsonProperty("short_video_preview_url")
    private String shortVideoPreviewUrl;

    /**
     * 链接到视频.
     */
    @JsonProperty("url")
    private String url;

    /**
     * 纬度.
     */
    @JsonProperty("width")
    private Long width;
}
