package com.dd.biltlyclone.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
        name = "url",
        indexes = {
                @Index(name="idx_short_url", columnList = "shortUrl", unique = true),
                @Index(name="idx_long_url", columnList = "longUrl")
        }
)
@Getter
@Setter
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID uuid;

    @NotNull
    private String shortUrl;

    @NotNull
    private String longUrl;

    @NotNull
    private LocalDate createdOn;

    @NotNull
    private LocalDate expirationDate;

}
