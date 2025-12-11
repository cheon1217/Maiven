package com.maiven.domain.reservation;

public enum ReservationStatus {
    REQUESTED,
    PENDING_CONFIRM,
    CONFIRMED,
    CANCELLED_BY_USER,
    CANCELLED_BY_ADMIN,
    DONE
}