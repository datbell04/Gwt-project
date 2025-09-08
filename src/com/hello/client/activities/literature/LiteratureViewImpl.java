package com.hello.client.activities.literature;

import java.util.List;
//import java.util.Random;
import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Image;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.client.activities.basic.BasicViewImpl;

import com.hello.shared.model.Course;
public class LiteratureViewImpl extends BasicViewImpl implements LiteratureView {
	 private static LiteratureViewImplUibinder uiBinder = GWT.create(LiteratureViewImplUibinder.class);

	    interface LiteratureViewImplUibinder extends UiBinder<Widget, LiteratureViewImpl> {}

	    @UiField
	    FlowPanel LiteratureListPanel;

//	    private static final String[] IMAGE_LIST = {
//	        "image1.png",
//	        "image2.png",
//	        "image3.png",
//	        "image4.png"
//	    };
//	    private static final Random RANDOM = new Random();
	//
//	    private String getRandomImageUrl() {
//	        return IMAGE_LIST[RANDOM.nextInt(IMAGE_LIST.length)];
//	    }


	    public LiteratureViewImpl() {
	        this.layout.getContainerPanel().add(uiBinder.createAndBindUi(this));
	    }

	    @Override
	    public void setCourses(List<Course> literatureCourses) {
	    	LiteratureListPanel.clear();
	        for (Course literatureCourse : literatureCourses) {
	        	FlowPanel card = new FlowPanel();
	        	card.addStyleName("literatureCourseCard");



	        	Image img = new Image(literatureCourse.getImageUrl());
	        	img.addStyleName("literatureCourseImg");

	            card.add(img);

	            
	            		
	            		
	            Label title = new Label(literatureCourse.getTitle());
	            title.addStyleName("literatureCourseTitle");
	            card.add(title);

	            Label price = new Label(literatureCourse.getPrice()+" VND");
	            price.addStyleName("literatureCoursePrice");
	            card.add(price);
	            
	            


	            LiteratureListPanel.add(card);
	        }
	    }
}
