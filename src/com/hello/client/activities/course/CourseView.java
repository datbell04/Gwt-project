package com.hello.client.activities.course;

import com.hello.shared.model.Course;
import com.hello.client.activities.basic.BasicView;
import com.google.gwt.user.client.ui.Button;

public interface CourseView extends BasicView {
    void setSubject(String headingText);
    void setCourseDetail(Course course);
    Button getRegisterButton();
    Button getUploadStudentButton(); 
}