package com.suff.aicodemotherbackend.parser;

import com.suff.aicodemotherbackend.exception.BusinessException;
import com.suff.aicodemotherbackend.exception.ErrorCode;
import com.suff.aicodemotherbackend.model.enums.CodeGenTypeEnum;

/**
 * 代码解析器的统一调度器
 * 根据不同的代码类型（HTML / 多文件），自动选择对应的解析器去处理，对外提供一个统一的调用方法。
 * @author suff
 */
public class CodeParserExecutor {

    private static final HtmlCodeParser htmlCodeParser = new HtmlCodeParser();

    private static final MultiFileCodeParser multiFileCodeParser = new MultiFileCodeParser();

    /**
     * 执行代码解析
     *
     * @param codeContent 代码内容
     * @param codeGenType 代码生成类型
     * @return 解析结果（HtmlCodeResult 或 MultiFileCodeResult）
     */
    public static Object executeParser(String codeContent, CodeGenTypeEnum codeGenType) {
        return switch (codeGenType) {
            case HTML -> htmlCodeParser.parseCode(codeContent);
            case MULTI_FILE -> multiFileCodeParser.parseCode(codeContent);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR, "不支持的代码生成类型: " + codeGenType);
        };
    }
}
