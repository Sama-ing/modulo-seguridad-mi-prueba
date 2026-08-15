package com.umg.seguridad.service;

import com.umg.seguridad.dto.request.LoginRequest;
import com.umg.seguridad.dto.request.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

    LoginResponse login(LoginRequest request, HttpServletRequest httpRequest);

    void logout(String idUsuario, HttpServletRequest httpRequest);
}