package com.example.it211_ss2_ls3;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final Map<Long, Item> items = new HashMap<>();
    private Long currentId = 1L;

    public ItemController() {
        Item item1 = new Item(currentId++, "Milk", 50, 25000.0);
        Item item2 = new Item(currentId++, "Bread", 30, 15000.0);

        items.put(item1.getId(), item1);
        items.put(item2.getId(), item2);
    }

    @GetMapping(
            value = "/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = items.get(id);

        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(item);
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        item.setId(currentId++);
        items.put(item.getId(), item);

        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item updatedItem) {
        Item existingItem = items.get(id);

        if (existingItem == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existingItem.setName(updatedItem.getName());
        existingItem.setQuantity(updatedItem.getQuantity());
        existingItem.setPrice(updatedItem.getPrice());

        return ResponseEntity.ok(existingItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        Item existingItem = items.get(id);

        if (existingItem == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        items.remove(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}