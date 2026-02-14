import parceltype.*;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableParcels = new ArrayList<>();

    private static final ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(50);
    private static final ParcelBox<FragileParcel> fragileParcelParcelBox = new ParcelBox<>(30);
    private static final ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(40);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addParsel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    checkExpiryDates();
                    break;
                case 5:
                    updateTrackableLocations();
                    break;
                case 6:
                    showBoxContent();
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
        System.out.println("1 - Добавить посылку");
        System.out.println("2 - Отправить все посылки");
        System.out.println("3 - Посчитать стоимость доставки");
        System.out.println("4 - Проверить сроки годности посылок");
        System.out.println("5 - Изменить местоположение трекинговой посылки");
        System.out.println("6 - Посмотреть содержимое в коробке");
        System.out.println("0 - Завершить");
    }

    private static void addParsel() {
        System.out.println("Тип посылки (S/F/P): ");
        char type = scanner.next().charAt(0);
        System.out.println("Описание посылки: ");
        String description = scanner.next();
        System.out.println("Вес посылки (кг): ");
        int weight = scanner.nextInt();
        System.out.println("Адрес доставки: ");
        String deliveryAddress = scanner.next();
        System.out.println("День отправки (номер дня месяца): ");
        int sendDay = scanner.nextInt();

        switch (type) {
            case 'S':
                StandardParcel sp = new StandardParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(sp);
                standardParcelBox.addParcel(sp);
                break;
            case 'F':
                FragileParcel fp = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fp);
                fragileParcelParcelBox.addParcel(fp);
                trackableParcels.add(fp);
                break;
            case 'P':
                System.out.println("Срок годности: ");
                int timeToLive = scanner.nextInt();
                PerishableParcel pp = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                allParcels.add(pp);
                perishableParcelBox.addParcel(pp);
                break;
            default:
                System.out.println("Недопустимый тип посылки.");
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        double totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки всех посылок: " + totalCost + " рублей.");
    }

    private static void checkExpiryDates() {
        System.out.println("Введите текущий день месяца: ");
        int currentDay = scanner.nextInt();
        for (Parcel parcel : allParcels) {
            if (parcel instanceof PerishableParcel perishableParcel) {
                if (perishableParcel.isExpired(currentDay)) {
                    System.out.println("Посылка " + perishableParcel.getDescription() + " испортилась.");
                }
            }
        }
    }

    private static void updateTrackableLocations() {
        System.out.println("Введите новое место положение: ");
        String newLocation = scanner.next();
        for (Trackable trackableParcel : trackableParcels) {
            trackableParcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContent() {
        System.out.println("Выберите тип коробки для просмотра (S/F/P): ");
        char boxType = scanner.next().charAt(0);
        switch (boxType) {
            case 'S':
                displayBoxContents(standardParcelBox);
                break;
            case 'F':
                displayBoxContents(fragileParcelParcelBox);
                break;
            case 'P':
                displayBoxContents(perishableParcelBox);
                break;
            default:
                System.out.println("Неподходящий тип коробки.");
        }
    }

    private static <T extends Parcel> void displayBoxContents(ParcelBox<T> box) {
        List<T> contents = box.getAllParcels();
        if (contents.isEmpty()) {
            System.out.println("Коробка пуста.");
        } else {
            System.out.println("Содержание коробки: ");
            for (T parcel : contents) {
                System.out.println("- " + parcel.getDescription() + " , вес: " + parcel.getWeight() + " кг.");
            }
        }
    }
}
