package org.cfs.bms.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.SQLType;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowSeatDto {

    private Long id;
    private String bookingNumber;
    private LocalDateTime bookingTime;
    private SeatDto seat;
    private String status;
    private Double price;


}
