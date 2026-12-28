public class FoodItem {

    private int foodId;
    private String foodName;
    private double price;

    // Getter and Setter for foodId
    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        if (foodId <= 0) {
            throw new IllegalArgumentException("Food ID must be greater than zero.");
        }
        this.foodId = foodId;
    }

    // Getter and Setter for foodName
    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        if (foodName == null
                || foodName.trim().isEmpty()
                || !foodName.matches("(?i)[a-z][a-z0-9 &.'-]*")) {
            throw new IllegalArgumentException("Food name must be a valid string.");
        }
        this.foodName = foodName;
    }

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Food price must be greater than zero.");
        }
        this.price = price;
    }
}
