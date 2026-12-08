package com.sunghyun.portfolio.pay;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Pay {
    private Integer payCode;
    private String payWriter;
    private String payTitle;
    private String payContent;
    private String payStatus;      // WAIT / APPROVED / REJECTED
    private String payAdmin;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;
}
