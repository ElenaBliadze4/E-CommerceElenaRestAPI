package com.example.e_commerceelena.entity.status;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(type = "string", allowableValues = {"Available", "Not_Available", "Out_Of_Stock"})
public enum ProductStatus {
    Available,
    Not_Available,
    Out_Of_Stock
}
