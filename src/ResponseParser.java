import java.util.Arrays;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

public class ResponseParser {
    private Gson gson = new Gson();

    public List<ResultSearching> parse(String json) throws ResponseFormatException {
        if (json == null || json.isBlank()) {
            throw new ResponseFormatException("Ответ сервера пустой");
        }

        try {
            JsonObject root = JsonParser.parseString(json).getAsJsonObject();

            if (!root.has("query") || !root.get("query").isJsonObject()) {
                throw new ResponseFormatException("ответ сервера не содержит результатов поиска (нет раздела query)");
            }
            JsonObject query = root.getAsJsonObject("query");

            if (!query.has("search") || !query.get("search").isJsonArray()) {
                throw new ResponseFormatException("ответ сервера не содержит результатов поиска (нет раздела search)");
            }
            JsonArray array = query.getAsJsonArray("search");

            ResultSearching[] results = gson.fromJson(array, ResultSearching[].class);
            return Arrays.asList(results);
        } catch (JsonParseException | IllegalStateException e) {
            System.out.println("Не удалось разобрать ответ сервера.");
            return List.of();
        }
    }
}
