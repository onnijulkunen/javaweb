package com.example.views;

import com.example.base.ui.MainLayout;
import com.example.entities.ThirdEntity;
import com.example.services.MyEntityService;
import com.example.services.ThirdEntityService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import jakarta.annotation.security.PermitAll;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Third Entities")
@Route(value = "third-entity", layout = MainLayout.class)
@PermitAll
public class ThirdEntityView extends VerticalLayout {

    private final ThirdEntityService service;
    private final MyEntityService myEntityService;
    Grid<ThirdEntity> grid = new Grid<>(ThirdEntity.class);
    TextField filterText = new TextField();
    ThirdEntityForm form;

    public ThirdEntityView(ThirdEntityService service, MyEntityService myEntityService) {
        this.service = service;
        this.myEntityService = myEntityService;
        addClassName("third-entity-view");
        setSizeFull();
        configureGrid();
        configureForm();

        add(getToolbar(), getContent());
        updateList();
        closeEditor();
    }

    private Component getContent() {
        HorizontalLayout content = new HorizontalLayout(grid, form);
        content.setFlexGrow(2, grid);
        content.setFlexGrow(1, form);
        content.addClassNames("content");
        content.setSizeFull();
        return content;
    }

    private void configureForm() {
        form = new ThirdEntityForm(myEntityService.findAll(null));
        form.setWidth("25em");
        form.addSaveListener(this::saveEntity);
        form.addDeleteListener(this::deleteEntity);
        form.addCloseListener(e -> closeEditor());
    }

    private void saveEntity(ThirdEntityForm.SaveEvent event) {
        service.save(event.entity());
        updateList();
        closeEditor();
    }

    private void deleteEntity(ThirdEntityForm.DeleteEvent event) {
        service.delete(event.entity());
        updateList();
        closeEditor();
    }

    private void configureGrid() {
        grid.addClassNames("third-entity-grid");
        grid.setSizeFull();
        grid.setColumns("itemName", "sku", "price", "stockQuantity", "manufacturer");
        grid.addColumn(entity -> entity.getMyEntity() != null ? entity.getMyEntity().getName() : "")
                .setHeader("My Entity (1:N)");
        grid.getColumns().forEach(col -> col.setAutoWidth(true));

        grid.asSingleSelect().addValueChangeListener(event -> editEntity(event.getValue()));
    }

    private Component getToolbar() {
        filterText.setPlaceholder("Filter by item name...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.addValueChangeListener(e -> updateList());

        Button addButton = new Button("Add Entity");
        addButton.addClickListener(click -> addEntity());

        var toolbar = new HorizontalLayout(filterText, addButton);
        toolbar.addClassName("toolbar");
        return toolbar;
    }

    public void editEntity(ThirdEntity entity) {
        if (entity == null) {
            closeEditor();
        } else {
            form.setEntity(entity);
            form.setVisible(true);
            addClassName("editing");
        }
    }

    private void closeEditor() {
        form.setEntity(null);
        form.setVisible(false);
        removeClassName("editing");
    }

    private void addEntity() {
        grid.asSingleSelect().clear();
        editEntity(new ThirdEntity());
    }

    private void updateList() {
        grid.setItems(service.findAll(filterText.getValue()));
    }
}
