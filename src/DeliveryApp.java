import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackedParcels = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    trackParcels();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Отследить посылку");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже
    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Какую посылку хотите отправить?");
        System.out.println("1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся.");
        int type = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите описание.");
        String description = scanner.nextLine();
        System.out.println("Введите вес.");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите адрес доставки.");
        String deliveryAddress = scanner.nextLine();
        System.out.println("Какое сегодня число?");
        int sendDay = Integer.parseInt(scanner.nextLine());
        if (type == 1) {
            StandardParcel parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(parcel);
        } else if (type == 2) {
            FragileParcel parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(parcel);
            trackedParcels.add(parcel);
        } else if (type == 3) {
            System.out.println("Сколько дней может хранится посылка?");
            int timeToLive = Integer.parseInt(scanner.nextLine());
            PerishableParcel parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            allParcels.add(parcel);
        } else {
            System.out.println("Такого типа не существует.");
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int result = 0;
        for (Parcel parcel : allParcels) {
            result += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок " + result);
    }

    private static void trackParcels() {
        for (Trackable parcel : trackedParcels) {
            String newLocation = getUpdatedLocationForParcel(parcel);
            parcel.reportStatus(newLocation);
        }
    }

    private static String getUpdatedLocationForParcel(Trackable parcel) {
        if (parcel instanceof Parcel) {
            Parcel currentParcel = (Parcel) parcel;
            System.out.println("Укажите текущее местоположение посылки " + currentParcel.description + ".");
        }
        return scanner.nextLine();
    }
}
