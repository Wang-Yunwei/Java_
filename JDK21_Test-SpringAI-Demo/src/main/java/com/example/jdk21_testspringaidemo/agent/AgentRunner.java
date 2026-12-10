package com.example.jdk21_testspringaidemo.agent;

import com.example.jdk21_testspringaidemo.tool.KnowledgeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;

public class AgentRunner implements ApplicationRunner {

    private final ChatClient chatClient;

    private final KnowledgeTools knowledgeTools;

    public AgentRunner(ChatClient.Builder builder, KnowledgeTools knowledgeTools) {
        this.chatClient = builder.build();
        this.knowledgeTools = knowledgeTools;
    }

    /**
     * 执行流程:
     * <p>
     * 用户提问
     * ↓
     * 模型判断是否需要调用工具
     * ↓
     * Spring AI 调用 @Tool 方法
     * ↓
     * 工具结果回填给模型
     * ↓
     * 模型生成最终回答
     */
    @Override
    public void run(ApplicationArguments args) throws Exception {
        String answer = chatClient.prompt()
                .user("帮我查一下 Spring Boot AI 的接入流程")
                .tools(knowledgeTools)
                .call()
                .content();

        System.out.println("Agent 回答：" + answer);
    }
}
