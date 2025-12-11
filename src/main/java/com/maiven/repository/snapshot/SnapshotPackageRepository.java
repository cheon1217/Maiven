package com.maiven.repository.snapshot;

import com.maiven.domain.snapshot.SnapshotPackage;
import com.maiven.domain.snapshot.PackageType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SnapshotPackageRepository extends JpaRepository<SnapshotPackage, Long> {

    // 간단 검색용 예시 – 타입/지역으로 필터링
    Page<SnapshotPackage> findActiveByRegionAndPackageType(
            String region, PackageType packageType, Pageable pageable
    );

    Page<SnapshotPackage> findByActiveIsTrue(Pageable pageable);
}
