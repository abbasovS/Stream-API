import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupBy {
    public static void main(String[] args) {}


    public static Map<String, List<Person>> groupBy(List<Person> people){
        Map<String, List<Person>> groupedPeople = new HashMap<>();
        for(Person person : people){
            if(!groupedPeople.containsKey(person.getNationality())){
                groupedPeople.put(person.getNationality(),new ArrayList<>());
            }
            groupedPeople.get(person.getNationality()).add(person);
        }
        return groupedPeople;
    }



    public static Map<String, List<Person>> groupByWithStream(List<Person> people){
      return   people.stream().collect(Collectors.groupingBy(Person::getNationality));
    }
}
