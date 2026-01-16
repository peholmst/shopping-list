package com.example.shoppinglist.ui;

import com.example.shoppinglist.service.ShoppingListService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

import java.util.Optional;
import java.util.UUID;

@Route("")
class ShoppingListView extends Main implements HasUrlParameter<String> {

    private final ShoppingListService service;

    ShoppingListView(ShoppingListService service) {
        this.service = service;
        addClassName("shopping-list-view");
        setSizeFull();
    }

    @Override
    public void setParameter(BeforeEvent beforeEvent, String shoppingListId) {
        parseShoppingListId(shoppingListId).flatMap(service::findByPublicId).ifPresentOrElse(
                shoppingList -> {
                    removeAll();
                    add(new ShoppingListComponent(shoppingList));
                },
                () -> beforeEvent.forwardTo(StartView.class)
        );
    }

    private Optional<UUID> parseShoppingListId(String shoppingListId) {
        try {
            return Optional.of(UUID.fromString(shoppingListId));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public static void navigateToShoppingListView(UUID shoppingListId) {
        UI.getCurrent().navigate(ShoppingListView.class, shoppingListId.toString());
    }
}
