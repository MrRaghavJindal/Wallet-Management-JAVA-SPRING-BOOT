package com.example.wallet_management.dto.transactionFilter;

import java.time.LocalDateTime;

public class TransactionFilterRequestDto {

    private Long senderId;
    private Long receiverId;
    private Long bothSenderId;
    private Long bothReceiverId;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime exactDate;

    private Integer month;
    private Integer year;

    // Getters & Setters
    public Long getSenderId() {
        return senderId;
    }
    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }
    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public Long getBothSenderId() {
        return bothSenderId;
    }
    public void setBothSenderId(Long bothSenderId) {
        this.bothSenderId = bothSenderId;
    }

    public Long getBothReceiverId() {
        return bothReceiverId;
    }
    public void setBothReceiverId(Long bothReceiverId) {
        this.bothReceiverId = bothReceiverId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public LocalDateTime getExactDate() {
        return exactDate;
    }
    public void setExactDate(LocalDateTime exactDate) {
        this.exactDate = exactDate;
    }

    public Integer getMonth() {
        return month;
    }
    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }
    public void setYear(Integer year) {
        this.year = year;
    }
}
