package com.example.idgen.exception;

/**
 * 时钟回拨异常
 * 
 * @author ID Generator Team
 */
public class ClockRollbackException extends IdGenerationException {
    
    private final long offset;
    
    /**
     * 构造函数
     * 
     * @param offset 回拨的时间（毫秒）
     */
    public ClockRollbackException(long offset) {
        super("CLOCK_ROLLBACK", 
              String.format("Clock moved backwards by %dms, refusing to generate ID", offset));
        this.offset = offset;
    }
    
    /**
     * 获取时钟回拨的时间差（毫秒）
     */
    public long getOffset() {
        return offset;
    }
}

