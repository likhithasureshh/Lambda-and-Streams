import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LearnStreams {
    public static void main(String[] args)
    {
        List<String> fruitsList = List.of("BANANA","POMO","MANGO","GRAPES","APPLE");
        Map<String,Integer> fruit = fruitsList.stream()
                        .sorted()
                                .collect(Collectors.toMap(
                                        fruits->fruits,
                                        fruits->fruits.length()
                                ));

        System.out.println(fruit);

    }
}
