package com.example.jdk21_testspringaidemo.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class KnowledgeTools {
    @Tool(description = "查询内部产品知识库")
    public String searchKnowledge(@ToolParam(description = "查询关键词") String keyword) {
        // 这里可以替换成数据库查询、向量检索、内部 API 调用
        return "关键词[" + keyword + "]对应的内部知识结果";
    }
}
