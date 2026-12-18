import content.*;
import enrollment.EnrollmentNotifier;
import notification.SmsNotificationSender;
import payment.*;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArticleLesson article = new ArticleLesson(1, "article", "lorem", 21);
        QuizLesson quiz = new QuizLesson(2, "quiz", 8, 10);
        VideoLesson video = new VideoLesson(3, "video", "https://watch.it/now", 17);
        AudioLessons audio = new AudioLessons(4, "audio", "https://listen.now", 18);

//        publishAndPrint(article);
//        publishAndPrint(quiz);
//        publishAndPrint(video);
//        publishAndPrint(audio);

        ArrayList<ContentItem> lessons = new ArrayList<ContentItem>();
        lessons.add(article);
        lessons.add(quiz);
        lessons.add(video);
        lessons.add(audio);

//        lessonsOperations(lessons);

        CardPayment card = new CardPayment(15000, 4242);
        BankTransfer bank = new BankTransfer(250000, "REF -77");

//        printRefund(card);
//        printProcess(card);
//        printRefund(card);
//        card.refund();
//        printRefund(card);
//        printProcess(card);
//        printProcess(bank);

        GiftCard gift = new GiftCard(500000);
//        printRefund(gift);
//        gift.refund();
//        printRefund(gift);

        SmsNotificationSender smsSender = new SmsNotificationSender();
        EnrollmentNotifier enrollment = new EnrollmentNotifier(smsSender);

        enrollment.notifyEnrollment("+123456789", "Masha", "Java OOP");
    }

    static void publishAndPrint(ContentItem content) {
        content.publish();
        System.out.println("Content title: " + content.getTitle());
        System.out.println("Publication status: " + content.isPublished());
    }

    static void printProcess(Payment payment) {
        System.out.println(payment.process());
    }

    static void printRefund(Refundable refundable) {
        System.out.println("Refunded: " + refundable.refunded());
    }

    static void lessonsOperations(ArrayList<ContentItem> lessons) {
         /*
            1. Refactor:
            if (content instanceof VideoLesson video) {
                total += video.getDurationInMinutes();
            } else if (content instanceof ArticleLesson article) {
                total += article.calculateEstimatedMinutes();
            }
            2. do safe type check and print video url for VideoLesson
         */
        int totalDurationOfLessons = 0;
        for(ContentItem item:lessons) {
            totalDurationOfLessons += item.calculateEstimatedMinutes();
            if(item instanceof VideoLesson video) {
                System.out.println("Video detected, can be downloaded at: " + video.getVideoUrl());
            }
        }

        System.out.println("Total duration of lessons in minutes " + totalDurationOfLessons);
    }
}
