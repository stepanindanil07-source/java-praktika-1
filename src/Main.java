import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // №1
        Book book1 = new Book("Отрочество", "Л.Н.Толстой",200);
        Book book2 = new Book("Капитанская дочь", "А.С.Пушкин",250);

        System.out.println(book1.getTitle() + " " + book1.getAuthor() + " " + book1.getCount());
        System.out.println(book2.getTitle() + " " + book2.getAuthor() + " " + book2.getCount());
        System.out.println("""
                Пример: %s
                вувыв: %s
                увыв: %d
                """.formatted(book1.getTitle(), book1.getAuthor(), book1.getCount()));


        // №2
        Random rand = new Random();

        int[] array = new int[10];
        int mx = -99999999;

        for(int i =0; i<10; i++){
            array[i] = rand.nextInt(100);
            if(mx<array[i]){
                mx = array[i];
            }
        }

        System.out.println(Arrays.toString(array));
        System.out.println(mx);


        // №3
        List<String> names = List.of("Петр",
                "Василий",
                "Александр");

        try {
            FileWriter fileWriter = new FileWriter("List.txt");
            for (String name : names) {
                fileWriter.write(name);
                fileWriter.write("\n");
                fileWriter.flush();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }
    }
}