import java.util.Arrays;
import java.util.Objects;

// Создаем конструктор для объектов order
public class Order {
    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = Arrays.copyOf(basket, basket.length);
    }

    // Определяем свойства объекта order
    String customer;
    Product[] basket;

    // Переопределяем метод toString для вывода в консоль
    @Override
    public String toString() {
        return "customer - " + customer + ", basket - " + Arrays.toString(basket);
    }

    // Реализуем метод equals для сравнения объектов order
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        return customer == order.customer && Objects.equals(basket, order.basket);
    }

}

