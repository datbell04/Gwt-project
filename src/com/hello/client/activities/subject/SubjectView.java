package com.hello.client.activities.subject;

import java.util.List;
import com.hello.shared.model.Course;
import com.hello.client.activities.basic.BasicView;
import com.google.gwt.user.client.ui.FlowPanel;

public interface SubjectView extends BasicView {
    void setSubject(String headingText);
    void setCourses(List<Course> courses);
    List<FlowPanel> getCourseCards();
}