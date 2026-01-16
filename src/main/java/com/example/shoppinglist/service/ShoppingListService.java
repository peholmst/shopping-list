package com.example.shoppinglist.service;

import com.example.shoppinglist.data.ShoppingList;
import com.example.shoppinglist.data.ShoppingListItemRepository;
import com.example.shoppinglist.data.ShoppingListRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class ShoppingListService {

    private final ShoppingListRepository shoppingListRepository;
    private final ShoppingListItemRepository shoppingListItemRepository;
    private final ConcurrentMap<UUID, ActiveShoppingList> activeLists = new ConcurrentHashMap<>();

    // TODO How to clean up activeLists when a shopping list is no longer in use?

    ShoppingListService(ShoppingListRepository shoppingListRepository,
                        ShoppingListItemRepository shoppingListItemRepository) {
        this.shoppingListRepository = shoppingListRepository;
        this.shoppingListItemRepository = shoppingListItemRepository;
    }

    public ShoppingList create(String title) {
        var publicId = UUID.randomUUID();
        var shoppingList = new ShoppingList(0, 0, publicId, title);
        return shoppingListRepository.save(shoppingList);
    }

    public Optional<ActiveShoppingList> findByPublicId(UUID publicId) {
        return Optional.ofNullable(activeLists.computeIfAbsent(publicId, this::createActiveShoppingList));
    }

    private @Nullable ActiveShoppingList createActiveShoppingList(UUID publicId) {
        var shoppingList = shoppingListRepository.findByPublicId(publicId).orElse(null);
        if (shoppingList == null) {
            return null;
        }
        return new ActiveShoppingList(shoppingListRepository, shoppingListItemRepository, shoppingList);
    }
}
