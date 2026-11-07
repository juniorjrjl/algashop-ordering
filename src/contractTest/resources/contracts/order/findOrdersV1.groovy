package contracts.order

import org.springframework.cloud.contract.spec.Contract

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE

Contract.make {
    request {
        method GET()
        urlPath("/api/v1/orders") {
            queryParameters {
                parameter("page", "0")
                parameter("size", "10")
            }
        }
    }
    response {
        status OK()
        headers {
            contentType(APPLICATION_JSON_VALUE)
        }
        body([
                number: 0,
                size: 1,
                totalPages: 1,
                totalElements: 1,
                content: [
                        [
                                id: anyNonBlankString(),
                                customer: [
                                        id: anyUuid(),
                                        firstName: anyNonBlankString(),
                                        lastName: anyNonBlankString(),
                                        document: anyNonBlankString(),
                                        email: anyEmail(),
                                        phone: anyNonBlankString()
                                ],
                                totalItems: anyInteger(),
                                totalAmount: anyDouble(),
                                placedAt: anyIso8601WithOffset(),
                                canceledAt: null,
                                paidAt: null,
                                readyAt: null,
                                orderStatus: anyNonBlankString(),
                                paymentMethod: anyNonBlankString()
                        ]
                ]
        ])
    }
}