package com.maiven.dto.response.snapshot;

import com.maiven.domain.snapshot.PackageType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Builder
public class SnapshotPackageDetailResponse {

    private Long id;
    private String packageCode;
    private String name;
    private String shortDescription;
    private String description;
    private PackageType packageType;
    private String region;
    private Integer durationMinutes;
    private Integer basePersonCount;
    private Integer maxPersonCount;
    private BigDecimal basePrice;
    private String includedSummary;
    private String thumbnailUrl;

    // 옵션 요약 – 간단 버전
    private List<SnapshotPackageOptionDto> options;

    @Getter
    @Builder
    public static class SnapshotPackageOptionDto {
        private Long id;
        private String name;
        private String description;
        private BigDecimal additionalPrice;
        private boolean required;
        private Integer maxQuantity;
        private Integer displayOrder;
    }
}