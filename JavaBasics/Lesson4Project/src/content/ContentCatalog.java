package content;

import java.util.Arrays;

public class ContentCatalog {

    private ContentItem[] catalog;

    public ContentCatalog(ContentItem[] catalog) {
        if(catalog == null || catalog.length == 0) {
            throw new IllegalArgumentException("Catalog is required.");
        }
        for(ContentItem item:catalog) {
            if(item == null) {
                throw new IllegalArgumentException("Each item of the catalog needs to be required.");
            }
        }
        this.catalog = Arrays.copyOf(catalog, catalog.length);
    }

    public int publishAll() {
        int publishedItems = 0;
        for(ContentItem item:this.catalog) {
            if(item.publish()) {
                publishedItems++;
            }
        }
        return publishedItems;
    }

    public long calculateTotalMinutes(){
        int totalMinutes = 0;
        for(ContentItem item:this.catalog) {
            totalMinutes += item.calculateEstimatedMinutes();
        }
        return totalMinutes;
    }

    public void printDownloads() {
        for(ContentItem item:this.catalog) {
            if(item instanceof Downloadable downloadable) {
                System.out.println(downloadable.getDownloadUrl());
            }
        }
    }

    public void printSummaries() {
        for (ContentItem item:catalog) {
            System.out.println(item.getContentType() + ": " + item.getTitle());
            System.out.println("Estimated minutes: " + item.calculateEstimatedMinutes());
            System.out.println("Published: " + item.isPublished());
            System.out.println();
        }
    }
}
