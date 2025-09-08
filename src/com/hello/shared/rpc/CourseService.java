package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import com.hello.shared.model.Course;
import java.util.List;

@RemoteServiceRelativePath("course")
public interface CourseService extends RemoteService {
    List<Course> getCoursesBySubjectId(int maMh);
    Course getCourseDetail(String courseToken);
    List<Course> getAllCourses();
    List<Course> getCoursesBySubjectToken(String subjectToken); 
}