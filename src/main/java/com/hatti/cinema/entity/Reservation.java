package com.hatti.cinema.entity;

import com.hatti.cinema.entity.enums.ReservationStatus;
import com.hatti.cinema.exception.BusinessRuleException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(
        name = "reservations",
        indexes = @Index(name = "idx_reservations_user", columnList = "user_id")
)
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "showtime_id", nullable = false)
    private Showtime showtime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status = ReservationStatus.CONFIRMED;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime cancelledAt;

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL)
    private List<ReservationSeat> seats = new ArrayList<>();

    public void addSeat(ReservationSeat seat) {
        seats.add(seat);
        seat.setReservation(this);
    }

    public void cancel() {
        if (status == ReservationStatus.CANCELLED) {
            throw new BusinessRuleException("Reservation is already cancelled.");
        }
        if (showtime.hasStarted()) {
            throw new BusinessRuleException("Cannot cancel a reservation for a showtime that has already started.");
        }
        status = ReservationStatus.CANCELLED;
        cancelledAt = LocalDateTime.now();
        seats.forEach(ReservationSeat::deactivate);
    }
}