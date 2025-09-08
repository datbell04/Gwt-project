package com.hello.client.activities;

import com.google.gwt.place.shared.PlaceController;
import com.hello.client.activities.subject.SubjectView;
import com.hello.client.activities.subject.SubjectViewImpl;
import com.google.web.bindery.event.shared.EventBus;
import com.google.web.bindery.event.shared.SimpleEventBus;
import com.hello.client.activities.basic.BasicView;
import com.hello.client.activities.basic.BasicViewImpl;
import com.hello.client.activities.contact.ContactView;
import com.hello.client.activities.contact.ContactViewImpl;
import com.hello.client.activities.home.HomeView;
import com.hello.client.activities.home.HomeViewImpl;
import com.hello.client.activities.course.CourseView;
import com.hello.client.activities.course.CourseViewImpl;
import com.hello.client.activities.upload.UploadView; 
import com.hello.client.activities.upload.UploadViewImpl;



public class ClientFactoryImpl implements ClientFactory {

    protected SimpleEventBus eventBus;
    protected PlaceController placeController;
    private HomeView homeView;
    private ContactView contactView;
    private BasicView basicView = new BasicViewImpl();
    private SubjectView subjectView;
    private CourseView courseView;
    private UploadView uploadView;
    
    
    public ClientFactoryImpl() {
        eventBus = new SimpleEventBus();
        placeController = new PlaceController(eventBus);
    }

    @Override
    public ContactView getContactView() {
        if (contactView == null) contactView = new ContactViewImpl();
        return contactView;
    }

    @Override
    public HomeView getHomeView() {
        if (homeView == null) homeView = new HomeViewImpl();
        return homeView;
    }

    @Override
    public PlaceController getPlaceController() {
        return placeController;
    }

    @Override
    public EventBus getEventBus() {
        return eventBus;
    }

    @Override
    public BasicView getBasicView() {
        return basicView;
    }
    @Override
    public SubjectView getSubjectView() {
        if (subjectView == null) {
            subjectView = new SubjectViewImpl();
        }
        return subjectView;
    }
    @Override
    public CourseView getCourseView() {
        if (courseView == null) {
        	courseView = new CourseViewImpl();
        }
        return courseView;
    }
    @Override
    public UploadView getUploadView() { 
        if (uploadView == null) {
            uploadView = new UploadViewImpl();
        }
        return uploadView;
    }
    
    
    
}