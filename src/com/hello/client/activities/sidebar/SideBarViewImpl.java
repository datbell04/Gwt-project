package com.hello.client.activities.sidebar;

import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.ui.Composite;
import com.google.gwt.user.client.ui.Widget;
import com.google.gwt.user.client.ui.FlowPanel;
import org.gwtbootstrap3.client.ui.AnchorListItem;
import com.hello.shared.model.Subject;
import com.hello.client.activities.basic.BasicViewImpl;
import java.util.List;
import java.util.ArrayList;
import com.google.gwt.user.client.ui.Image;
import org.gwtbootstrap3.client.ui.Button;
import com.google.gwt.user.client.ui.HTMLPanel;

public class SideBarViewImpl extends Composite implements SideBarView {

    interface SideBarUiBinder extends UiBinder<Widget, SideBarViewImpl> {}
    private static SideBarUiBinder uiBinder = GWT.create(SideBarUiBinder.class);

    @UiField FlowPanel menuContainer;
    @UiField Image logo;
    @UiField Button hamburgerButton;
    @UiField HTMLPanel sidebarOverlay;
    @UiField HTMLPanel sidebarPanelRoot;

    private List<AnchorListItem> menuItems = new ArrayList<>();
    private List<Subject> subjects = new ArrayList<>();

    public SideBarViewImpl() {
        initWidget(uiBinder.createAndBindUi(this));
    }

    @Override
    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
        menuContainer.clear();
        menuItems.clear();
        for (Subject subject : subjects) {
            AnchorListItem item = new AnchorListItem(subject.getName());
            item.addStyleName("menuItem"); 
            menuItems.add(item);
            menuContainer.add(item);
        }
    }

    @Override
    public void setActiveMenu(int subjectId) {
        for (int i = 0; i < menuItems.size(); i++) {
            AnchorListItem item = menuItems.get(i);
            if (subjects.get(i).getId() == subjectId) {
                item.addStyleName("sbactiveMenuItem");
            } else {
                item.removeStyleName("sbactiveMenuItem");
            }
        }
    }
    
    @Override
    public Image getLogo() {
        return logo;
    }
    @Override
    public List<AnchorListItem> getMenuItems() {
        return menuItems;
    }

    @Override
    public List<Subject> getSubjects() {
        return subjects;
    }

    @Override
    public Widget asWidget() {
        return this;
    }

    @Override
    public BasicViewImpl.Layout getLayout() {
        return null;
    }

    @Override
    public void refreshView() {}

    public Button getHamburgerButton() {
        return hamburgerButton;
    }

    public HTMLPanel getSidebarOverlay() {
        return sidebarOverlay;
    }

    public HTMLPanel getSidebarPanelRoot() {
        return sidebarPanelRoot;
    }

    public void openSidebar() {
        sidebarPanelRoot.addStyleName("sidebar-open");
        sidebarOverlay.setVisible(true);
    }

    public void closeSidebar() {
        sidebarPanelRoot.removeStyleName("sidebar-open");
        sidebarOverlay.setVisible(false);
    }

    public boolean isSidebarOpen() {
        return sidebarPanelRoot.getStyleName().contains("sidebar-open");
    }
}