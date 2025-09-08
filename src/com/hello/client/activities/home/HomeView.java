package com.hello.client.activities.home;

import java.util.List;
import com.google.gwt.user.client.ui.FlowPanel;
import com.hello.client.activities.basic.BasicView;
import com.hello.shared.model.Course;

public interface HomeView extends BasicView {
    void setSubject(String headingText);
    void setCourses(List<Course> courses);
    List<FlowPanel> getCourseCards();
}