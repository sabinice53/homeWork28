package src.task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        print("\n--- Исходный список ---");
        Printer.print(cats);

        cats.sort((c1, c2) -> Cat.compareByBreed(c1, c2));
        print("\n--- Cписок по породе кота ---");
        Printer.print(cats);

        cats.sort((c1, c2) -> Cat.compareByNameThenAge(c1, c2));
        print("\n--- Cписок по имени и возрасту ---");
        Printer.print(cats);

        Cat.Color colorToRemove = Cat.Color.SILVER;
        cats.removeIf(cat -> cat.hasColor(colorToRemove));
        print("\n--- Удалены из списка все коты серебристого цвета ---");
        Printer.print(cats);

        cats.removeIf(cat -> cat.isNameLengthFive());
        print("\n--- Удалены из списка все коты, длина имени которого равна 5 ---");
        Printer.print(cats);
    }

    public static void print (String str) {
        System.out.println(str);
    }
}