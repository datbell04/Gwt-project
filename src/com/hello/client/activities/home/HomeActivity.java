package com.hello.client.activities.home;

import java.util.List;

import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceController;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.google.gwt.user.client.ui.FlowPanel;
import com.hello.client.AppManager;
import com.hello.client.activities.ClientFactory;
import com.hello.client.activities.basic.BasicActivity;
import com.hello.client.activities.course.CoursePlace;
//import com.hello.client.activities.subject.SubjectPlace;
import com.hello.shared.model.Course;
import com.hello.shared.model.Subject;
import com.hello.shared.rpc.CourseServiceAsync;
//import com.hello.client.activities.home.HomePlace;

public class HomeActivity extends BasicActivity {

    private HomeView view;

    public HomeActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        view = clientFactory.getHomeView();
        panel.setWidget(view.asWidget());
        super.start(panel, eventBus, view);
        if (place instanceof HomePlace) {
            HomePlace hp = (HomePlace) place;
            loadAllCourses(hp.getToken());
        }


    }
    public void loadAllCourses(String Token) {

      CourseServiceAsync rpc = AppManager.COURSE_SERVICE;
      rpc.getAllCourses(new AsyncCallback<List<Course>>() {
          @Override
          public void onFailure(Throwable caught) {
              view.setSubject("Không có khoá học nào");

          }
          @Override
          public void onSuccess(List<Course> result) {
//          	Window.alert("hihi");
              view.setCourses(result);
              if (result != null && !result.isEmpty()) {
                  List<FlowPanel> cards = view.getCourseCards();
                  for (int i = 0; i < result.size(); i++) {
                      final Course course = result.get(i);
                      FlowPanel card = cards.get(i);
                      card.addDomHandler(e -> {
                          PlaceController placeController = clientFactory.getPlaceController();
                          placeController.goTo(new CoursePlace(course.getSubjectToken(), course.getToken()));
                      }, ClickEvent.getType());
                  }
              } else {
                  view.setSubject("Không có khoá học nào");
              }
          }
      });
  }

    @Override
    protected void onSubjectSelected(Subject subject) {

        if (place instanceof HomePlace) {
            loadAllCourses(((HomePlace) place).getToken());
        }
    }
}