package cn.bugstack.mcp.server.csdn.test;

import cn.bugstack.mcp.server.csdn.infrastructure.gateway.ICSDNService;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.SaveArticleRequestDTO;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.SaveArticleResponseDTO;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit4.SpringRunner;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringRunner.class)
@SpringBootTest

//@Slf4j // 使用 Slf4j 记录日志
//@SpringBootTest // 加载 Spring Boot 上下文进行测试
public class ApiTest {

    private final Logger log = LoggerFactory.getLogger(ApiTest.class);


    // 注入 Spring 上下文，用于检查 Bean 是否存在
    @Autowired
    private ApplicationContext context;

    @Autowired // 确认自动注入注解存在
    private ICSDNService icsdnService; // 确认类型匹配

    @BeforeEach
        // JUnit 5 初始化方法
    void setUp() {
        log.info("检查 ICSDNService Bean 是否已注入...");
        assertNotNull(icsdnService, "ICSDNService Bean 未能注入！检查 Spring 配置和组件扫描。");
        // 也可以检查 Bean 是否在上下文中
        boolean containsBean = context.containsBean("icsdnService");
        log.info("Spring Context 是否包含 'icsdnService' Bean: {}", containsBean);
        assertTrue(containsBean, "'icsdnService' Bean 不在 Spring Context 中！");
        log.info("ICSDNService Bean 注入成功！");
    }




    @Test
    public void testSaveArticle() {
        // Cookie 从环境变量或配置文件获取，不要硬编码
        // 实际使用时设置环境变量 CSDN_COOKIE
        String testCookie = System.getenv("CSDN_COOKIE") != null
                ? System.getenv("CSDN_COOKIE")
                : "YOUR_CSDN_COOKIE_HERE";

        // 构建请求体 - 使用 Builder 模式
        SaveArticleRequestDTO requestDTO = SaveArticleRequestDTO.builder()
                .title("Retrofit测试文章标题-" + System.currentTimeMillis()) // 添加时间戳避免重复
                .markdowncontent("这是使用 Retrofit 测试发布的 **Markdown** 内容。")
                .content("<p>这是使用 Retrofit 测试发布的 <strong>HTML</strong> 内容。</p>") // Markdown 转 HTML 通常由前端或后端处理
                .readType("public")
                .level("0")
                .tags("Java,Retrofit,测试") // 标签用逗号分隔
                .status(0) // 0: 公开, 2: 草稿
                .categories("") // 保持为空或指定分类
                .type("original") // 文章类型
                .authorized_status(false)
                .Description("这是文章摘要/描述。") // 注意大写 D
                .not_auto_saved("1")
                .source("pc_mdeditor") // 来源
                .cover_images(Collections.emptyList()) // 空的封面图片列表
                .cover_type(1)
                .is_new(1)
                .vote_id(0)
                .pubStatus("publish") // publish: 直接发布, draft: 保存为草稿
                .sync_git_code(0)
                .build();

        log.info("准备调用 CSDN saveArticle API...");
        log.info("请求体: {}", requestDTO); // 打印请求体（可选）

        // 创建 Retrofit Call 对象
        Call<SaveArticleResponseDTO> call = icsdnService.saveArticle(testCookie, requestDTO);

        try {
            // 执行同步请求 (在测试中通常使用同步执行)
            // 异步执行使用 call.enqueue(...)
            Response<SaveArticleResponseDTO> response = call.execute();

            // 检查 HTTP 响应是否成功 (状态码 2xx)
            assertTrue(response.isSuccessful(), "API 请求失败，HTTP 状态码: " + response.code());

            // 获取响应体
            SaveArticleResponseDTO responseBody = response.body();

            // 断言响应体不为空
            assertNotNull(responseBody, "响应体为空");

            log.info("CSDN API 响应: {}", responseBody);

            // 断言业务状态码 (CSDN 成功码通常是 200)
            assertEquals(200, responseBody.getCode(), "CSDN 返回业务错误码: " + responseBody.getCode() + ", 消息: " + responseBody.getMsg());

            // 断言响应数据不为空，并且包含关键信息
            assertNotNull(responseBody.getData(), "响应数据(data)为空");
            assertNotNull(responseBody.getData().getId(), "响应数据中文章 ID 为空");
            assertTrue(responseBody.getData().getId() > 0, "响应数据中文章 ID 无效");
            assertNotNull(responseBody.getData().getUrl(), "响应数据中文章 URL 为空");

            log.info("文章发布/保存成功！文章 ID: {}, URL: {}", responseBody.getData().getId(), responseBody.getData().getUrl());

        } catch (IOException e) {
            log.error("调用 CSDN API 时发生 IO 异常", e);
            fail("测试执行时发生 IO 异常: " + e.getMessage()); // 标记测试失败
        } catch (Exception e) {
            log.error("测试执行时发生未知异常", e);
            fail("测试执行时发生未知异常: " + e.getMessage()); // 标记测试失败
        }
    }


}
