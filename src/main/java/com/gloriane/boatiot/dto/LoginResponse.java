package com.gloriane.boatiot.dto;

import com.gloriane.boatiot.model.Role;

public record LoginResponse(String token, String username, Role role) { }
