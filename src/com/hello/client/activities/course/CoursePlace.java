package com.hello.client.activities.course;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceTokenizer;

public class CoursePlace extends Place {
   private String subjectToken;
    private String courseToken;
//
//    public CoursePlace(String courseToken) {
////        this.subjectToken = subjectToken;
//        this.courseToken = courseToken;
//    }

    public CoursePlace(String subjectToken, String courseToken) {
        this.subjectToken = subjectToken;
        this.courseToken = courseToken;
    }
    public String getSubjectToken() {
        return subjectToken;
    }

    public String getCourseToken() {
        return courseToken;
    }

    public static class Tokenizer implements PlaceTokenizer<CoursePlace> {
        @Override
        public String getToken(CoursePlace place) {
            return place.getSubjectToken() + "/" + place.getCourseToken();
//            return place.getSubjectToken() + "/" + place.getCourseToken();
        }

        @Override
        public CoursePlace getPlace(String token) {
            String[] parts = token.split("/");
            if (parts.length == 2) {
                return new CoursePlace(parts[0], parts[1]);
            }
            return null;
        }
    }
}