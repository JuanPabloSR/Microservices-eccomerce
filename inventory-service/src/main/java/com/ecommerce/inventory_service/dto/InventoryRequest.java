package com.ecommerce.inventory_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InventoryRequest {
  @NotBlank(message = "SKU is required")
  private String sku;

  @Min(value = 0, message = "Quantity must be greater than or equal to zero")
  private Integer quantity;
}
