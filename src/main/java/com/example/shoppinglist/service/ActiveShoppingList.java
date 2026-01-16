package com.example.shoppinglist.service;

import com.example.shoppinglist.data.ShoppingList;
import com.example.shoppinglist.data.ShoppingListItem;
import com.example.shoppinglist.data.ShoppingListItemRepository;
import com.example.shoppinglist.data.ShoppingListRepository;
import com.vaadin.signals.ListSignal;
import com.vaadin.signals.Signal;
import com.vaadin.signals.ValueSignal;

import java.util.List;

public class ActiveShoppingList {

    private final ShoppingListRepository shoppingListRepository;
    private final ShoppingListItemRepository shoppingListItemRepository;
    private final ValueSignal<ShoppingList> shoppingListSignal;
    private final ListSignal<ShoppingListItem> shoppingListItemsSignal;
    private final Signal<String> titleSignal;
    private final Signal<List<ActiveShoppingListItem>> itemsSignal;

    ActiveShoppingList(ShoppingListRepository shoppingListRepository,
                       ShoppingListItemRepository shoppingListItemRepository,
                       ShoppingList shoppingList) {
        this.shoppingListRepository = shoppingListRepository;
        this.shoppingListItemRepository = shoppingListItemRepository;

        // Source signals
        shoppingListSignal = new ValueSignal<>(shoppingList);
        shoppingListItemsSignal = new ListSignal<>(ShoppingListItem.class);
        // TODO Populate items from database

        // Derived signals
        titleSignal = shoppingListSignal.map(ShoppingList::title);
        itemsSignal = shoppingListItemsSignal.map(items -> items
                .stream()
                .map(itemSignal -> new ActiveShoppingListItem(shoppingListItemRepository, itemSignal))
                .toList());
    }

    public Signal<String> title() {
        return titleSignal;
    }

    public void setTitle(String title) {
        shoppingListSignal.update(existing -> shoppingListRepository.save(existing.withTitle(title)));
    }

    public Signal<List<ActiveShoppingListItem>> items() {
        return itemsSignal;
    }

    public void addItem(String description, int quantity) {
        var item = shoppingListItemRepository.save(new ShoppingListItem(0, 0, shoppingListId(), description, quantity, false));
        shoppingListItemsSignal.insertLast(item);
    }

    private long shoppingListId() {
        return shoppingListSignal.peek().id();
    }
}
