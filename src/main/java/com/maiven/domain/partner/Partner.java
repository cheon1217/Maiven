package com.maiven.domain.partner;

import com.maiven.domain.common.BaseEntity;
import com.maiven.domain.snapshot.PackagePartner;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(exclude = "packagePartners")
@Entity
@Table(name = "partner")
public class Partner extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "partner_type", nullable = false, length = 30)
    private PartnerType partnerType;

    @Column(length = 20)
    private String phone;

    @Column(name = "kakao_id", length = 100)
    private String kakaoId;

    @Column(length = 255)
    private String email;

    @Column(name = "website_url", length = 500)
    private String websiteUrl;

    @Lob
    private String description;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean active = true;

    @Builder.Default
    @OneToMany(mappedBy = "partner", fetch = FetchType.LAZY)
    private List<PackagePartner> packagePartners = new ArrayList<>();
}