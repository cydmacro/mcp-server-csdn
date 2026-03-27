package cn.bugstack.mcp.server.csdn.infrastructure.gateway;


import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.SaveArticleRequestDTO;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.SaveArticleResponseDTO;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/**
 * CSDN 文章操作服务接口 (Retrofit 封装)
 */
public interface ICSDNService {

    // CSDN API 的基础 URL
    String BASE_URL = "https://bizapi.csdn.net/";

    /**
     * 保存或发布 CSDN 文章
     *
     * @param cookie      用户的 Cookie 字符串，包含认证信息
     * @param requestBody 请求体 DTO，包含文章内容和设置
     * @return Retrofit Call 对象，用于执行异步或同步请求
     */
    @POST("blog-console-api/v3/mdeditor/saveArticle")
    @Headers({
            "accept: */*",
            "accept-language: zh-CN,zh;q=0.9",
            "content-type: application/json",
            // --- 从 curl 复制的静态 Headers (Cookie 通过参数动态传入) ---
            "dnt: 1",
            "origin: https://editor.csdn.net",
            "priority: u=1, i",
            "referer: https://editor.csdn.net/",
            // User-Agent 和 sec-ch-ua* 可能需要根据实际情况调整或保持最新
            "sec-ch-ua: \"Not(A:Brand\";v=\"99\", \"Google Chrome\";v=\"133\", \"Chromium\";v=\"133\"",
            "sec-ch-ua-mobile: ?0",
            "sec-ch-ua-platform: \"macOS\"",
            "sec-fetch-dest: empty",
            "sec-fetch-mode: cors",
            "sec-fetch-site: same-site",
            "user-agent: Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36",
            // --- 警告: x-ca-* Headers ---
            // 这些 Header (x-ca-key, x-ca-nonce, x-ca-signature, x-ca-signature-headers)
            // 通常与阿里云 API 网关或其他网关的签名认证有关。
            // 'x-ca-nonce' 每次请求应该是唯一的。
            // 'x-ca-signature' 是基于 nonce、key、请求方法、路径、参数等计算出来的签名。
            // 直接硬编码 curl 中的值可能很快失效或仅对特定用户/会话有效。
            // 在生产环境中，需要根据 CSDN 的 API 要求动态生成这些值。
            // 此处为了演示，暂时使用 curl 中提供的值。
            // x-ca-key, x-ca-nonce, x-ca-signature 需要动态生成
            // 参考 CSDN API 网关签名机制，请勿硬编码
            "x-ca-key: YOUR_CA_KEY",
            "x-ca-nonce: DYNAMIC_NONCE",
            "x-ca-signature: DYNAMIC_SIGNATURE",
            "x-ca-signature-headers: x-ca-key,x-ca-nonce"
    })
    Call<SaveArticleResponseDTO> saveArticle(
            @Header("Cookie") String cookie, // 使用 @Header 注解动态传入 Cookie
            @Body SaveArticleRequestDTO requestBody // 使用 @Body 注解传入请求体
    );

}