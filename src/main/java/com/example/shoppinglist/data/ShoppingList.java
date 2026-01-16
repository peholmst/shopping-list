package com.example.shoppinglist.data;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("SHOPPING_LIST")
public record ShoppingList(
        @Id long id,
        @Version long version,
        UUID publicId,
        String title
) {
    public ShoppingList {
        if (title.length() > 300) {
            throw new IllegalArgumentException("Title too long");
        }
    }

    public ShoppingList withTitle(String title) {
        return new ShoppingList(id, version, publicId, title);
    }
}
