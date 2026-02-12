package com.practiseapp.userservice.dto;


public record UserDto(
    String email,
    String firstName,
    String lastName,
    String surName) {
}
