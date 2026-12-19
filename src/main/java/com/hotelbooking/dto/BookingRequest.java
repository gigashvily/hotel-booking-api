package com.hotelbooking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class BookingRequest {

    @NotNull(message = "ოთახის ID აუცილებელია")
    private Long roomId;

    @NotBlank(message = "სტუმრის სახელი აუცილებელია")
    private String guestName;

    @NotBlank(message = "ელ-ფოსტა აუცილებელია")
    @Email(message = "ელ-ფოსტის ფორმატი არასწორია")
    private String guestEmail;

    @NotNull(message = "შესვლის თარიღი აუცილებელია")
    @FutureOrPresent(message = "შესვლის თარიღი არ შეიძლება იყოს წარსულში")
    private LocalDate checkInDate;

    @NotNull(message = "გასვლის თარიღი აუცილებელია")
    @Future(message = "გასვლის თარიღი უნდა იყოს მომავალში")
    private LocalDate checkOutDate;

    public BookingRequest() {}

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getGuestEmail() { return guestEmail; }
    public void setGuestEmail(String guestEmail) { this.guestEmail = guestEmail; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
}