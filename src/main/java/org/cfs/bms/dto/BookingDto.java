package org.cfs.bms.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cfs.bms.model.ShowSeat;
import org.springframework.cglib.core.Local;
import tools.jackson.databind.ext.javatime.deser.LocalTimeDeserializer;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {

    private Long id;
    private String bookingNumber;
    private LocalDateTime bookingTime;
    protected UserDto user;
    private  ShowDto show;
    private  String status;
    private double totalAmount;
    private List<ShowSeatDto> seats;
    private PaymentDto payment;

}
