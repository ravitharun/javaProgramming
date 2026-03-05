public class car {

    String brand;

    int price;

    car(String Brand, int Price) {
        this.brand = Brand;
        this.price = Price;
    }

    void showCarDetails() {
        System.out.println(this.brand +" "+ this.price);

    }

    public static void main(String[] args) {
        car car1 = new car("BMW", 10000000);
        car car2 = new car("Audi", 10000000);
        car car3 = new car("RangeRover", 10000000);
        car1.showCarDetails();
        car2.showCarDetails();
        car3.showCarDetails();
    }
}