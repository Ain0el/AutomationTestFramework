package com.ainyl.automation.api.client;

import io.restassured.response.Response;

public class TagApiClient extends BaseApiClient {

    public Response getTags() {
        return getTags(defaultAppId());
    }

    public Response getTags(String appId) {
        return request(appId).get(Endpoints.TAGS);
    }
}
