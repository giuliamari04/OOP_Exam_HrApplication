package service.factory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;

import model.HiringTask;
import model.task.TechnicalTest;
import model.task.InterviewTest;
import model.task.LogicTest;
import model.task.ScreeningCV;

public class GsonFactory {

    public static Gson createGson() {
        // Deserializer custom per HiringTask
        JsonDeserializer<HiringTask> taskDeserializer = (json, typeOfT, context) -> {
            String taskType = json.getAsJsonObject().get("type").getAsString();
            switch (taskType) {
                case "SCREENING":
                    return context.deserialize(json, ScreeningCV.class);
                case "TECHNICAL_TEST":
                    return context.deserialize(json, TechnicalTest.class);
                case "INTERVIEW":
                    return context.deserialize(json, InterviewTest.class);
                case "PRACTICAL_TEST":
                    return context.deserialize(json, LogicTest.class);
                default:
                    return null;
            }
        };

        // Costruisce Gson con il deserializer registrato
        return new GsonBuilder()
                .registerTypeAdapter(HiringTask.class, taskDeserializer)
                .setPrettyPrinting()
                .create();
    }
}
