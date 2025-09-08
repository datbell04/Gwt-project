package com.hello.client.activities.basic;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.googlecode.mgwt.mvp.client.MGWTAbstractActivity;
import com.hello.client.AppManager;
import com.hello.client.activities.ClientFactory;
import com.hello.client.events.ActionEvent;
import com.hello.client.events.ActionEventHandler;
import com.hello.shared.model.Subject;
import com.hello.shared.rpc.SubjectServiceAsync;
import com.hello.client.activities.sidebar.SideBarViewImpl;
import org.gwtbootstrap3.client.ui.AnchorListItem;
import com.google.gwt.user.client.rpc.AsyncCallback;
import java.util.List;
import com.google.gwt.place.shared.PlaceController;
import com.hello.client.activities.subject.SubjectPlace;
import com.hello.client.activities.course.CoursePlace;
import com.hello.client.activities.home.HomePlace;
//import com.google.gwt.dom.client.Element;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
//import com.google.gwt.user.client.DOM;
//import com.google.gwt.user.client.Event;

public abstract class BasicActivity extends MGWTAbstractActivity {

    protected ClientFactory clientFactory;
    protected EventBus eventBus;
    protected Place place;

    public BasicActivity(ClientFactory clientFactory, Place place) {
        super();
        this.clientFactory = clientFactory;
        this.place = place;
    }

    public Place getCurrentPlace() {
        return place;
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void start(AcceptsOneWidget panel, EventBus eventBus, final BasicView basicView) {
        this.eventBus = eventBus;
        bind();
        loadSidebarAndData(basicView);
    }

    protected void bind() {
        addHandlerRegistration(eventBus.addHandler(ActionEvent.TYPE, new ActionEventHandler() {
            @Override
            public void onEvent(ActionEvent event) {
                Window.alert("Event : "  + event.getUser().getName());
            }
        }));
    }

    protected void loadSidebarAndData(final BasicView basicView) {
        SideBarViewImpl sidebarPanel = basicView.getLayout().getSidebarPanel();
        SubjectServiceAsync subjectService = AppManager.SUBJECT_SERVICE;
        subjectService.getAllSubjects(new AsyncCallback<List<Subject>>() {
            @Override
            public void onSuccess(List<Subject> result) {
                sidebarPanel.setSubjects(result);

                Place place = getCurrentPlace();
                Subject matchedSubject = null;
                if (place instanceof SubjectPlace) {
                    String subjectToken = ((SubjectPlace) place).getSubjectToken();
                    for (Subject subject : result) {
                        if (subject.getToken().equals(subjectToken)) {
                            matchedSubject = subject;
                            break;
                        }
                    }
                }

                if (matchedSubject != null && !(place instanceof HomePlace)) {
                    sidebarPanel.setActiveMenu(matchedSubject.getId());
                    if (!(place instanceof CoursePlace)) {
                        onSubjectSelected(matchedSubject);
                    }
                }

                if (matchedSubject != null && !(place instanceof HomePlace)) {
                    sidebarPanel.setActiveMenu(matchedSubject.getId());
                    if (!(place instanceof CoursePlace)) {
                        onSubjectSelected(matchedSubject);
                    }
                }

                List<AnchorListItem> items = sidebarPanel.getMenuItems();
                List<Subject> subjects = sidebarPanel.getSubjects();
                for (int i = 0; i < items.size(); i++) {
                    final Subject subject = subjects.get(i);
                    AnchorListItem item = items.get(i);
                    item.addClickHandler(e -> {
                        if (sidebarPanel.isSidebarOpen()) {
                            sidebarPanel.closeSidebar();
                        }
                        Place currentPlace = clientFactory.getPlaceController().getWhere();
                        if (currentPlace instanceof SubjectPlace &&
                            ((SubjectPlace) currentPlace).getSubjectToken().equals(subject.getToken())) {
                            return;
                        }
                        sidebarPanel.setActiveMenu(subject.getId());
                        onSubjectSelected(subject);

                        PlaceController placeController = clientFactory.getPlaceController();
                        placeController.goTo(new SubjectPlace(subject.getToken()));
                    });
                }
            }
            @Override
            public void onFailure(Throwable caught) {
                // handle error
            }
        });
        sidebarPanel.getLogo().addClickHandler(e -> {
            PlaceController placeController = clientFactory.getPlaceController();
            placeController.goTo(new HomePlace());
            if (sidebarPanel.isSidebarOpen()) {
                sidebarPanel.closeSidebar();
            }
        });

        sidebarPanel.getHamburgerButton().addClickHandler(e -> {
            if (!sidebarPanel.isSidebarOpen()) {
                sidebarPanel.openSidebar();
                
            } else {
                sidebarPanel.closeSidebar();
            }
            sidebarPanel.openSidebar();
        });

        sidebarPanel.getSidebarOverlay().addDomHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                sidebarPanel.closeSidebar();
            }
        }, ClickEvent.getType());
    }

    

    
    protected abstract void onSubjectSelected(Subject subject);

    public void loadData() {}

    protected void refreshView() {}

    protected void gotoPage(Place newPlace) {}
    
    
    
    
}