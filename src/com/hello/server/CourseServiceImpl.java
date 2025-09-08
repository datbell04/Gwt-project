package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.CourseService;
import com.hello.shared.model.Course;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class CourseServiceImpl extends RemoteServiceServlet implements CourseService {
    private static final long serialVersionUID = 1L;

    @Override
    public List<Course> getCoursesBySubjectId(int maMh) {
        List<Course> courses = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Courses");
            for (Document doc : collection.find(new Document("MaMH", maMh))) {
                int subjectId = doc.getInteger("MaMH", 0);
                String title = doc.getString("title");
                int price = doc.getInteger("price", 0);
                String imageUrl = doc.getString("imageUrl");
                String makh = doc.getString("MaKh");
                String courseToken = doc.getString("courseToken");
                String subjectToken = doc.getString("subjectToken");
                courses.add(new Course(subjectId, title, price, imageUrl, makh, courseToken, subjectToken));
            }
        } catch (Exception e) {
            e.printStackTrace(); 
        }
        return courses;
    }
    @Override
    public Course getCourseDetail(String courseToken) {
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Courses");
            Document doc = collection.find(new Document("courseToken", courseToken)).first();
            if (doc != null) {
                int maMh = doc.getInteger("MaMH", 0);
                String title = doc.getString("title");
                int price = doc.getInteger("price", 0);
                String imageUrl = doc.getString("imageUrl");
                String makh = doc.getString("MaKh");
                String courseTokenDb = doc.getString("courseToken");
                String subjectToken = doc.getString("subjectToken");
                return new Course(maMh, title, price, imageUrl, makh, courseTokenDb, subjectToken);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    @Override
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Courses");
            for (Document doc : collection.find()) {
                int maMh = doc.getInteger("MaMH", 0);
                String title = doc.getString("title");
                int price = doc.getInteger("price", 0);
                String imageUrl = doc.getString("imageUrl");
                String makh = doc.getString("MaKh");
                String courseToken = doc.getString("courseToken");
                String subjectToken = doc.getString("subjectToken");
                courses.add(new Course(maMh, title, price, imageUrl, makh, courseToken, subjectToken));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }
   
    @Override
    public List<Course> getCoursesBySubjectToken(String subjectToken) {
        List<Course> courses = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Courses");
            for (Document doc : collection.find(new Document("subjectToken", subjectToken))) {
                int maMh = doc.getInteger("MaMH", 0);
                String title = doc.getString("title");
                int price = doc.getInteger("price", 0);
                String imageUrl = doc.getString("imageUrl");
                String makh = doc.getString("MaKh");
                String courseToken = doc.getString("courseToken");
                String subjectTokenDb = doc.getString("subjectToken");
                courses.add(new Course(maMh, title, price, imageUrl, makh, courseToken, subjectTokenDb));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }
}