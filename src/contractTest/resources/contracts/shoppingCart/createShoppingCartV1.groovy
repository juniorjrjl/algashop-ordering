package contracts.shoppingCart

import org.springframework.cloud.contract.spec.Contract

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE

Contract.make {
    request {
        method POST()
        url "/api/v1/shopping-carts"
        headers {
            contentType("application/json")
        }
        body([
                customerId: value(
                        test("f5ab7a1e-37da-41e1-892b-a1d38275c2f2"),
                        stub(anyUuid())
                )
        ])
    }
    response {
        status CREATED()
        headers {
            contentType(APPLICATION_JSON_VALUE)
        }
        body([
                id: anyUuid(),
                customerId: anyUuid(),
                totalItems: anyInteger(),
                totalAmount: anyDouble(),
                items: [
                        [
                                id: anyUuid(),
                                productId: anyUuid(),
                                name: anyNonBlankString(),
                                price: anyDouble(),
                                quantity: anyInteger(),
                                totalAmount: anyDouble(),
                                available: anyBoolean()
                        ],
                        [
                                id: anyUuid(),
                                productId: anyUuid(),
                                name: anyNonBlankString(),
                                price: anyDouble(),
                                quantity: anyInteger(),
                                totalAmount: anyDouble(),
                                available: anyBoolean()
                        ]
                ]
        ])
    }
}