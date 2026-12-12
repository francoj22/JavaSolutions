import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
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

  public List<Integer> filterEvenNumbers(List<Integer> list) {
    return list.stream().filter(n -> n % 2 == 0).toList();
  }

  public List<String> filterStringsContaining(List<String> list, String substring) {
    return list.stream().filter(s -> s.contains(substring)).toList();
  }

  public Map<Character, Integer> countingRepeatebleCharacter(String str) {
    Map<Character, Integer> charCount = new LinkedHashMap<>();

    str.chars().mapToObj(c -> (char) c)
      .filter(c -> Character.isLetter(c))
      .forEach(c -> { 
        charCount.put(c, charCount.getOrDefault(c, 0) + 1); 
      }); 

    return charCount;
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

    List<Integer> evenNumbers = solution.filterEvenNumbers(numbers);
    System.out.println("Even numbers: " + evenNumbers);
    
    List<String> strings = Arrays.asList("apple", "banana", "apricot");
    String substring = "ap";
    List<String> filteredStrings = solution.filterStringsContaining(strings, substring);
    System.out.println("Strings containing '" + substring + "': " + filteredStrings);

    String testString = "hello world";
    Map<Character, Integer> charCount = solution.countingRepeatebleCharacter(testString);
    System.out.println("Character count for '" + testString + "': " + charCount);
  }
}