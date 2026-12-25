package com.jovana.campbook.repository;

import com.jovana.campbook.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("""
                SELECT COUNT(r)>0 FROM Reservation r
                WHERE r.campsite.id=:campsiteId
                    AND r.status IN(com.jovana.campbook.entity.ReservationStatus.CONFIRMED,
                                    com.jovana.campbook.entity.ReservationStatus.CHECKED_IN)
                    AND r.checkInDate<:checkOut
                    AND r.checkOutDate>:checkIn
            """)
    boolean existsOverlapping(@Param("campsiteId") Long campsiteId,
                              @Param("checkIn") LocalDate checkIn,
                              @Param("checkOut") LocalDate checkOut);

    List<Reservation> findByGuestId(Long guestId);

}
