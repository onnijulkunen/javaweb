package com.example.views;

import com.example.base.ui.MainLayout;
import com.example.entities.MyEntity;
import com.example.services.MyEntityService;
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

@PageTitle("My Entities")
@Route(value = "my-entity", layout = MainLayout.class)
@PermitAll
public class MyEntityView extends VerticalLayout {

    private final MyEntityService service;
    Grid<MyEntity> grid = new Grid<>(MyEntity.class);
    TextField filterText = new TextField();
    MyEntityForm form;

    public MyEntityView(MyEntityService service) {
        this.service = service;
        addClassName("my-entity-view");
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
        form = new MyEntityForm();
        form.setWidth("25em");
        form.addSaveListener(this::saveEntity);
        form.addDeleteListener(this::deleteEntity);
        form.addCloseListener(e -> closeEditor());
    }

    private void saveEntity(MyEntityForm.SaveEvent event) {
        service.save(event.entity());
        updateList();
        closeEditor();
    }

    private void deleteEntity(MyEntityForm.DeleteEvent event) {
        service.delete(event.entity());
        updateList();
        closeEditor();
    }

    private void configureGrid() {
        grid.addClassNames("my-entity-grid");
        grid.setSizeFull();
        grid.setColumns("name", "email", "phoneNumber", "address", "city");
        grid.getColumns().forEach(col -> col.setAutoWidth(true));

        grid.asSingleSelect().addValueChangeListener(event -> editEntity(event.getValue()));
    }

    private Component getToolbar() {
        filterText.setPlaceholder("Filter by name...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.addValueChangeListener(e -> updateList());

        Button addEntityButton = new Button("Add Entity");
        addEntityButton.addClickListener(click -> addEntity());

        var toolbar = new HorizontalLayout(filterText, addEntityButton);
        toolbar.addClassName("toolbar");
        return toolbar;
    }

    public void editEntity(MyEntity entity) {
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
        editEntity(new MyEntity());
    }

    private void updateList() {
        grid.setItems(service.findAll(filterText.getValue()));
    }
}
