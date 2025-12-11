package com.maiven.domain.favorite;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MemberFavoriteId implements Serializable {

    private Long member;
    private Long snapshotPackage;
}