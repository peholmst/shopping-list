package com.example.shoppinglist.service;

import com.example.shoppinglist.data.ShoppingListItem;
import com.example.shoppinglist.data.ShoppingListItemRepository;
import com.vaadin.signals.Signal;
import com.vaadin.signals.ValueSignal;

public class ActiveShoppingListItem {

    // TODO Error handling?

    private final ShoppingListItemRepository shoppingListItemRepository;
    private final ValueSignal<ShoppingListItem> itemSignal;

    private final Signal<String> descriptionSignal;
    private final Signal<Integer> quantitySignal;
    private final Signal<Boolean> pickedSignal;

    ActiveShoppingListItem(ShoppingListItemRepository shoppingListItemRepository, ValueSignal<ShoppingListItem> itemSignal) {
        this.shoppingListItemRepository = shoppingListItemRepository;
        this.itemSignal = itemSignal;
        descriptionSignal = itemSignal.map(ShoppingListItem::description);
        quantitySignal = itemSignal.map(ShoppingListItem::quantity);
        pickedSignal = itemSignal.map(ShoppingListItem::picked);
    }

    public Signal<String> description() {
        return descriptionSignal;
    }

    public void setDescription(String description) {
        itemSignal.update(existing -> shoppingListItemRepository.save(existing.withDescription(description)));
    }

    public Signal<Integer> quantity() {
        return quantitySignal;
    }

    public void setQuantity(int quantity) {
        itemSignal.update(existing -> shoppingListItemRepository.save(existing.withQuantity(quantity)));
    }

    public Signal<Boolean> picked() {
        return pickedSignal;
    }

    public void setPicked(boolean picked) {
        itemSignal.update(existing -> shoppingListItemRepository.save(existing.withPicked(picked)));
    }
}
