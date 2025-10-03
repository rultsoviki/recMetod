import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    //1.1
    static String[] split(String s) {  // разбиение по пробелу
        String a = s.replaceAll(" +", " ");
        String[] x = a.split(" ");
        return x;
    }

    //   Задача 1. «Нормализатор ФИО»
    static void name(String fio) {
        String trimm = fio.toLowerCase().trim();
        String[] fulName = split(trimm);
        for (int i = 0; i < fulName.length; i++) {
            fulName[i] = Character.toUpperCase(fulName[i].charAt(0)) + fulName[i].substring(1);
        }
        System.out.println(String.join(" ", fulName));
    }


    //2.1
    static String deliteChars(String value) { //Удалить все символы, кроме букв, цифр, пробелов, дефисов и подчёркиваний.
        return value.replaceAll("[^a-zA-Z0-9_ -]", "");
    }

    //2.2
    static String clearDef(String value) {
        String name = value;
        while (name.startsWith(" ") || name.startsWith("-") || name.startsWith("_")) {
            name = name.substring(1);
        }
        while (name.endsWith(" ") || name.endsWith("-") || name.endsWith("_")) {
            name = name.substring(0, name.length() - 1);
        }
        return name;
    }


    // начинается и не заканчивается пробелом/дефисом/подчёркиванием; если начинается/заканчивается — убрать эти символы.


    //Задача 2. «Санитар строки»
    Scanner scanner = new Scanner(System.in);
    String value = scanner.nextLine();

    static String fullWord(String value) {
        value = deliteChars(value);
        value = value.replaceAll(" +", ""); //убрали пробелы внутри
        value = clearDef(value);
        return value;
    }

    //Задача 3. «Парсер цены»
    //3.1
    static double pars(String x) { // убрали все символы кроме цифр точек запятой и пробела убрали пробелы с стонрон
        x = x.replaceAll("[^\\d,. ]", "").trim();
        int indZ = x.lastIndexOf(",");
        int indT = x.lastIndexOf('.');
        if (indZ != -1 && x.substring(indZ + 1).length() == 2) {
            x = x.substring(0, indZ) + "." + x.substring(indZ + 1);
        }
        x = x.substring(0, indZ).replaceAll("[ ,.]", "") + x.substring(indZ);
        double result = Double.parseDouble(x);
        return result;
    }
    //Ввел "Цена: 1.04 0,454,55 RUB"));  Выход 1040454.55

    //Рекурсия «Сумма цифр числа»
    static int sumDigits(int n) {
        if (n == 0) return n;
        return sumDigits(n / 10) + (n % 10);
    }


    // Рекурсия реверс слова
    static String revers(String name) {
        if (name.length() == 1) return name;

        return revers(name.substring(1)) + name.charAt(0);
    }

    //Оценка по шкале ECTS
    static String ectsGrade(int score) {
        if (score < 0 || score > 100) return "Invalid";

        int bucket = score / 10;
        String grade;
        switch (bucket) {
            case 10:
            case 9:
                grade = "A";
                break;
            case 8:
                grade = "B";
                break;
            case 7:
                grade = "C";
                break;
            case 6:
                grade = "D";
                break;
            case 5:
                grade = "E";
                break;
            case 4:
            case 3:
            case 2:
            case 1:
            case 0:
                grade = "F";
                break;
            default:
                grade = "Invalid";
        }
        return grade;
    }


    // «Switch-выражение»
    static int daysInMonth(int month, boolean leap) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> leap ? 29 : 28;
            default -> -1;
        };
    }

    // Задача 5. «Сжатие повторов (RLE light)
    static void findRepeats(String text) {
        Pattern pattern = Pattern.compile("(.)\\1+");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String found = matcher.group();  // найденная строка (например "аа")
            char symbol = found.charAt(0);   // первый символ (например 'а')
            int count = found.length();      // количество повторений (например 2)

            System.out.print("" + symbol + count);  // выводим "а2"
        }
    }

    //Задача 4. «Сигнатура метода»
//4.1
    static String[] nameSpl(String name) {
        return name.split(",");
    }

    static String buildSignature(String methodName, String[] nameSpl) {
        String[] copNameSpl = new String[nameSpl.length];
        int count = 0;
        for (var x : nameSpl) {
            String y = x.trim();
            String type = "";
            if (x != null) {
                if (x.startsWith("is")) {
                    type = "boolean";
                } else if (x.contains("age")) {
                    type = "int";
                } else {
                    type = "String";
                }
            }
            copNameSpl[count] = type + " " + y;
            count++;
        }

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < copNameSpl.length; i++) {
            stringBuilder.append(copNameSpl[i] + " ,");
        }
        return "public void " + methodName + "(" + stringBuilder.toString() + ")";
    }


    public static void main(String[] args) {

        //Задание 1
        name("               РыЛьЦоВ                              СеРгЕй                  ВлАдИмИрОвИч");
        //Задание 2
        System.out.println(deliteChars(fullWord(" --Hello__World-- ")));
        //Задача 3. «Парсер цены»
        System.out.println(pars("Цена: 1.04 0,454,55 RUB"));
        //Реверс слова через рекурсию
        System.out.println(revers("Привет"));
        //Рекусия сумма чисел
        System.out.println(sumDigits(12345));
        //Оценка по шкале ECTS
        System.out.println(ectsGrade(10));
        // «Switch-выражение»
        System.out.println(daysInMonth(2, true));
        //Задача 5. «Сжатие повторов (RLE light)
        findRepeats("aaaBBBddd");
        System.out.println();
        System.out.println(buildSignature("Мой метод", nameSpl(" name , age, isActive ")));
    }
}