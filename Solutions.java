import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solutions {
  public List<Integer> findTheComplement(int target, List<Integer> list) {
    Map<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < list.size(); i++) {
      int currentValue = list.get(i); 
      int complement = target - currentValue;
      if(map.containsKey(complement)) {
        return Arrays.asList(map.get(complement), i);
      }
      map.put(list.get(i), i);
    }
    return Collections.emptyList();
  }


  public static void main(String[] args) {
    List<Integer> numbers = Arrays.asList(2, 7, 11, 15);
    int target = 9; // The goal sum
    Solutions solution = new Solutions();
    List<Integer> complements = solution.findTheComplement(target, numbers);
    System.out.println("The complements for target " + target + " are at index: " + complements);
    for (int index : complements) {
      System.out.println("complements are at index " + index + ": " + numbers.get(index));
    }
  }
}