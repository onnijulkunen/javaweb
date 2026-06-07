package com.example.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.example.base.ui.MainLayout;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.theme.lumo.LumoUtility;

import jakarta.annotation.security.PermitAll;

@PageTitle("Päänäkymä")
@Route(value = "", layout = MainLayout.class)
@AnonymousAllowed
public class MainView extends VerticalLayout {

    public MainView() {
        setSpacing(false);
        setPadding(false);
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        H1 welcome = new H1("Tervetuloa sovellukseen");
        welcome.addClassNames(LumoUtility.Margin.Top.XLARGE, LumoUtility.Margin.Bottom.MEDIUM);
        
        Paragraph desc = new Paragraph("Tämä on Vaadin + Spring Boot -harjoitustyö, joka toteuttaa SPA-rakenteen.");
        desc.addClassNames(LumoUtility.TextColor.SECONDARY, LumoUtility.Margin.Bottom.XLARGE);

        HorizontalLayout cards = new HorizontalLayout();
        cards.setWidthFull();
        cards.setJustifyContentMode(JustifyContentMode.CENTER);
        cards.setPadding(true);
        cards.setSpacing(true);

        cards.add(createCard("Käyttäjät", "1,234", VaadinIcon.USERS, LumoUtility.Background.PRIMARY_10));
        cards.add(createCard("Tilaukset", "456", VaadinIcon.CART, LumoUtility.Background.SUCCESS_10));
        cards.add(createCard("Tulot", "€12.4k", VaadinIcon.MONEY, LumoUtility.Background.CONTRAST_10));

        add(welcome, desc, cards);
    }

    private VerticalLayout createCard(String title, String value, VaadinIcon icon, String bgColor) {
        VerticalLayout card = new VerticalLayout();
        card.setWidth("250px");
        card.setPadding(true);
        card.setSpacing(false);
        card.setAlignItems(Alignment.CENTER);
        card.addClassNames(bgColor, LumoUtility.BorderRadius.LARGE, LumoUtility.BoxShadow.MEDIUM);

        Icon i = icon.create();
        i.setSize("40px");
        i.addClassNames(LumoUtility.Margin.Bottom.SMALL);

        Span titleSpan = new Span(title);
        titleSpan.addClassNames(LumoUtility.FontSize.SMALL, LumoUtility.TextColor.SECONDARY);

        H2 valueH2 = new H2(value);
        valueH2.addClassNames(LumoUtility.Margin.NONE);

        card.add(i, titleSpan, valueH2);
        return card;
    }
}
