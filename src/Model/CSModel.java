    package src.Model;
    import com.google.gson.*;
    import java.nio.file.Files;
    import java.nio.file.Path;
    /**
     * CSModel
     */
    public class CSModel {
        public static  Course[] courses;

        public static Course getByName(String name) {
            for (Course course : courses) {
                if (course.name.equals(name)) {
                    return course;
                }
            }
            return  null;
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