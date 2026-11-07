package contracts.order

import org.springframework.cloud.contract.spec.Contract

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE

Contract.make {
    request {
        method POST()
        url "/api/v1/orders"
        headers {
            contentType("application/vnd.order-with-product.v1+json")
        }
        body([
                productId: value(test(anyUuid()), stub(anyUuid())),
                customerId: value(test(anyUuid()), stub(anyUuid())),
                quantity: value(test(1), stub(anyPositiveInt())),
                paymentMethod: "GATEWAY_BALANCE",
                shipping: [
                        recipient: [
                                firstName: anyNonBlankString(),
                                lastName: anyNonBlankString(),
                                document: anyNonBlankString(),
                                phone: anyNonBlankString()
                        ],
                        address: [
                                street: anyNonBlankString(),
                                number: anyNonBlankString(),
                                complement: anyNonBlankString(),
                                neighborhood: anyNonBlankString(),
                                city: anyNonBlankString(),
                                state: anyNonBlankString(),
                                zipCode: anyNonBlankString()
                        ]
                ],
                billing: [
                        firstName: anyNonBlankString(),
                        lastName: anyNonBlankString(),
                        phone: anyNonBlankString(),
                        document: anyNonBlankString(),
                        email: anyEmail(),
                        address: [
                                street: anyNonBlankString(),
                                number: anyNonBlankString(),
                                complement: anyNonBlankString(),
                                neighborhood: anyNonBlankString(),
                                city: anyNonBlankString(),
                                state: anyNonBlankString(),
                                zipCode: anyNonBlankString()
                        ]
                ]
        ])
    }
    response {
        status CREATED()
        headers {
            contentType(APPLICATION_JSON_VALUE)
        }
        body([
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
                orderStatus: anyNonBlankString(),
                paymentMethod: anyNonBlankString(),
                shipping: [
                        cost: anyDouble(),
                        expectedDate: anyDate(),
                        recipient: [
                                firstName: anyNonBlankString(),
                                lastName: anyNonBlankString(),
                                document: anyNonBlankString(),
                                phone: anyNonBlankString()
                        ],
                        address: [
                                street: anyNonBlankString(),
                                number: anyNonBlankString(),
                                complement: anyNonBlankString(),
                                neighborhood: anyNonBlankString(),
                                city: anyNonBlankString(),
                                state: anyNonBlankString(),
                                zipCode: anyNonBlankString()
                        ]
                ],
                billing: [
                        firstName: anyNonBlankString(),
                        lastName: anyNonBlankString(),
                        document: anyNonBlankString(),
                        phone: anyNonBlankString(),
                        address: [
                                street: anyNonBlankString(),
                                number: anyNonBlankString(),
                                complement: anyNonBlankString(),
                                neighborhood: anyNonBlankString(),
                                city: anyNonBlankString(),
                                state: anyNonBlankString(),
                                zipCode: anyNonBlankString()
                        ]
                ],
                items: [
                        [
                                id: anyNonBlankString(),
                                orderId: anyNonBlankString(),
                                productId: anyUuid(),
                                productName: anyNonBlankString(),
                                price: anyDouble(),
                                quantity: anyInteger(),
                                totalAmount: anyDouble()
                        ]
                ]
        ])
    }
}