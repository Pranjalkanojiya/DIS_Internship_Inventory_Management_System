package in.mr_nayan.service;

import in.mr_nayan.dto.ItemRequest;
import in.mr_nayan.dto.ItemResponse;
import in.mr_nayan.entity.Item;
import in.mr_nayan.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public ItemResponse addItem(ItemRequest request) {

        Item item = Item.builder()
                .itemName(request.getItemName())
                .category(request.getCategory())
                .quantity(request.getQuantity())
                .price(request.getPrice())
                .minimumStock(request.getMinimumStock())
                .build();

        repository.save(item);

        return map(item);
    }

    public List<ItemResponse> getAllItems() {

        return repository.findAll()
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    public ItemResponse getItem(Long id) {

        Item item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        return map(item);
    }

    public ItemResponse updateItem(Long id, ItemRequest request) {

        Item item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setItemName(request.getItemName());
        item.setCategory(request.getCategory());
        item.setQuantity(request.getQuantity());
        item.setPrice(request.getPrice());
        item.setMinimumStock(request.getMinimumStock());

        repository.save(item);

        return map(item);
    }

    public void deleteItem(Long id) {

        repository.deleteById(id);

    }

    public List<ItemResponse> lowStockItems() {

        return repository.findAll()
                .stream()
                .filter(i -> i.getQuantity() <= i.getMinimumStock())
                .map(this::map)
                .collect(Collectors.toList());

    }

    private ItemResponse map(Item item) {

        return ItemResponse.builder()
                .id(item.getId())
                .itemName(item.getItemName())
                .category(item.getCategory())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .minimumStock(item.getMinimumStock())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build();

    }

}