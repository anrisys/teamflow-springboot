package com.anrisys.teamflow.auth.app.comands;

public record RegisterCommand(String email, String fullName, String password, String confirmPassword) {

}
