import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Person> people = new ArrayList<>();

        System.out.print("How many people do you want to enter? ");
        int number = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < number; i++) {
            System.out.println("\nEnter details for person " + (i + 1));

            System.out.print("Name: ");
            String name = scanner.nextLine();

            int age;

            while (true) {
                try {
                    System.out.print("Age: ");
                    age = scanner.nextInt();
                    scanner.nextLine();

                    Person p = new Person(name, age, "");
                    people.add(p);

                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.nextLine();

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            System.out.print("City: ");
            String city = scanner.nextLine();

            people.get(i).setCity(city);
        }

        if (people.size() >= 2) {
            System.out.print("\nEnter new name for second person: ");
            String newName = scanner.nextLine();
            people.get(1).setName(newName);
        }

        Map<Integer, List<String>> groupByAge =
                people.stream()
                        .collect(Collectors.groupingBy(
                                Person::getAge,
                                Collectors.mapping(Person::getName, Collectors.toList())
                        ));

        System.out.println("\n--- Grouped by Age ---");
        groupByAge.forEach((ageKey, names) ->
                System.out.println("Age " + ageKey + ": " + names)
        );

        Map<String, Long> groupByCity =
                people.stream()
                        .collect(Collectors.groupingBy(
                                Person::getCity,
                                Collectors.counting()
                        ));

        System.out.println("\n--- Grouped by City ---");
        groupByCity.forEach((cityKey, count) ->
                System.out.println(cityKey + ": " + count + " people")
        );

        scanner.close();
    }
}