public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("BMW");
        Car car2 = new Car("Opel");
        Car car3 = new Car("Ford");

        // Скидання посилань
        car1 = null;
        car2 = null;
        car3 = null;

        // Запуск збирача сміття
        System.gc();

        // Затримка, щоб finalize() встиг виконатись
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Програма завершена.");
    }
}
class Car {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Об'єкт Car з model = " + model + " знищується");
        super.finalize();
    }
}


