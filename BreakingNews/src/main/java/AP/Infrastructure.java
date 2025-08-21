package AP;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Scanner;

import org.json.*;


public class Infrastructure {

    private final String URL;
    private final String APIKEY;
    private final String JSONRESULT;
    private ArrayList<News> newsList;


    public Infrastructure(String APIKEY) {
        this.APIKEY = APIKEY;
        this.URL = "https://newsapi.org/v2/everything?q=tesla&from=" + LocalDate.now().minusDays(1) + "&sortBy=publishedAt&apiKey=";
        this.JSONRESULT = getInformation();

        this.newsList = new ArrayList<>();
        parseInformation();
    }

    public ArrayList<News> getNewsList() {
        return newsList;
    }

    private String getInformation() {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL + APIKEY))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return response.body();
            } else {
                throw new IOException("HTTP error code: " + response.statusCode());
            }
        } catch (Exception e) {
            System.out.println("!!Exception : " + e.getMessage());
        }
        return null;
    }

    private void parseInformation() {
        JSONObject obj = new JSONObject(JSONRESULT);
        JSONArray articlesArray = obj.getJSONArray("articles");


        String title = "";
        String description = "";
        String sourceName = "";
        String author = "";
        String url = "";
        String publishedAt = "";

        for (int i = 0; i < 20 && i < articlesArray.length(); i++){
            JSONObject article = articlesArray.getJSONObject(i);

            title = article.optString("title", "Untitled");
            description = article.optString("description", "No description");
            sourceName = article.optJSONObject("source") != null
                    ? article.getJSONObject("source").optString("name", "Unknown source")
                    : "Unknown source";
            author = article.optString("author", "Unknown author");
            url = article.optString("url", " ");
            publishedAt = article.optString("publishedAt", " ");

            News news = new News(title, description, sourceName, author, url, publishedAt);
            newsList.add(news);
        }
        // TODO: Get the first 20 news from the articles array of the json result
        //  and parse the information of each on of them to be mapped to News class
        //  finally add them to newsList in this class to display them in the output
    }

    public void displayNewsList() {
        String chooseTitle = null;
        for (int i = 0; i < newsList.size(); i++) {
            News news = newsList.get(i);
            chooseTitle = String.valueOf(i+1) + ". " + news.getTitle();
            System.out.println(chooseTitle);
        }
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter a number: ");
        int number = scanner.nextInt();

        News news = newsList.get(number-1);

        System.out.println(news.getTitle());
        System.out.println("description : " + news.getDescription());
        System.out.println("sourceName : " + news.getSourceName());
        System.out.println("author : " + news.getAuthor());
        System.out.println("url : " + news.getUrl());
        System.out.println("publishedAt : " + news.getPublishedAt());
        //  to see the full information of the news
    }

}
