import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StepTracker stepTracker = new StepTracker();
        printMenu();

        while (true){

            int userInput = scanner.nextInt();

            if (userInput == 1){

                System.out.println("Введите номер месяца за который нужно указать шаги");
                stepTracker.getListMonths();
                int userInputMonth = scanner.nextInt();
                System.out.println("Выберите день");
                stepTracker.GetDaysOfMonth();
                int userNumDay = scanner.nextInt();
                System.out.println("Введите количество шагов");
                int countStepsUser = scanner.nextInt();
                if (countStepsUser > 0){
                    stepTracker.saveCountStepsByDay(userInputMonth, userNumDay, countStepsUser);
                }
                else {
                    System.out.println("Количество пройденных шагов должно быть больше 0");
                }

            } else if (userInput == 2) {
                System.out.println("Выберете месяц по которому нужно смотреть статистику");
                stepTracker.getListMonths();
                int userInputMonth = scanner.nextInt();
                stepTracker.countStepByDayForMonth(userInputMonth);
                stepTracker.getAvgSumCountStepsMon(userInputMonth);
                stepTracker.getMaxStepsMon(userInputMonth);

            } else if (userInput == 3){
                System.out.println("Введите цель по шагам");
                int userTargetSteps = scanner.nextInt();
                if (userTargetSteps > 0){
                    stepTracker.changeTargetSteps(userTargetSteps);
                    System.out.println("Цель по шагам: " + userTargetSteps);
                }
                else{
                    System.out.println("Цель по шагам должна быть больше 0");
                }
            } else if(userInput == 0) {
                break;
            }
            else {
                System.out.println("Такой команды нет");
            }

            printMenu();

        }
        System.out.println("Программа завершена");
    }

    private static void printMenu(){

        System.out.println("1 - Ввести количество шагов за определенный день");
        System.out.println("2 - Напечатать статистику за определенный месяц");
        System.out.println("3 - Изменить цель по количетву шагов в день");
        System.out.println("0 - Выйти из приложения");

    }
}
