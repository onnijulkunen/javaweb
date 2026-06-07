package com.example.base.ui;

import com.example.views.*;
import com.example.security.SecurityService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Footer;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.theme.lumo.LumoUtility;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class MainLayout extends AppLayout {

    private final SecurityService securityService;
    private final Footer footer = new Footer();

    public MainLayout(SecurityService securityService) {
        this.securityService = securityService;

        setPrimarySection(Section.DRAWER);

        addHeaderContent();
        addDrawerContent();
        createFooterContent();
    }

    private void addHeaderContent() {
        DrawerToggle toggle = new DrawerToggle();
        toggle.setAriaLabel("Menu toggle");

    
        H1 title = new H1("Vaadin Harjoitustyö");
        title.getStyle().set("font-size", "var(--lumo-font-size-l)")
                .set("margin", "0");
    
        HorizontalLayout header = new HorizontalLayout(toggle, title);
    
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && !(authentication.getPrincipal() instanceof String)) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            Span username = new Span("Kirjautunut: " + userDetails.getUsername());
            username.getStyle().set("margin-left", "auto");
            username.getStyle().set("margin-right", "1em");
            
            Button logout = new Button("Kirjaudu ulos", click -> securityService.logout());
            header.add(username, logout);
        }
    
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.expand(title);
        header.setWidthFull();
        header.addClassNames("py-0", "px-m");
    
        addToNavbar(header);
    }

    private void addDrawerContent() {
        SideNav nav = new SideNav();
        nav.addItem(new SideNavItem("Päänäkymä", MainView.class, VaadinIcon.HOME.create()));
        nav.addItem(new SideNavItem("Entiteetti 1", MyEntityView.class, VaadinIcon.DATABASE.create()));
        nav.addItem(new SideNavItem("Entiteetti 2 (1:1)", SecondEntityView.class, VaadinIcon.CONNECT.create()));
        nav.addItem(new SideNavItem("Entiteetti 3 (1:N)", ThirdEntityView.class, VaadinIcon.LIST.create()));
        nav.addItem(new SideNavItem("Entiteetti 4 (M:N)", FourthEntityView.class, VaadinIcon.CLUSTER.create()));
        nav.addItem(new SideNavItem("Edistynyt haku", AdvancedSearchView.class, VaadinIcon.SEARCH.create()));
        nav.addItem(new SideNavItem("Tyylidemo", StyleDemoView.class, VaadinIcon.PAINT_ROLL.create()));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth.getPrincipal() instanceof String)) {
            nav.addItem(new SideNavItem("Profiili", ProfileView.class, VaadinIcon.USER.create()));
            nav.addItem(new SideNavItem("Kirjautuneet", PrivateView.class, VaadinIcon.LOCK.create()));
            
            if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_USER") || a.getAuthority().equals("ROLE_SUPER"))) {
                nav.addItem(new SideNavItem("User & Super", UserSuperView.class, VaadinIcon.USERS.create()));
            }
            if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                nav.addItem(new SideNavItem("Admin", AdminView.class, VaadinIcon.KEY.create()));
            }
        }

        addToDrawer(nav);
    }

    private void createFooterContent() {
        footer.addClassNames(
            LumoUtility.Background.CONTRAST_5,
            LumoUtility.Padding.MEDIUM,
            LumoUtility.TextAlignment.CENTER,
            LumoUtility.FontSize.SMALL,
            LumoUtility.Border.TOP,
            LumoUtility.BorderColor.CONTRAST_10,
            LumoUtility.Width.FULL
        );

        Span author = new Span("Tekijä: Junie Developer");
        author.addClassNames(LumoUtility.FontWeight.BOLD);
        
        Span copyright = new Span(" © 2026 Kaikki oikeudet pidätetään.");
        
        HorizontalLayout links = new HorizontalLayout();
        links.addClassNames(LumoUtility.JustifyContent.CENTER, LumoUtility.Margin.Top.SMALL);
        links.add(new Anchor("https://vaadin.com", "Vaadin Docs"), 
                  new Anchor("https://spring.io", "Spring Framework"));

        VerticalLayout layout = new VerticalLayout(author, copyright, links);
        layout.addClassNames(LumoUtility.AlignItems.CENTER, LumoUtility.Padding.NONE);
        layout.setSpacing(false);
        
        footer.add(layout);
    }

    @Override
    public void setContent(Component content) {
        if (content != null) {
            VerticalLayout wrapper = new VerticalLayout(content, footer);
            wrapper.setSizeFull();
            wrapper.setPadding(false);
            wrapper.setSpacing(false);
            wrapper.expand(content);
            super.setContent(wrapper);
        } else {
            super.setContent(null);
        }
    }
}