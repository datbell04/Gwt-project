package com.hello.client.activities.home;

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.client.activities.basic.AbstractCourseListViewImpl;

public class HomeViewImpl extends AbstractCourseListViewImpl implements HomeView  {

    private static HomeViewImplUiBinder uiBinder = GWT.create(HomeViewImplUiBinder.class);

    interface HomeViewImplUiBinder extends UiBinder<Widget, HomeViewImpl> {}

    @UiField
    FlowPanel courseListPanel;
    @UiField
    Label subjectHeading;

    public HomeViewImpl() {
        this.layout.getContainerPanel().add(uiBinder.createAndBindUi(this));
        
        super.courseListPanel = this.courseListPanel;
        super.subjectHeading = this.subjectHeading;
    }
}