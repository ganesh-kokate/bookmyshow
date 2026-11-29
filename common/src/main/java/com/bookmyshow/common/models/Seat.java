package com.bookmyshow.common.models;

import com.bookmyshow.common.enums.SeatType;
import com.bookmyshow.common.id.SeatId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(SeatId.class)
public class Seat {

    @Id
    @Column(name = "seat_id", length = 50)
    private String seatId;

    @Id
    @Column(name = "theotorid", length = 50)
    private String theatreId;

    @Id
    @Column(name = "screen_name", length = 50)
    private String screenName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(
                    name = "theotorid",
                    referencedColumnName = "theotorid",
                    insertable = false,
                    updatable = false
            ),
            @JoinColumn(
                    name = "screen_name",
                    referencedColumnName = "screen_name",
                    insertable = false,
                    updatable = false
            )
    })
    private Screen screen;

    @Enumerated(EnumType.STRING)
    @Column(name = "seattype")
    private SeatType type;
}
