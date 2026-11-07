package contracts.shoppingCart

import org.springframework.cloud.contract.spec.Contract

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE

Contract.make {
    request {
        method GET()
        urlPath("/api/v1/shopping-carts/ad265aa3-c77d-46e9-9782-b70c487c1e17")
    }
    response {
        status OK()
        headers {
            contentType(APPLICATION_JSON_VALUE)
        }
        body([
                id: anyUuid(),
                customerId: anyUuid(),
                totalItems: anyInteger(),
                totalAmount: anyNumber(),
                items: [
                        [
                                id: anyUuid(),
                                productId: anyUuid(),
                                name: anyNonBlankString(),
                                price: anyNumber(),
                                quantity: anyInteger(),
                                totalAmount: anyNumber(),
                                available: anyBoolean()
                        ],
                        [
                                id: anyUuid(),
                                productId: anyUuid(),
                                name: anyNonBlankString(),
                                price: anyNumber(),
                                quantity: anyInteger(),
                                totalAmount: anyNumber(),
                                available: anyBoolean()
                        ]
                ]
        ])
    }
}