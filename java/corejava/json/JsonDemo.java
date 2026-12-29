package corejava.json;

import org.json.JSONArray;
import org.json.JSONObject;

public class JsonDemo{
    public static void main(String[] args) {
        JSONObject student=new JSONObject();
        student.put("id", 101);
        student.put("name", "Arjun");
        student.put("isActive", true);

        JSONArray skills = new JSONArray();
        skills.put("Java");
        skills.put("SQL");
        skills.put("Servlets");
        student.put("skills", skills);

        //to JSON String
        String jsonString = student.toString(2);
        System.out.println("Generated JSON:\n" + jsonString);

        //back to json
        JSONObject parsed = new JSONObject(jsonString);
        int id = parsed.getInt("id");
        String name = parsed.getString("name");
        JSONArray parsedSkills = parsed.getJSONArray("skills");

        System.out.println("\nParsed Values:");
        System.out.println("ID: " + id + " | Name: " + name);
        System.out.println("First Skill: " + parsedSkills.getString(0));
    }
}