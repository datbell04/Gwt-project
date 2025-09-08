package com.hello.client.activities.course;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.hello.client.activities.ClientFactory;
import com.hello.shared.model.Course;
import com.hello.shared.model.Subject;
import com.hello.shared.rpc.CourseServiceAsync;
import com.hello.client.AppManager;
import com.hello.client.activities.basic.BasicActivity;

public class CourseActivity extends BasicActivity {

    private CourseView view;

    public CourseActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        view = clientFactory.getCourseView();
        panel.setWidget(view.asWidget());
        super.start(panel, eventBus, view);
        view.getUploadStudentButton().addClickHandler(event -> {
            clientFactory.getPlaceController().goTo(
                new com.hello.client.activities.upload.UploadPlace("dshs")
            );
        });


        if (place instanceof CoursePlace) {
            CoursePlace cp = (CoursePlace) place;
            loadCourseDetail(cp.getCourseToken());
        }
        
    }

    public void loadCourseDetail(String courseToken) {
        CourseServiceAsync rpc = AppManager.COURSE_SERVICE;
        rpc.getCourseDetail(courseToken, new AsyncCallback<Course>() {
            @Override
            public void onFailure(Throwable caught) {
                view.setSubject("Không tìm thấy khoá học");
                view.setCourseDetail(null);
            }
            @Override
            public void onSuccess(Course course) {
                if (course != null) {
                    view.setSubject(course.getTitle());
                    view.setCourseDetail(course);
                } else {
                    view.setSubject("Không tìm thấy khoá học");
                    view.setCourseDetail(null);
                }
            }
        });
    }
    @Override
    protected void onSubjectSelected(Subject subject) {
        // Không xử lý gì ở đây nữa
    }
}