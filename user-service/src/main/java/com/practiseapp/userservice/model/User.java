package com.practiseapp.userservice.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
@Builder
public class User {
    @Id
    @Email
    @Column(name="email")
    private String email;

    @NotEmpty(message = "Firstname shouldn't be empty")
    @Column(name="first_name")
    private String firstName;

    @NotEmpty(message = "Lastname shouldn't be empty")
    @Column(name="last_name")
    private String lastName;

    @Column(name="sur_name")
    private String surName;

    @NotNull
    private String password;

    @NotNull
    @Column(name="is_active")
    private Boolean isActive;

    @CreatedDate
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdDate;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
