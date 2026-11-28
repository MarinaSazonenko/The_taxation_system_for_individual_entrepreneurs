package io.github.marinasazonenko;

import java.util.Scanner;

public class TaxationSystem {
    public static final double USN_INCOME = 0.06;
    public static final double USN_INCOME_MINUS_EXPENSES = 0.15;

    public static int tax6(int income) {
        double result = income * USN_INCOME;
        return (int) result;
    }

    public static int tax15(int income, int expenses) {
        double result = (income - expenses) * USN_INCOME_MINUS_EXPENSES;
        if (result >= 0) {
            return (int) result;
        } else {
            return 0;
        }
    }

    public static void operationSelection() {
        int income = 0;    //доход
        int expenses = 0;  //расходы


        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию и введите её номер:\n" +
                    "1. Добавить новый доход\n" +
                    "2. Добавить новый расход\n" +
                    "3. Выбрать систему налогообложения\n" +
                    "Для выхода напишите: end");
            String number = scanner.nextLine();
            if ("end".equals(number)) {
                break;
            }

            int numberOperation = Integer.parseInt(number);

            if (numberOperation == 1) {
                System.out.print("Введите сумму дохода: ");
                int income1 = scanner.nextInt();
                scanner.nextLine();
                income += income1;
            } else if (numberOperation == 2) {
                System.out.print("Введите сумму расхода: ");
                int expenses2 = scanner.nextInt();
                scanner.nextLine();
                expenses += expenses2;
            } else if (numberOperation == 3) {

                if (tax6(income) < tax15(income, expenses)) {
                    System.out.println("Мы советуем вам УСН доходы\n" +
                            "Ваш налог составит: " + tax6(income) + " рублей\n" +
                            "Налог на другой системе: " + tax15(income, expenses) + " рублей\n" +
                            "Экономия: " + (tax15(income, expenses) - tax6(income)) + " рублей\n");
                } else if (tax6(income) > tax15(income, expenses)) {
                    System.out.println("Мы советуем вам УСН доходы минус расходы\n" +
                            "Ваш налог составит: " + tax15(income, expenses) + " рублей\n" +
                            "Налог на другой системе: " + tax6(income) + " рублей\n" +
                            "Экономия: " + (tax6(income) - tax15(income, expenses)) + " рублей\n");
                } else {
                    System.out.println("Можете выбрать любую систему налогообложения\n");
                }
            } else {
                System.out.println("Такой операции нет\n");
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        operationSelection();
    }
}
