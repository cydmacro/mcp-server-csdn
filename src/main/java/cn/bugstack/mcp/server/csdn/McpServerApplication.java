package cn.bugstack.mcp.server.csdn;

import cn.bugstack.mcp.server.csdn.infrastructure.gateway.ICSDNService;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class McpServerApplication {

    private static final Logger log = LoggerFactory.getLogger(McpServerApplication.class);


    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }

    @Bean
    public OkHttpClient okHttpClient() {
        log.info(">>> 创建 OkHttpClient Bean..."); // 添加日志确认 Bean 创建
        return new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
    }

    @Bean
    public ICSDNService icsdnService(OkHttpClient okHttpClient) { // 确保 OkHttpClient 被正确注入
        log.info(">>> 创建 ICSDNService Bean..."); // 添加日志确认 Bean 创建
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(ICSDNService.BASE_URL)
                .client(okHttpClient) // 确认 client 被设置
                .addConverterFactory(GsonConverterFactory.create()) // 确认转换器被添加
                .build();

        ICSDNService service = retrofit.create(ICSDNService.class);
        log.info(">>> ICSDNService Bean 创建完成: {}", service != null);
        return service;
    }
}
