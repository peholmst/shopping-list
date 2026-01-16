package com.example.shoppinglist;

import com.example.shoppinglist.service.ShoppingListService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

import java.util.UUID;

@Route("shopping-list")
class ShoppingListView extends Main implements HasUrlParameter<String> {

    private final ShoppingListService service;

    ShoppingListView(ShoppingListService service) {
        this.service = service;
        addClassName("shopping-list-view");
        setSizeFull();
    }

    @Override
    public void setParameter(BeforeEvent beforeEvent, String shoppingListId) {
        var id = UUID.fromString(shoppingListId);
        service.findByPublicId(id).ifPresentOrElse(
                shoppingList -> {
                    removeAll();
                    add(new ShoppingListComponent(shoppingList));
                },
                StartView::navigateToStartView
        );
    }

    public static void navigateToShoppingListView(UUID shoppingListId) {
        UI.getCurrent().navigate(ShoppingListView.class, shoppingListId.toString());
    }
}
