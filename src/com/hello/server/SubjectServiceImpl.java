package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.SubjectService;
import com.hello.shared.model.Subject;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class SubjectServiceImpl extends RemoteServiceServlet implements SubjectService {
    @Override
    public List<Subject> getAllSubjects() {
        List<Subject> subjects = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Subject");
            for (Document doc : collection.find()) {
                int id = doc.getInteger("MaMH", 0); 
                String name = doc.getString("MH"); 
                String token = doc.getString("token");
                subjects.add(new Subject(id, name,token));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return subjects;
    }
    
}