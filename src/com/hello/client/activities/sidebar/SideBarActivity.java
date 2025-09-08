package com.hello.client.activities.sidebar;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.googlecode.mgwt.mvp.client.MGWTAbstractActivity;
import com.hello.client.activities.sidebar.SideBarView;
import com.hello.client.activities.sidebar.SideBarViewImpl;

public class SideBarActivity extends MGWTAbstractActivity implements SideBarView.Presenter {

    protected SideBarView view;
    protected Place place;

    public SideBarActivity(Place place) {
        this.place = place;
        this.view = new SideBarViewImpl();
        this.view.setPresenter(this);
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        panel.setWidget(view.asWidget());

        view.setActiveMenu(1);
    }

    @Override
    public void onMenuSelected(int subjectId, String subjectName) {

    }
}