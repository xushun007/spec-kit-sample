package com.example.idgen.exception;

/**
 * ID生成异常
 * 
 * @author ID Generator Team
 */
public class IdGenerationException extends RuntimeException {
    
    private final String errorCode;
    
    /**
     * 构造函数
     * 
     * @param message 错误消息
     */
    public IdGenerationException(String message) {
        super(message);
        this.errorCode = "ID_GENERATION_ERROR";
    }
    
    /**
     * 构造函数
     * 
     * @param message 错误消息
     * @param cause 原因
     */
    public IdGenerationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "ID_GENERATION_ERROR";
    }
    
    /**
     * 构造函数（带错误码）
     * 
     * @param errorCode 错误码
     * @param message 错误消息
     */
    public IdGenerationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    /**
     * 构造函数（带错误码）
     * 
     * @param errorCode 错误码
     * @param message 错误消息
     * @param cause 原因
     */
    public IdGenerationException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    /**
     * 获取错误码
     */
    public String getErrorCode() {
        return errorCode;
    }
}

