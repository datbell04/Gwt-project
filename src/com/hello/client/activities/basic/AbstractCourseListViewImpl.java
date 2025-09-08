package com.hello.client.activities.basic;

import java.util.List;
import java.util.ArrayList;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Image;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.shared.model.Course;

public abstract class AbstractCourseListViewImpl extends BasicViewImpl {

    protected FlowPanel courseListPanel;
    protected Label subjectHeading;

    public void setSubject(String headingText) {
        subjectHeading.setText(headingText);
    }

    public void setCourses(List<Course> courses) {
        courseListPanel.clear();
        if (courses == null) return;
        for (Course course : courses) {
            FlowPanel card = createCourseCard(course);
            courseListPanel.add(card);
        }
    }

    protected FlowPanel createCourseCard(Course course) {
        FlowPanel card = new FlowPanel();
        card.addStyleName("courseCard");
       
        card.addStyleName("col-xs-5 -sm-5 col-md-4 col-lg-4");
        card.addStyleName("mb-2"); 
        card.addStyleName("px-2");
        Image img = new Image(course.getImageUrl());
        img.addStyleName("courseImg");
        card.add(img);
        Label title = new Label(course.getTitle());
        title.addStyleName("courseTitle");
        card.add(title);
        Label price = new Label(course.getPrice() + " VND");
        price.addStyleName("coursePrice");
        card.add(price);
        return card;
    }

    public List<FlowPanel> getCourseCards() {
        List<FlowPanel> cards = new ArrayList<>();
        for (int i = 0; i < courseListPanel.getWidgetCount(); i++) {
            Widget w = courseListPanel.getWidget(i);
            if (w instanceof FlowPanel) {
                cards.add((FlowPanel) w);
            }
        }
        return cards;
    }
}