package com.dd.biltlyclone.controller.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public class UrlRequestResponseDto {

    @NotBlank
    private String url;
}
