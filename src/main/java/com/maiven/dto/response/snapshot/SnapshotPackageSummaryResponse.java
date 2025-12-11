package com.maiven.dto.response.snapshot;

import com.maiven.domain.snapshot.PackageType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class SnapshotPackageSummaryResponse {

    private Long id;
    private String packageCode;
    private String name;
    private String shortDescription;
    private PackageType packageType;
    private String region;
    private Integer durationMinutes;
    private BigDecimal basePrice;
    private String thumbnailUrl;
}