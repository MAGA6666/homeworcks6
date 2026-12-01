public class Discount {

    public int finalPrice(int sum, int percent) {
        if (sum < 0) {
            throw new IllegalArgumentException("Сумма покупки не может быть отрицательной");
        }
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть от 0 до 100");
        }
        return sum - sum * percent / 100;
    }

    public String category(int sum) {
        if (sum < 0) {
            throw new IllegalArgumentException("Сумма покупок не может быть отрицательной");
        }
        if (sum < 1000) {
            return "обычный";
        }
        if (sum < 5000) {
            return "серебро";
        }
        return "золото";
    }

    public boolean freeDelivery(int sum) {
        if (sum < 0) {
            throw new IllegalArgumentException("Сумма покупки не может быть отрицательной");
        }
        return sum >= 2000;
    }
}