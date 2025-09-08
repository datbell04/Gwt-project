package com.hello.client.activities.course;

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Image;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.client.activities.basic.BasicViewImpl;
import com.hello.shared.model.Course;
import com.google.gwt.user.client.ui.Button;

public class CourseViewImpl extends BasicViewImpl implements CourseView  {

    private static CourseViewImplUiBinder uiBinder = GWT.create(CourseViewImplUiBinder.class);

    interface CourseViewImplUiBinder extends UiBinder<Widget, CourseViewImpl> {}

    @UiField
    Label subjectHeading;

    @UiField
    FlowPanel courseDetailPanel;

    @UiField
    Button uploadStudentButton; // Thêm dòng này

    private Button registerButton;
  //  private  Button uploadStudentButton;

    public CourseViewImpl() {
        this.layout.getContainerPanel().add(uiBinder.createAndBindUi(this));
    }

    @Override
    public void setSubject(String headingText) {
        subjectHeading.setText(headingText);
    }

    @Override
    public void setCourseDetail(Course course) {
        courseDetailPanel.clear();
        if (course != null) {
            FlowPanel courseDetailUI = new FlowPanel();
            courseDetailUI.addStyleName("courseDetail");
            Image img = new Image(course.getImageUrl());
            img.addStyleName("courseDetailImg");

            Label title = new Label(course.getTitle());
            title.addStyleName("courseDetailTitle");

            Label price = new Label(course.getPrice() + " VND");
            price.addStyleName("courseDetailPrice");

            registerButton = new Button("Nhận khoá học");
            registerButton.addStyleName("courseDetailBtn");

            courseDetailUI.add(img);
            courseDetailUI.add(title);
            courseDetailUI.add(price);
            courseDetailUI.add(registerButton);

            courseDetailPanel.add(courseDetailUI);
        }
    }

    @Override
    public Button getRegisterButton() {
        return registerButton;
    }

    

    public Button getUploadStudentButton() {
        return uploadStudentButton;
    }
}