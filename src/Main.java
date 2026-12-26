public class Main {
    public static void main(String[] args) {

        //Создаем объекты класса Product
        Product product1 = new Product(173589, "Samsung Galaxy S6", 62_000, "Smartphones and Phones");
        Product product2 = new Product(258901, "Phone charger Type-s", 999, "Phone chargers");
        Product product3 = new Product(131556, "IPhone 17 Pro", 99_990, "Smartphones and Phones");
        Product product4 = new Product(233487, "IPhone 17 Pro", 99_990, "Smartphones and Phones");

        // Выводим в консоль объекты класса Product
        System.out.println(product1);
        System.out.println(product2);
        System.out.println(product3);
        System.out.println(product4);

        // Сравниваем объекты класса Product
        System.out.println(product1.equals(product2));
        System.out.println(product1.equals(product3));
        System.out.println(product1.equals(product4));
        System.out.println(product2.equals(product3));
        System.out.println(product2.equals(product4));
        System.out.println(product3.equals(product4));

        // Создаем объекты basket с массивами product
        Product[] basket1 = {product1, product2, product3};
        Product[] basket2 = {product1, product2, product3};
        Product[] basket3 = {product2, product3, product4};
        Product[] basket4 = {product3, product4, product1};

        // Создаем объекты класса Order
        Order order1 = new Order("ООО ДонЭнерго", basket1);
        Order order2 = new Order("ООО ДонЭнерго", basket2);
        Order order3 = new Order("ООО ДонЭнерго", basket3);
        Order order4 = new Order("ООО ДонЭнерго", basket4);

        //Выводим в консоль объекты класса Order
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);

        // Сравниваем объекты класса Order
        System.out.println(order1.equals(order2));
        System.out.println(order3.equals(order4));

    }
}