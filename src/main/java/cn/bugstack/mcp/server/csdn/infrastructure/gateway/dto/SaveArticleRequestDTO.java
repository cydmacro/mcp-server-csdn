package cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto;

/**
 * @ClassNAME SaveArticleRequestDTO
 * @Description TODO
 * @Date 2025/4/7 02:02
 * @Author cyd
 * @Version 1.0
 */

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@Builder // 使用 Builder 模式方便创建对象
@NoArgsConstructor
@AllArgsConstructor
public class SaveArticleRequestDTO {
    private String title;
    private String markdowncontent;
    private String content;
    private String readType; // 例如: "public"
    private String level;    // 例如: "0"
    private String tags;     // 例如: "Java面试,后端" (逗号分隔)
    private int status;      // 例如: 0 (0: 公开, 2: 草稿)
    private String categories; // 通常为空或特定分类ID
    private String type;     // 例如: "original", "reprint", "translated"
    private String original_link; // 如果 type 是 'reprint' 则需要
    private boolean authorized_status; // 原创时通常为 false
    private String Description; // 注意 curl 中是大写 'D'
    private String resource_url;
    private String not_auto_saved; // 例如: "1"
    private String source; // 例如: "pc_mdeditor"
    private List<String> cover_images; // 通常为空列表 []
    private int cover_type; // 例如: 1
    private int is_new;     // 例如: 1
    private int vote_id;    // 例如: 0
    private String resource_id;
    private String pubStatus; // 例如: "publish" (发布), "draft" (草稿)
    private int sync_git_code; // 例如: 0
}