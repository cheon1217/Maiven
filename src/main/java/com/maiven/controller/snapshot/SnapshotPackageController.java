package com.maiven.controller.snapshot;

import com.maiven.service.snapshot.SnapshotPackageService;
import com.maiven.dto.response.snapshot.SnapshotPackageDetailResponse;
import com.maiven.dto.response.snapshot.SnapshotPackageSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/maiven/packages")
public class SnapshotPackageController {

    private final SnapshotPackageService snapshotPackageService;

    @GetMapping
    public Page<SnapshotPackageSummaryResponse> getPackages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return snapshotPackageService.getActivePackages(pageable);
    }

    @GetMapping("/{id}")
    public SnapshotPackageDetailResponse getPackageDetail(@PathVariable Long id) {
        return snapshotPackageService.getPackageDetail(id);
    }
}