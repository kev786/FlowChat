package com.flowchat.auth_service.exceptions;

import com.flowchat.common.exception.BaseException;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class AuthException extends BaseException {

    public AuthException(String message, HttpStatus status) {
        super(message, status);
    }
}
