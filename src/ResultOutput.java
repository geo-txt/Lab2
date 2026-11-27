import java.util.List;

public class ResultOutput {

    public void printResults(List<ResultSearching> results) {
        for (int i = 0; i < results.size(); i++) {
            ResultSearching currentResult = results.get(i);
            System.out.println((i + 1) + ". " + currentResult.getTitle());
        }
    }
}