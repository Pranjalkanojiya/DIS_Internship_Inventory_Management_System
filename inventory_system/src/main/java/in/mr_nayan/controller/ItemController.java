package in.mr_nayan.controller;

import in.mr_nayan.dto.ItemRequest;
import in.mr_nayan.dto.ItemResponse;
import in.mr_nayan.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin("*")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public ItemResponse addItem(@RequestBody ItemRequest request) {
        return service.addItem(request);
    }

    @GetMapping
    public List<ItemResponse> getAllItems() {
        return service.getAllItems();
    }

    @GetMapping("/{id}")
    public ItemResponse getItem(@PathVariable Long id) {
        return service.getItem(id);
    }

    @PutMapping("/{id}")
    public ItemResponse updateItem(@PathVariable Long id,
                                   @RequestBody ItemRequest request) {
        return service.updateItem(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {

        service.deleteItem(id);

        return "Item Deleted Successfully";

    }

    @GetMapping("/low-stock")
    public List<ItemResponse> lowStockItems() {

        return service.lowStockItems();

    }

}