package com.example.hotel.entity;


import lombok.*;

import java.util.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString

public class Booking {
    private String clientName;
    private String phone;
    private String email;
    private int roomNumber;
    private String roomDescription;
    private Date bookingDate;
}