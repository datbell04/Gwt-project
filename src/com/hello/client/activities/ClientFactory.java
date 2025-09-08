package com.hello.client.activities;

import com.google.gwt.place.shared.PlaceController;
import com.hello.client.activities.subject.SubjectView;
import com.google.web.bindery.event.shared.EventBus;
import com.hello.client.activities.basic.BasicView;
import com.hello.client.activities.contact.ContactView;
import com.hello.client.activities.home.HomeView;
import com.hello.client.activities.course.CourseView;
import com.hello.client.activities.upload.UploadView;

public interface ClientFactory {
	public PlaceController getPlaceController();
    public EventBus getEventBus();
    public HomeView getHomeView();
    public ContactView getContactView();
    public BasicView getBasicView();
    public SubjectView getSubjectView();
    public CourseView getCourseView();
    public UploadView getUploadView();
}