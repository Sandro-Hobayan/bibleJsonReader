import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        // Read JSON file
        String data = new String(Files.readAllBytes(Paths.get("src/bible_versions/kjv.json")));

        // Parse as JSONObject first
        //pag ung json file na gagamitin mo ay nagsimula sa symbol na ganto {} JSONObject ang gagamitin, but pag nagsimula sa [] JSONArray ang gagamitin
        JSONObject jsonObject = new JSONObject(data);

        // Extract the verses array
        JSONArray jsonArray = jsonObject.getJSONArray("verses"); // Change "verses" to your actual key name

        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter book name: ");
        String targetBook = scanner.nextLine();

        System.out.print("Enter chapter: ");
        int targetChapter = scanner.nextInt();

        System.out.print("Enter verse: ");
        int targetVerse = scanner.nextInt();

        // Search for the specific verse
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject object = jsonArray.getJSONObject(i);
            String bookName = object.getString("book_name");
            int chapter = object.getInt("chapter");
            int verse = object.getInt("verse");

            if (bookName.equalsIgnoreCase(targetBook) && chapter == targetChapter && verse == targetVerse) {
                System.out.println(bookName + " " + chapter + ":" + verse + " - " + object.getString("text"));
                return; // Exit after finding the verse
            }
        }

        System.out.println("Verse not found!");
    }
}
