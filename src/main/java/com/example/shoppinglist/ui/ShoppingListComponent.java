package com.example.shoppinglist.ui;

import com.example.shoppinglist.service.ActiveShoppingList;
import com.vaadin.flow.component.ComponentEffect;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.signals.ReferenceSignal;

class ShoppingListComponent extends Composite<VerticalLayout> {

    // TODO Error handling?

    ShoppingListComponent(ActiveShoppingList shoppingList) {
        // Create components
        var titleEditMode = new ReferenceSignal<>(false);

        var titleHeader = new H1();
        titleHeader.bindText(shoppingList.title());
        titleHeader.bindVisible(titleEditMode.map(v -> !v));

        var titleField = new TextField();
        titleField.setPlaceholder("Title");
        titleField.setValueChangeMode(ValueChangeMode.LAZY);
        ComponentEffect.bind(titleField, shoppingList.title(), TextField::setValue);
        CustomBindingUtils.bindClientValue(titleField, shoppingList::setTitle);
        titleField.bindVisible(titleEditMode);

        var editTitleButton = new Button("Edit Title", event -> titleEditMode.value(true));
        editTitleButton.bindVisible(titleEditMode.map(v -> !v));

        var doneEditingButton = new Button("Done", event -> titleEditMode.value(false));
        doneEditingButton.bindVisible(titleEditMode);

        var itemsLayout = new VerticalLayout();
        CustomBindingUtils.bindChildren(itemsLayout, shoppingList.items(), ShoppingListItemComponent::new);

        var newItemDescriptionField = new TextField();
        newItemDescriptionField.setPlaceholder("Add item");

        var newItemQuantityField = new IntegerField();
        newItemQuantityField.setValue(1);
        newItemQuantityField.setStepButtonsVisible(true);

        var addItemButton = new Button("Add", event -> {
            // TODO Could signals be used here to make something simpler?
            shoppingList.addItem(newItemDescriptionField.getValue(), newItemQuantityField.getValue());
            newItemDescriptionField.clear();
            newItemQuantityField.setValue(1);
        });

        // Layout components
        var layout = getContent();
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.STRETCH);

        var header = new HorizontalLayout(titleHeader, titleField, editTitleButton, doneEditingButton);
        header.setFlexGrow(1, titleHeader, titleField);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.BASELINE);
        layout.add(header);

        itemsLayout.setPadding(false);
        itemsLayout.setAlignItems(FlexComponent.Alignment.STRETCH);

        var itemsScroller = new Scroller(itemsLayout);
        layout.add(itemsScroller);

        var newItemLayout = new HorizontalLayout(newItemDescriptionField, newItemQuantityField, addItemButton);
        newItemLayout.setWrap(true);
        newItemLayout.setFlexGrow(1, newItemDescriptionField);
        newItemLayout.setFlexGrow(1, addItemButton);
        layout.add(newItemLayout);
    }
}
