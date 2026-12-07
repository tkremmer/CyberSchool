    package src.Model;
    import com.google.gson.*;
    import java.nio.file.Files;
    import java.nio.file.Path;
    /**
     * CSModel
     */
    public class CSModel {
        public static  Course[] courses;
        public static Course loaded;
        public static Question loadedQuestion;
        public static int points;
        
        public static void loadByName(String name) {
            for (Course course : courses) {
                if (course.name.equals(name)) {
                    loaded =  course;
                    return;
                }
            }
            return ;
        }

        public static void loadCourses(String filename)  {
            try {
                Gson gson = new Gson();
                String data = Files.readString(Path.of(filename));
                courses  = gson.fromJson(data, Course[].class);
                return;
            } catch(Exception e) {
                return;
            }
        }
    }