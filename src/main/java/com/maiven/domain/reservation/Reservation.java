package com.maiven.domain.reservation;

import com.maiven.domain.common.BaseEntity;
import com.maiven.domain.member.Member;
import com.maiven.domain.payment.Payment;
import com.maiven.domain.payment.PaymentStatus;
import com.maiven.domain.snapshot.SnapshotPackage;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(exclude = {"member", "snapshotPackage", "options", "payments"})
@Entity
@Table(name = "reservation")
public class Reservation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "reservation_code", nullable = false, unique = true, length = 50)
    private String reservationCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id", nullable = false)
    private SnapshotPackage snapshotPackage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ReservationStatus status;

    @Column(name = "shooting_date", nullable = false)
    private LocalDate shootingDate;

    @Column(name = "shooting_start_time", nullable = false)
    private LocalTime shootingStartTime;

    @Column(name = "shooting_end_time")
    private LocalTime shootingEndTime;

    @Column(name = "person_count", nullable = false)
    private Integer personCount;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 30)
    private PaymentStatus paymentStatus;

    @Column(name = "customer_memo", length = 1000)
    private String customerMemo;

    @Column(name = "admin_memo", length = 1000)
    private String adminMemo;

    @Column(name = "cancelled_at")
    private LocalDateTime cancelledAt;

    @Builder.Default
    @OneToMany(mappedBy = "reservation", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReservationOption> options = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "reservation", fetch = FetchType.LAZY)
    private List<Payment> payments = new ArrayList<>();
}