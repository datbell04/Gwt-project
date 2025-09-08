package com.hello.client.activities.literature;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.hello.client.activities.ClientFactory;
import com.hello.client.activities.basic.BasicActivity;
import com.hello.shared.model.Subject;
public class LiteratureActivity extends BasicActivity {
    private LiteratureView view;

    public LiteratureActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        view = new LiteratureViewImpl();
        panel.setWidget(view.asWidget());
        super.start(panel, eventBus, view);
        // TODO: load data for literature courses
    }
    @Override
    protected void onSubjectSelected(Subject subject) {

    }
}