package cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassNAME SaveArticleResponseDTO
 * @Description TODO
 * @Date 2025/4/7 02:04
 * @Author cyd
 * @Version 1.0
 */

@Data
@NoArgsConstructor
public class SaveArticleResponseDTO {
    private int code;
    private String traceId;
    private ResponseData data;
    private String msg;

    @Data
    @NoArgsConstructor
    public static class ResponseData {
        private String url;
        private long id; // 使用 long 类型防止 ID 过大溢出
        private String qrcode;
        private String title;
        private String description;
    }
}