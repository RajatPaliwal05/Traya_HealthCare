package com.traya.onboarding.dto.order.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderListResponse {

    private List<OrderSummary> orders;

    // TODO: Add pagination for multiple orders
}
