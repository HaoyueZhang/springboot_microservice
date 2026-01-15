package com.jayne.explore.sping.orderservice.stubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class InventoryClientStub {

    public static void stubInventoryCall(String sku, Long quantity) {
        stubFor(get(urlEqualTo("/api/inventory?sku=" + sku + "&quantity=" + quantity))
                .willReturn(aResponse().withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("true")));
    }
}
