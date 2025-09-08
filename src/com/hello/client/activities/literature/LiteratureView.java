package com.hello.client.activities.literature;

import java.util.List;
import com.hello.shared.model.Course;
import com.hello.client.activities.basic.BasicView;

public interface LiteratureView extends BasicView{
	void setCourses(List<Course> literatureCoures);
}
