package ib.app.championship.core.exception_handler;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record Error(String path, String mensagem, Integer status, @JsonFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime timestamp) {
}
