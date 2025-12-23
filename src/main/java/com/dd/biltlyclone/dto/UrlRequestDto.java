package com.dd.biltlyclone.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UrlRequestDto {

    @NotBlank
    private String longUrl;

    @NotBlank
    private String customAlias;

}
