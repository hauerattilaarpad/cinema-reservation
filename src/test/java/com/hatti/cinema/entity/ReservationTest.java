package com.hatti.cinema.entity;

import com.hatti.cinema.entity.enums.ReservationStatus;
import com.hatti.cinema.exception.BusinessRuleException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReservationTest {
    @Test
    void cancelMarksReservationAsCancelled() {
        // given
        Reservation reservation = reservationStartingAt(LocalDateTime.now().plusDays(1));

        // when
        reservation.cancel();

        // then
        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CANCELLED);
        assertThat(reservation.getCancelledAt()).isNotNull();
    }

    @Test
    void cancelReleasesSeats() {
        // given
        Reservation reservation = reservationStartingAt(LocalDateTime.now().plusDays(1));

        // when
        reservation.cancel();

        // then
        assertThat(reservation.getSeats().getFirst().isActive()).isFalse();
    }

    @Test
    void cancelTwiceIsRejected() {
        // given
        Reservation reservation = reservationStartingAt(LocalDateTime.now().plusDays(1));
        reservation.cancel();

        // when + then
        assertThatThrownBy(reservation::cancel)
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("already cancelled");
    }

    @Test
    void cancelAfterShowtimeStartedIsRejected() {
        // given
        Reservation reservation = reservationStartingAt(LocalDateTime.now().minusHours(1));
        // when + then
        assertThatThrownBy(reservation::cancel)
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("Cannot cancel a reservation for a showtime");
    }

    private Reservation reservationStartingAt(LocalDateTime startTime) {
        Showtime showtime = new Showtime();
        showtime.setStartTime(startTime);

        Reservation reservation = new Reservation();
        reservation.setShowtime(showtime);
        reservation.addSeat(new ReservationSeat());
        return reservation;
    }
}
