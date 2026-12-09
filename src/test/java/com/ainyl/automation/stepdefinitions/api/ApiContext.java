package com.ainyl.automation.stepdefinitions.api;

import com.ainyl.automation.api.model.UserPayload;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

/**
 * Menyimpan data yang dibagikan antar step dalam satu scenario.
 * Cucumber-PicoContainer membuat instance baru untuk setiap scenario.
 */
public class ApiContext {

    private Response response;
    private UserPayload lastPayload;
    private String userId;
    private final List<String> createdUserIds = new ArrayList<>();

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public UserPayload getLastPayload() {
        return lastPayload;
    }

    public void setLastPayload(UserPayload lastPayload) {
        this.lastPayload = lastPayload;
    }

    public String getUserId() {
        return userId;
    }

    /** Simpan ID user yang baru dibuat, dan catat untuk dibersihkan setelah scenario selesai. */
    public void trackUser(String id) {
        this.userId = id;
        this.createdUserIds.add(id);
    }

    public List<String> getCreatedUserIds() {
        return createdUserIds;
    }
}
