package com.cts.productapp.dto;

import java.time.LocalDate;

public record ErrorResponseDTO (LocalDate timestamp, int code, String error, String message, String path){}

