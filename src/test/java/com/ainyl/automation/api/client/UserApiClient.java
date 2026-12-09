package com.ainyl.automation.api.client;

import com.ainyl.automation.api.model.UserPayload;
import io.restassured.response.Response;

public class UserApiClient extends BaseApiClient {

    public Response createUser(UserPayload payload) {
        return request(defaultAppId())
                .body(payload)
                .post(Endpoints.USER_CREATE);
    }

    public Response getUser(String id) {
        return getUser(id, defaultAppId());
    }

    public Response getUser(String id, String appId) {
        return request(appId)
                .pathParam("id", id)
                .get(Endpoints.USER_BY_ID);
    }

    public Response updateUser(String id, UserPayload payload) {
        return request(defaultAppId())
                .pathParam("id", id)
                .body(payload)
                .put(Endpoints.USER_BY_ID);
    }

    public Response deleteUser(String id) {
        return request(defaultAppId())
                .pathParam("id", id)
                .delete(Endpoints.USER_BY_ID);
    }
}
