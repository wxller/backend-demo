package com.example.backdemo.dto;

import javax.validation.constraints.NotNull;

public class UserStatusDTO {
    @NotNull(message = "状态不能为空")
    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
