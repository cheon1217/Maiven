package com.maiven.service.snapshot;

import com.maiven.domain.snapshot.SnapshotPackage;
import com.maiven.domain.snapshot.SnapshotPackageOption;
import com.maiven.repository.snapshot.SnapshotPackageRepository;
import com.maiven.dto.response.snapshot.SnapshotPackageDetailResponse;
import com.maiven.dto.response.snapshot.SnapshotPackageSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SnapshotPackageService {

    private final SnapshotPackageRepository snapshotPackageRepository;

    public Page<SnapshotPackageSummaryResponse> getActivePackages(Pageable pageable) {
        return snapshotPackageRepository.findByActiveIsTrue(pageable)
                .map(this::toSummaryDto);
    }

    public SnapshotPackageDetailResponse getPackageDetail(Long id) {
        SnapshotPackage pkg = snapshotPackageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("패키지를 찾을 수 없습니다."));

        return toDetailDto(pkg);
    }

    private SnapshotPackageSummaryResponse toSummaryDto(SnapshotPackage pkg) {
        return SnapshotPackageSummaryResponse.builder()
                .id(pkg.getId())
                .packageCode(pkg.getPackageCode())
                .name(pkg.getName())
                .shortDescription(pkg.getShortDescription())
                .packageType(pkg.getPackageType())
                .region(pkg.getRegion())
                .durationMinutes(pkg.getDurationMinutes())
                .basePrice(pkg.getBasePrice())
                .thumbnailUrl(pkg.getThumbnailUrl())
                .build();
    }

    private SnapshotPackageDetailResponse toDetailDto(SnapshotPackage pkg) {
        return SnapshotPackageDetailResponse.builder()
                .id(pkg.getId())
                .packageCode(pkg.getPackageCode())
                .name(pkg.getName())
                .shortDescription(pkg.getShortDescription())
                .description(pkg.getDescription())
                .packageType(pkg.getPackageType())
                .region(pkg.getRegion())
                .durationMinutes(pkg.getDurationMinutes())
                .basePersonCount(pkg.getBasePersonCount())
                .maxPersonCount(pkg.getMaxPersonCount())
                .basePrice(pkg.getBasePrice())
                .includedSummary(pkg.getIncludedSummary())
                .thumbnailUrl(pkg.getThumbnailUrl())
                .options(
                        pkg.getOptions().stream()
                                .map(this::toOptionDto)
                                .collect(Collectors.toList())
                )
                .build();
    }

    private SnapshotPackageDetailResponse.SnapshotPackageOptionDto toOptionDto(SnapshotPackageOption option) {
        return SnapshotPackageDetailResponse.SnapshotPackageOptionDto.builder()
                .id(option.getId())
                .name(option.getName())
                .description(option.getDescription())
                .additionalPrice(option.getAdditionalPrice())
                .required(option.isRequired())
                .maxQuantity(option.getMaxQuantity())
                .displayOrder(option.getDisplayOrder())
                .build();
    }
}
