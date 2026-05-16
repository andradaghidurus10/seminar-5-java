import java.util.*;

class Student {
    String name;
    int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " - " + grade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return grade == other.grade && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
}

public class CollectionsExercises {
    public static void main(String[] args) {
        // 1. ArrayList<String> cu nume de studenti
        ArrayList<String> names = new ArrayList<>();
        names.add("Ana"); names.add("Maria"); names.add("Ion"); names.add("Elena"); names.add("Andrei");
        System.out.println(names);
        names.remove(2); // indexarea incepe de la 0, deci al treilea element are indexul 2
        System.out.println("After remove: " + names);

        // 2. Suma si media numerelor
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        int sum = 0;
        for (int n : numbers) sum += n;
        double avg = sum / (double) numbers.size();
        System.out.println("Sum=" + sum + ", average=" + avg);

        // 3. Reverse manual
        ArrayList<Integer> reversed = new ArrayList<>();
        for (int i = numbers.size() - 1; i >= 0; i--) {
            reversed.add(numbers.get(i));
        }
        System.out.println("Reversed=" + reversed);

        // 4. Unique words counter
        String sentence = "java is easy and java is useful";
        String[] words = sentence.split(" ");
        Set<String> unique = new HashSet<>();
        for (String word : words) unique.add(word);
        System.out.println("Unique words=" + unique);
        System.out.println("Unique count=" + unique.size());

        // 5. Word frequency counter
        String input = "apple banana apple orange banana apple";
        Map<String, Integer> freq = new HashMap<>();
        for (String word : input.split(" ")) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        System.out.println("Frequencies=" + freq);

        // 6. Phone book
        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Ana", "0711111111");
        phoneBook.put("Maria", "0722222222");
        phoneBook.put("Ion", "0733333333");
        System.out.println("Maria phone=" + phoneBook.get("Maria"));
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 7. Students management system
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ana", 9));
        students.add(new Student("Maria", 10));
        students.add(new Student("Ion", 7));
        students.add(new Student("Ana", 9)); // duplicat
        for (Student s : students) System.out.println(s);

        Student best = students.get(0);
        for (Student s : students) {
            if (s.grade > best.grade) best = s;
        }
        System.out.println("Best student=" + best);

        // 8. Sortare dupa nume si dupa nota descrescator
        students.sort(Comparator.comparing(s -> s.name));
        System.out.println("Sorted by name=" + students);
        students.sort((s1, s2) -> s2.grade - s1.grade);
        System.out.println("Sorted by grade desc=" + students);

        // 9. Remove duplicates from objects
        Set<Student> noDuplicates = new HashSet<>(students);
        System.out.println("Without duplicates=" + noDuplicates);

        // 10. Optional: LRU cache simplificat
        LinkedHashMap<Integer, String> cache = new LinkedHashMap<Integer, String>(3, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "A"); cache.put(2, "B"); cache.put(3, "C"); cache.get(1); cache.put(4, "D");
        System.out.println("LRU cache=" + cache);

        // 11. Merge two maps
        Map<String, Integer> m1 = new HashMap<>();
        m1.put("a", 1); m1.put("b", 2);
        Map<String, Integer> m2 = new HashMap<>();
        m2.put("b", 3); m2.put("c", 4);
        for (Map.Entry<String, Integer> e : m2.entrySet()) {
            m1.put(e.getKey(), m1.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        System.out.println("Merged map=" + m1);
    }
}
