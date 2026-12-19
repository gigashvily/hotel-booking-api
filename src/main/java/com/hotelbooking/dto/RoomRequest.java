package com.hotelbooking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class RoomRequest {

    @NotNull(message = "სასტუმროს ID აუცილებელია")
    private Long hotelId;

    @NotBlank(message = "ოთახის ნომერი აუცილებელია")
    private String roomNumber;

    @NotBlank(message = "ოთახის ტიპი აუცილებელია")
    private String type;

    @NotNull(message = "ფასი აუცილებელია")
    @Positive(message = "ფასი უნდა იყოს დადებითი რიცხვი")
    private BigDecimal pricePerNight;

    public RoomRequest() {}

    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
}