package com.example.it210ss8b3.dto;

import com.example.it210ss8b3.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequest {

    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}