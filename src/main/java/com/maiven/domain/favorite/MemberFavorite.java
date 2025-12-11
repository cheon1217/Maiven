package com.maiven.domain.favorite;

import com.maiven.domain.common.BaseEntity;
import com.maiven.domain.member.Member;
import com.maiven.domain.snapshot.SnapshotPackage;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(exclude = {"member", "snapshotPackage"})
@Entity
@Table(name = "member_favorite")
@IdClass(MemberFavoriteId.class)
public class MemberFavorite extends BaseEntity {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    @EqualsAndHashCode.Include
    private Member member;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id", nullable = false)
    @EqualsAndHashCode.Include
    private SnapshotPackage snapshotPackage;
}