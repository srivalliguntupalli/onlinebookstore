package com.bookstore.dto.request;

import com.bookstore.model.PaymentMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutRequest {

    @NotBlank
    @Size(max = 120)
    private String shippingFullName;

    @NotBlank
    @Size(max = 20)
    private String shippingPhoneNumber;

    @NotBlank
    @Size(max = 255)
    private String shippingAddressLine1;

    @Size(max = 255)
    private String shippingAddressLine2;

    @NotBlank
    @Size(max = 100)
    private String shippingCity;

    @NotBlank
    @Size(max = 100)
    private String shippingState;

    @NotBlank
    @Size(max = 100)
    private String shippingCountry = "India";

    @NotBlank
    @Size(max = 20)
    private String shippingPincode;

    @Size(max = 500)
    private String orderNotes;

    @NotNull
    private PaymentMethod paymentMethod;
}
