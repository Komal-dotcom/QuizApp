package Quizapp;

import org.json.*;
import java.nio.file.*;
import java.util.*;

public class QuestionLoader {
    public static List<Questions> load(String filePath) {
        List<Questions> questions = new ArrayList<>();
        try {
            String jsonData = Files.readString(Paths.get(filePath));
            JSONArray arr = new JSONArray(jsonData);

            for (int i = 0; i < arr.length(); i++) {
                JSONObject q = arr.getJSONObject(i);
                JSONArray opts = q.getJSONArray("options");
                List<String> options = new ArrayList<>();
                for (int j = 0; j < opts.length(); j++) options.add(opts.getString(j));

                questions.add(new Questions(q.getString("question"), options, q.getInt("correct")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }
}

