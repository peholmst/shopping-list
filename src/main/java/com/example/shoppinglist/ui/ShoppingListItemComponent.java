package com.example.shoppinglist.ui;

import com.example.shoppinglist.service.ActiveShoppingListItem;
import com.vaadin.flow.component.ComponentEffect;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

class ShoppingListItemComponent extends Composite<HorizontalLayout> {

    // TODO Error handling?

    ShoppingListItemComponent(ActiveShoppingListItem item) {
        // Create components
        var descriptionField = new TextField();
        descriptionField.setValueChangeMode(ValueChangeMode.LAZY);
        descriptionField.setPlaceholder("Description");
        ComponentEffect.bind(descriptionField, item.description(), TextField::setValue);
        CustomBindingUtils.bindClientValue(descriptionField, item::setDescription);
        ComponentEffect.bind(descriptionField, item.picked(), TextField::setReadOnly);

        var quantityField = new IntegerField();
        quantityField.setPlaceholder("Quantity");
        quantityField.setStepButtonsVisible(true);
        ComponentEffect.bind(quantityField, item.quantity(), IntegerField::setValue);
        CustomBindingUtils.bindClientValue(quantityField, item::setQuantity);
        ComponentEffect.bind(quantityField, item.picked(), IntegerField::setReadOnly);

        var pickButton = new Button(VaadinIcon.CART.create(), event -> item.setPicked(true));
        pickButton.bindVisible(item.picked().map(v -> !v));

        var unpickButton = new Button(VaadinIcon.CART_O.create(), event -> item.setPicked(false));
        unpickButton.bindVisible(item.picked());

        // Layout components
        var layout = getContent();
        layout.add(descriptionField, quantityField, pickButton, unpickButton);
        layout.setWrap(true);
        layout.setSizeUndefined();
        layout.setFlexGrow(1, descriptionField);
        layout.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.BASELINE);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

        layout.addClassName("shopping-list-item");
        layout.getClassNames().bind("picked", item.picked());
    }
}
