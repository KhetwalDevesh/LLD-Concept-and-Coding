package MultithreadingInJava.Semaphores.MultithreadedWebCrawler;

import java.util.List;

public class Main {
    public static void main(String[] args){
        // Initialize the web crawler and MockHtmlParser
        WebCrawler crawler = new WebCrawler();
        HtmlParser htmlParser = new MockHtmlParser();

        // Start crawling from the given URL
        List<String>result = crawler.crawl("http://news.yahoo.com/news/topics/", htmlParser);

        // Print the discovered URLs
        System.out.println("\nDiscovered URLs:");
        for(String url: result){
            System.out.println(url);
        }
    }
}
