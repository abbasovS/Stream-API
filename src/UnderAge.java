import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class UnderAge {
    public static void main(String[] args) {

    }
    public static Set<String> getKidNames(List<Person> people){
        Set<String> names = new HashSet<>();
        for(Person p : people){
            names.add(p.getName());

        }
        return names;
    }
    public static Set<String> getKidNamesWithStream(List<Person> people){
       return people.stream().
               filter(person->person.getAge() < 18)
               .map(Person::getName)
               .collect(Collectors.toSet());
    }

}
