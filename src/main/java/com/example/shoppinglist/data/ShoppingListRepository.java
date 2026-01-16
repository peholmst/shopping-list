package com.example.shoppinglist.data;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface ShoppingListRepository extends CrudRepository<ShoppingList, Long> {

    Optional<ShoppingList> findByPublicId(UUID publicId);
}
