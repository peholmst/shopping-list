package com.example.shoppinglist.data;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

@Table("SHOPPING_LIST_ITEM")
public record ShoppingListItem(
        @Id long id,
        @Version long version,
        long shoppingListId,
        String description,
        int quantity,
        boolean picked
) {
    public ShoppingListItem {
        if (description.length() > 300) {
            throw new IllegalArgumentException("Description too long");
        }
    }

    public ShoppingListItem withDescription(String description) {
        return new ShoppingListItem(id, version, shoppingListId, description, quantity, picked);
    }

    public ShoppingListItem withQuantity(int quantity) {
        return new ShoppingListItem(id, version, shoppingListId, description, quantity, picked);
    }

    public ShoppingListItem withPicked(boolean picked) {
        return new ShoppingListItem(id, version, shoppingListId, description, quantity, picked);
    }
}
