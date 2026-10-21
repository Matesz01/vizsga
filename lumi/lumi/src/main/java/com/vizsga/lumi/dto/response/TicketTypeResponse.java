package com.vizsga.lumi.dto.response;

import com.vizsga.lumi.model.TicketKind;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketTypeResponse {
    private Integer id;
    private Integer eventId;
    private String eventTitle;
    private TicketKind type;
    private BigDecimal price;
    private Integer stock;
    private Integer reserved;
}