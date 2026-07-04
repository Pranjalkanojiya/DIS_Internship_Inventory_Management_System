package in.mr_nayan.dto;

import lombok.Data;

@Data
public class ItemRequest {

    private String itemName;
    private String category;
    private Integer quantity;
    private Double price;
    private Integer minimumStock;

}