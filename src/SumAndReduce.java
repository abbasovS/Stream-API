import java.util.List;

public class SumAndReduce {
    public static void main(String[] args) {

    }


    public static int calculate(List<Integer> numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }


    public static int calculateWithStream(List<Integer> numbers){
       return numbers.stream().reduce(Integer::sum).orElse(0);
    }
}
