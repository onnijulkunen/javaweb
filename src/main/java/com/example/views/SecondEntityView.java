package com.example.views;

import com.example.base.ui.MainLayout;
import com.example.entities.SecondEntity;
import com.example.services.MyEntityService;
import com.example.services.SecondEntityService;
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

@PageTitle("Second Entities")
@Route(value = "second-entity", layout = MainLayout.class)
@PermitAll
public class SecondEntityView extends VerticalLayout {

    private final SecondEntityService service;
    private final MyEntityService myEntityService;
    Grid<SecondEntity> grid = new Grid<>(SecondEntity.class);
    TextField filterText = new TextField();
    SecondEntityForm form;

    public SecondEntityView(SecondEntityService service, MyEntityService myEntityService) {
        this.service = service;
        this.myEntityService = myEntityService;
        addClassName("second-entity-view");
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
        form = new SecondEntityForm(myEntityService.findAll(null));
        form.setWidth("25em");
        form.addSaveListener(this::saveEntity);
        form.addDeleteListener(this::deleteEntity);
        form.addCloseListener(e -> closeEditor());
    }

    private void saveEntity(SecondEntityForm.SaveEvent event) {
        service.save(event.entity());
        updateList();
        closeEditor();
    }

    private void deleteEntity(SecondEntityForm.DeleteEvent event) {
        service.delete(event.entity());
        updateList();
        closeEditor();
    }

    private void configureGrid() {
        grid.addClassNames("second-entity-grid");
        grid.setSizeFull();
        grid.setColumns("description", "note", "priority", "category", "status");
        grid.addColumn(entity -> entity.getMyEntity() != null ? entity.getMyEntity().getName() : "")
                .setHeader("My Entity (1:1)");
        grid.getColumns().forEach(col -> col.setAutoWidth(true));

        grid.asSingleSelect().addValueChangeListener(event -> editEntity(event.getValue()));
    }

    private Component getToolbar() {
        filterText.setPlaceholder("Filter by description...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.addValueChangeListener(e -> updateList());

        Button addButton = new Button("Add Entity");
        addButton.addClickListener(click -> addEntity());

        var toolbar = new HorizontalLayout(filterText, addButton);
        toolbar.addClassName("toolbar");
        return toolbar;
    }

    public void editEntity(SecondEntity entity) {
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
        editEntity(new SecondEntity());
    }

    private void updateList() {
        grid.setItems(service.findAll(filterText.getValue()));
    }
}
