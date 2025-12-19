package com.dd.biltlyclone.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UrlRequestResponseDto {

    @NotBlank
    private String url;
}
