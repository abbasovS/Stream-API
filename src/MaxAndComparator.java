import java.util.Comparator;
import java.util.List;

public class MaxAndComparator {
    public static Person getOldestPerson(List<Person> people) {
        Person oldestPerson = new Person(" ",0);
        for (Person p : people) {
            if (p.getAge() > oldestPerson.getAge()) {
                oldestPerson = p;

            }
        }
        return oldestPerson;
    }

    public static Person getOldestPersonWithStream(List<Person> people){
       return people.stream().
               max(Comparator.comparing(Person::getAge))
               .orElse(null);
    }
}
