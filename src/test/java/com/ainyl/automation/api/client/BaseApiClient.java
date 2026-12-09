package com.ainyl.automation.api.client;

import com.ainyl.automation.support.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/** Menyiapkan request dasar (base URL, content type, header app-id). */
public abstract class BaseApiClient {

    protected String defaultAppId() {
        return ConfigReader.get("api.app.id");
    }

    /**
     * @param appId nilai header app-id. Kalau null, header tidak dikirim
     *              (dipakai untuk test negatif "tanpa app-id").
     */
    protected RequestSpecification request(String appId) {
        RequestSpecification spec = RestAssured.given()
                .baseUri(ConfigReader.get("api.base.url"))
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().uri();
        if (appId != null) {
            spec = spec.header("app-id", appId);
        }
        return spec;
    }
}
