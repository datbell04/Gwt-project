package com.hello.client.activities.sidebar;

import com.hello.client.activities.basic.BasicView;
import com.hello.shared.model.Subject;
import org.gwtbootstrap3.client.ui.AnchorListItem;
import java.util.List;
import com.google.gwt.user.client.ui.Image;
import org.gwtbootstrap3.client.ui.Button;

public interface SideBarView extends BasicView {
    void setSubjects(List<Subject> subjects);
    void setActiveMenu(int subjectId);
    List<AnchorListItem> getMenuItems();
    List<Subject> getSubjects();
    Image getLogo();
    Button getHamburgerButton();
}


