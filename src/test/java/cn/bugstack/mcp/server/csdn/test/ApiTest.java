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
        // --- 警告：硬编码的 Cookie ---
        // 这个 Cookie 是从你的 curl 命令中复制的，它会过期！
        // 在实际应用中，你需要通过登录流程动态获取有效的 Cookie。
//        String testCookie = "dc_sid=21f5bb4de98e88049f5292ae3593f70b; fid=20_48032897523-1743237693494-081936; uuid_tt_dd=11_22498201076-1743237693495-184730; dc_session_id=11_1743237693495.122370; c_first_ref=default; c_first_page=https%3A//editor.csdn.net/md/%3Fnot_checkout%3D1%26spm%3D1000.2115.3001.5352; c_dsid=11_1743237693496.168400; c_segment=10; c_page_id=default; loginbox_strategy=%7B%22taskId%22%3A349%7D; SESSION=c25265f3-b98f-477c-9bb2-fba89ede5d12; Hm_lvt_6bcd52f51e9b3dce32bec4a3997715ac=1743237695; HMACCOUNT=BF81B60489032C87; creative_btn_mp=1; hide_login=1; UserName=weixin_46755643; UserInfo=023fca3559d24cbabca34a712d75f1d0; UserToken=023fca3559d24cbabca34a712d75f1d0; UserNick=%E5%B0%8F%E5%82%85%E5%93%A5%E7%9A%84%E7%A0%81%E4%BB%94; AU=1C3; UN=weixin_46755643; BT=1743237720298; p_uid=U010000; creativeSetApiNew=%7B%22toolbarImg%22%3A%22https%3A//img-home.csdnimg.cn/images/20231011044944.png%22%2C%22publishSuccessImg%22%3A%22https%3A//img-home.csdnimg.cn/images/20240229024608.png%22%2C%22articleNum%22%3A0%2C%22type%22%3A0%2C%22oldUser%22%3Afalse%2C%22useSeven%22%3Atrue%2C%22oldFullVersion%22%3Afalse%2C%22userName%22%3A%22weixin_46755643%22%7D; csdn_newcert_weixin_46755643=1; c_pref=https%3A//editor.csdn.net/; c_ref=https%3A//mp.csdn.net/mp_blog/creation/success/146694967; log_Id_pv=8; Hm_lpvt_6bcd52f51e9b3dce32bec4a3997715ac=1743237915; dc_tos=stvmzg; log_Id_view=199; log_Id_click=12";
        String testCookie ="uuid_tt_dd=10_19292669000-1739979090981-643160; fid=20_35332296314-1739979091585-097230; c_adb=1; UserName=chenzihong_gcx; UserInfo=15f3d3f1df134ea187b077ed819dcde3; UserToken=15f3d3f1df134ea187b077ed819dcde3; UserNick=chenzihong_gcx; AU=F64; UN=chenzihong_gcx; BT=1739979526792; p_uid=U010000; csdn_newcert_chenzihong_gcx=1; c_ab_test=1; _clck=1jsgvwi%7C2%7Cfuu%7C0%7C1876; _gid=GA1.2.74378189.1743911907; _ga=GA1.2.1962942711.1739979094; _ga_7W1N0GEY1P=GS1.1.1743911906.38.1.1743912580.60.0.0; c_segment=8; dc_sid=2e02bb6918015aafd4c276c7c959dc2f; Hm_lvt_6bcd52f51e9b3dce32bec4a3997715ac=1743383966,1743911904,1743912391,1743947558; HMACCOUNT=54BF7B5294ECCFAD; dc_session_id=10_1743960212460.572079; c-sidebar-collapse=0; c_page_id=default; _clsk=1e0e56a%7C1743960223894%7C1%7C0%7Ci.clarity.ms%2Fcollect; c_first_ref=articles.zsxq.com; c_first_page=https%3A//editor.csdn.net/md/; c_dsid=11_1743960344546.678797; c_pref=https%3A//editor.csdn.net/; c_ref=https%3A//mp.csdn.net/mp_blog/creation/success/147033317; log_Id_pv=13; Hm_lpvt_6bcd52f51e9b3dce32bec4a3997715ac=1743960533; dc_tos=sub4kz; log_Id_view=414; log_Id_click=25";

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
