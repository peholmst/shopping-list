package com.example.shoppinglist.data;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface ShoppingListItemRepository extends CrudRepository<ShoppingListItem, Long> {

    List<ShoppingListItem> findByShoppingListId(long shoppingListId);
}
