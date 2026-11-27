import java.util.List;

void main() {
    QueryInput input = new QueryInput();
    QueryToAPI api = new QueryToAPI();
    ResponseParser parser = new ResponseParser();
    ResultOutput output = new ResultOutput();
    BrowserOpener open = new BrowserOpener();

    while (true) {
        String query = input.askQuery();
        String apiJson = api.search(query);
        if (apiJson == null) {
            continue;
        }

        List<ResultSearching> results;
        try {
            results = parser.parse(apiJson);
            if (results.isEmpty()) {
                System.out.println("Ничего не найдено");
                continue;
            }
        } catch (ResponseFormatException e) {
            System.out.println("Не удалось разобрать ответ сервера: " + e.getMessage());
            continue;
        }

        output.printResults(results);
        System.out.println("Выберите желаемую статью");
        int choice = input.readChoice(results.size());
        int selectedPageID = results.get(choice).getPageid();
        open.openByPageID(selectedPageID);
        break;
    }
}