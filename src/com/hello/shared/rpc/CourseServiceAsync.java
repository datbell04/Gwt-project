package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.AsyncCallback;
import com.hello.shared.model.Course;
import java.util.List;

public interface CourseServiceAsync {
    void getCoursesBySubjectId(int maMh, AsyncCallback<List<Course>> callback);
    void getCourseDetail(String courseToken, AsyncCallback<Course> callback);
    void getAllCourses(AsyncCallback<List<Course>> callback);
    void getCoursesBySubjectToken(String subjectToken, AsyncCallback<List<Course>> callback);
}