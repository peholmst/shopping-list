package com.example.shoppinglist;

import com.example.shoppinglist.service.ShoppingListService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Shopping List")
class StartView extends Main {

    private final ShoppingListService service;

    // TODO List shopping lists (how do I know which ones are mine?)

    StartView(ShoppingListService service) {
        this.service = service;

        var newShoppingListTitleField = new TextField();
        newShoppingListTitleField.setPlaceholder("New Shopping List");

        var createShoppingListButton = new Button("Create", e -> createShoppingList(newShoppingListTitleField.getValue()));

        add(newShoppingListTitleField, createShoppingListButton);
    }

    private void createShoppingList(String title) {
        var publicId = service.create(title).publicId();
        ShoppingListView.navigateToShoppingListView(publicId);
    }

    public static void navigateToStartView() {
        UI.getCurrent().navigate(StartView.class);
    }
}
