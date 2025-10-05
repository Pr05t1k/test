import java.util.Scanner;

//можно реализовать через бесконечный цикл и клир консоли, лень
class Calculator {

    public static void main(String[] args) {
        double result = 0;
        boolean fatalError = false;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первое число: ");
        double operand1 = scanner.nextDouble();

        System.out.println("Введите операцию: +(сочитание), -(вычитание), *(умножение), /(деление):  ");
        char operation = scanner.next().charAt(0); // получаем первый символ операции

        System.out.println("Введите второе число: ");
        double operand2 = scanner.nextDouble();

        switch (operation) {
            case '+':
                result = operand1 + operand2;
                break;
            case '-':
                result = operand1 - operand2;
                break;
            case '*':
                result = operand1 * operand2;
                break;
            case '/':
                if (operand2 == 0) {
                    System.out.println("Деление на 0? Невозможно! Сейчас схлопнется вселеная!");
                    fatalError = true;
                } else {
                    result = operand1 / operand2;
                }
                break;
            default:
                System.out.println("Ошибочка: Таких операций не существует в данном калькуляторе!");
                fatalError = true;
        }
        if (!fatalError) {
            System.out.println("Результат: " + operand1 + " " + operation + " " + operand2 + " = " + result);
        }
        scanner.close();
    }

}
