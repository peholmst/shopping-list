package com.example.shoppinglist;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEffect;
import com.vaadin.flow.component.HasComponents;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.function.SerializableConsumer;
import com.vaadin.flow.function.SerializableFunction;
import com.vaadin.signals.Signal;

import java.util.List;

public final class CustomBindingUtils {

    private CustomBindingUtils() {
    }

    // TODO The methods here should arguably be a part of the framework

    // TODO Come up with better names for the methods here

    public static <V> void bindClientValue(HasValue<?, V> owner, SerializableConsumer<V> callback) {
        owner.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                callback.accept(event.getValue());
            }
        });
    }

    public static <T, PARENT extends Component & HasComponents> void bindChildren(PARENT parent, Signal<List<T>> list, SerializableFunction<T, Component> childFactory) {
        // TODO This is very inefficient. Proof of concept only.
        ComponentEffect.effect(parent, () -> {
            parent.removeAll();
            list.value().forEach(item -> parent.add(childFactory.apply(item)));
        });
    }
}
