package com.maiven.domain.snapshot;

import com.maiven.domain.common.BaseEntity;
import com.maiven.domain.favorite.MemberFavorite;
import com.maiven.domain.reservation.Reservation;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(exclude = {"options", "reservations", "favorites", "packagePartners"})
@Entity
@Table(name = "snapshot_package")
public class SnapshotPackage extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "package_code", nullable = false, unique = true, length = 50)
    private String packageCode;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(name = "short_description", nullable = false, length = 500)
    private String shortDescription;

    @Lob
    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "package_type", nullable = false, length = 30)
    private PackageType packageType;

    @Column(nullable = false, length = 50)
    private String region;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;

    @Column(name = "base_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "base_person_count", nullable = false)
    private Integer basePersonCount;

    @Column(name = "max_person_count")
    private Integer maxPersonCount;

    @Column(name = "included_summary", length = 500)
    private String includedSummary;

    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean active = true;

    @Column(name = "display_order", nullable = false)
    @Builder.Default
    private Integer displayOrder = 0;

    @Builder.Default
    @OneToMany(mappedBy = "snapshotPackage", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SnapshotPackageOption> options = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "snapshotPackage", fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "snapshotPackage", fetch = FetchType.LAZY)
    private List<MemberFavorite> favorites = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "snapshotPackage", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PackagePartner> packagePartners = new ArrayList<>();
}