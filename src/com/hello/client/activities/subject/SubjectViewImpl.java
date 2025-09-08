package com.hello.client.activities.subject;

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.client.activities.basic.AbstractCourseListViewImpl;

public class SubjectViewImpl extends AbstractCourseListViewImpl implements SubjectView {

    private static SubjectViewImplUiBinder uiBinder = GWT.create(SubjectViewImplUiBinder.class);

    interface SubjectViewImplUiBinder extends UiBinder<Widget, SubjectViewImpl> {}

    @UiField
    FlowPanel courseListPanel;
    @UiField
    Label subjectHeading;

    public SubjectViewImpl() {
        this.layout.getContainerPanel().add(uiBinder.createAndBindUi(this));
        
        super.courseListPanel = this.courseListPanel;
        super.subjectHeading = this.subjectHeading;
    }
}