package src.Model;

import java.util.List;

/**
 * Course
 */
public class Course {
    public String name;
    public String desc;

    public List<Question> questions;
    
    public void addQuestion(Question q) {
        questions.add(q);
    }
    
    public Question getQuestion() {
        for (Question q : questions) {
            if (!q.answered) { 
                return q;
            }
        }
        return null;
    }
    
    public Course() {

    }
}