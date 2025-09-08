package com.hello.client.activities.basic.widget;

import org.gwtbootstrap3.client.ui.AnchorButton;

import org.gwtbootstrap3.client.ui.DropDownMenu;
import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Composite;
import com.google.gwt.user.client.ui.Widget;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import org.gwtbootstrap3.client.ui.AnchorListItem;
import com.google.gwt.place.shared.PlaceController;
import com.hello.client.activities.activities.LiteraturePlace;


public class SidebarPanel extends Composite {

    private static SidebarPanelUiBinder uiBinder = GWT.create(SidebarPanelUiBinder.class);

    interface SidebarPanelUiBinder extends UiBinder<Widget, SidebarPanel> {
    }

    @UiField
    AnchorButton sidebarDropdownButton;

    @UiField
    DropDownMenu sidebarDropdownMenu;
    
    @UiField
    AnchorListItem literatureMenuItem;
    public SidebarPanel() {
        initWidget(uiBinder.createAndBindUi(this));
        sidebarDropdownMenu.setVisible(false); 

        sidebarDropdownButton.addClickHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                sidebarDropdownMenu.setVisible(!sidebarDropdownMenu.isVisible());
            }
        });
    }

    public AnchorButton getSidebarDropdownButton() {
        return sidebarDropdownButton;
    }

    public DropDownMenu getSidebarDropdownMenu() {
        return sidebarDropdownMenu;
    }
}