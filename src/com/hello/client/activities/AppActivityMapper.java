//package com.hello.client.activities;
//
//import com.google.gwt.activity.shared.Activity;
//import com.google.gwt.activity.shared.ActivityMapper;
//import com.google.gwt.place.shared.Place;
//import com.hello.client.activities.home.HomeActivity;
//import com.hello.client.activities.home.HomePlace;
//import com.hello.client.activities.subject.SubjectPlace;
//import com.hello.client.activities.course.CoursePlace;
//import com.hello.client.activities.course.CourseActivity;
//
//public class AppActivityMapper implements ActivityMapper {
//    private final ClientFactory clientFactory;
//
//    public AppActivityMapper(ClientFactory clientFactory) {
//        this.clientFactory = clientFactory;
//    }
//
//    @Override
//    public Activity getActivity(Place place) {
//        if (place instanceof CoursePlace) {
//            return new CourseActivity(clientFactory, place);
//        }
//
//        if (place instanceof SubjectPlace || place instanceof HomePlace) {
//            return new HomeActivity(clientFactory, place);
//        }
//        return null;
//    }
//}