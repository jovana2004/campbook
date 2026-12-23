package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Campsite;
import com.jovana.campbook.entity.CampsiteType;

import java.math.BigDecimal;

public record CampsiteResponse(
        Long id,
        String name,
        CampsiteType type,
        BigDecimal pricePerNight,
        Integer capacity,
        boolean active
) {
    public static CampsiteResponse from (Campsite campsite){
        return new CampsiteResponse(
                campsite.getId(),
                campsite.getName(),
                campsite.getType(),
                campsite.getPricePerNight(),
                campsite.getCapacity(),
                campsite.isActive()
        );
    }
}
