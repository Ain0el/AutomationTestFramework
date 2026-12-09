package com.ainyl.automation.stepdefinitions.api;

import com.ainyl.automation.api.client.UserApiClient;
import io.cucumber.java.After;

public class ApiHooks {

    private final ApiContext context;
    private final UserApiClient userApi = new UserApiClient();

    public ApiHooks(ApiContext context) {
        this.context = context;
    }

    /** Hapus user yang dibuat selama scenario supaya data test tidak menumpuk. */
    @After
    public void cleanUpCreatedUsers() {
        for (String id : context.getCreatedUserIds()) {
            try {
                userApi.deleteUser(id);
            } catch (Exception ignored) {
                // cleanup bersifat best-effort, jangan sampai bikin scenario gagal
            }
        }
    }
}
