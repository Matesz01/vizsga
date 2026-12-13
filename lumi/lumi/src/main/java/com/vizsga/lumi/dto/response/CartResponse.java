package com.vizsga.lumi.dto.response;

import com.vizsga.lumi.model.cart.TableSize;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class CartResponse {
    private Integer id;
    private Integer userId;
    private Integer eventId;
    private String eventName;
    private LocalDateTime eventStartTime;
    private Integer eventPrice;
    private String eventImgUrl;
    private Integer quantity;
    private Integer totalPrice;      // egységár * darabszám
    private Boolean tableSelected;
    private TableSize tableSize;
    private Boolean reserved;
}