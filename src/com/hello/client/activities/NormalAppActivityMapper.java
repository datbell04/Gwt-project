package com.hello.client.activities;

import com.google.gwt.place.shared.Place;
import com.hello.client.activities.contact.ContactActivity;
import com.hello.client.activities.contact.ContactPlace;
import com.hello.client.activities.home.HomeActivity;
import com.hello.client.activities.home.HomePlace;
import com.hello.client.activities.literature.LiteratureActivity;
import com.hello.client.activities.literature.LiteraturePlace;
import com.hello.client.activities.subject.SubjectActivity;
import com.hello.client.activities.subject.SubjectPlace;
import com.hello.client.activities.course.CoursePlace;
import com.hello.client.activities.course.CourseActivity;
import com.hello.client.activities.upload.UploadActivity;
import com.hello.client.activities.upload.UploadPlace;

public class NormalAppActivityMapper implements AsyncActivityMapper {

    private ClientFactory clientFactory;

    public NormalAppActivityMapper(ClientFactory clientFactory){
        this.clientFactory = clientFactory;
    }

    @Override
    public void getActivity(final Place place, final ActivityCallbackHandler activityCallbackHandler) {
        if (place instanceof ContactPlace) {
            activityCallbackHandler.onRecieveActivity(new ContactActivity(clientFactory, place));
        }
        else if (place instanceof LiteraturePlace) {
            activityCallbackHandler.onRecieveActivity(new LiteratureActivity(clientFactory, place));
        }
        else if (place instanceof HomePlace) {
            activityCallbackHandler.onRecieveActivity(new HomeActivity(clientFactory, place));
        }
        else if (place instanceof CoursePlace) {
            activityCallbackHandler.onRecieveActivity(new CourseActivity(clientFactory, place));
        }
        else if (place instanceof SubjectPlace) {
            activityCallbackHandler.onRecieveActivity(new SubjectActivity(clientFactory, place));
        }
        else if (place instanceof UploadPlace) {
            activityCallbackHandler.onRecieveActivity(new UploadActivity(clientFactory, place));
        }
    }
}