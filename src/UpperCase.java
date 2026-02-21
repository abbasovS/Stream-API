import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

public class UpperCase {
    public static void main(String[] args) {
        System.out.println(toUpperCase("a", "b", "c"));
        System.out.println(toUpperCaseWithStream("a", "b", "c"));

    }

    public static Collection<String> toUpperCase(String... names) {
        Collection<String> upperCase = new ArrayList<String>();
        for (String string : names) {
            upperCase.add(string.toUpperCase());
        }
        return upperCase;
    }

    public static Collection<String> toUpperCaseWithStream(String... names) {
        return Arrays.stream(names).map(String::toUpperCase).collect(Collectors.toList());
    }
}
