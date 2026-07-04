package in.mr_nayan.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ItemResponse {

    private Long id;
    private String itemName;
    private String category;
    private Integer quantity;
    private Double price;
    private Integer minimumStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}