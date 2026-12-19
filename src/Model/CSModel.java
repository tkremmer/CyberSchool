    package src.Model;
    import com.google.gson.*;
    import java.nio.file.Files;
    import java.nio.file.Path;
    import java.util.Random;

    /**
     * CSModel
     */
    public class CSModel {
        public static  Course[] courses;
        public static  Game[] games;
        public static Course loaded;
        public static int loadedGame;
        public static Question loadedQuestion;
        public static int points;
        
        public static void loadByName(String name) {
            for (Course course : courses) {
                if (course.name.equals(name)) {
                    loaded =  course;
                    return;
                }
            }
        }

        public static void loadCourses(String filename)  {
            try {
                Gson gson = new Gson();
                String data = Files.readString(Path.of(filename));
                courses  = gson.fromJson(data, Course[].class);
            } catch(Exception e) {
            }
        }
         public static void loadGames(String filename)  {
            try {
                Gson gson = new Gson();
                String data = Files.readString(Path.of(filename));
                games  = gson.fromJson(data, Game[].class);
            } catch(Exception e) {
            }
        }
    }