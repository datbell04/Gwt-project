package com.hello.client.activities;

import com.google.gwt.place.shared.PlaceHistoryMapper;
import com.google.gwt.place.shared.WithTokenizers;
import com.hello.client.activities.home.HomePlace;
import com.hello.client.activities.subject.SubjectPlace;
import com.hello.client.activities.course.CoursePlace;
import com.hello.client.activities.upload.UploadPlace;


@WithTokenizers({
    HomePlace.Tokenizer.class,
    SubjectPlace.Tokenizer.class,
    CoursePlace.Tokenizer.class,
    UploadPlace.Tokenizer.class
})
public interface MyPlaceHistoryMapper extends PlaceHistoryMapper {}