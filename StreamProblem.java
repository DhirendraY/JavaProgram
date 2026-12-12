import java.util.Arrays;
import java.util.List;

public class StreamProblem {
    public static void main(String[] args) {
        //Probelm 1: Given a list of String, filter out STring started with vowels a or A

        List<String> list = Arrays.asList("aman", "nayan", "komal", "orange", "zebra", "Ajay" );
        List<String> collect = list.stream().filter(x -> x.startsWith("a") || x.startsWith("A"))
                .toList();
        System.out.println("Filtered List is: "+collect);
    }
}
