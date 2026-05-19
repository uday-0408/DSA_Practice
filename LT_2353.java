class FoodRatings {

    private String[] foods;
    private String[] cuisines;
    private int[] ratings;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        this.foods = foods;
        this.cuisines = cuisines;
        this.ratings = ratings;
    }
    
    public void changeRating(String food, int newRating) {
        int index = -1;
        for (int i = 0; i < this.foods.length; i++) {
            if (this.foods[i].equals(food)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            this.ratings[index] = newRating;
        }
    }
    
    public String highestRated(String cuisine) {
        int maxRating = Integer.MIN_VALUE;
        String highestRatedFood = "";
        for (int i = 0; i < this.foods.length; i++) {
            if (this.cuisines[i].equals(cuisine) && this.ratings[i] > maxRating) {
                maxRating = this.ratings[i];
                highestRatedFood = this.foods[i];
            }else if (this.cuisines[i].equals(cuisine) && this.ratings[i] == maxRating) {
                highestRatedFood = this.foods[i].compareTo(highestRatedFood) < 0 ? this.foods[i] : highestRatedFood;
            }
        }
        return highestRatedFood;
    }
}

/**
 * Your FoodRatings object will be instantiated and called as such:
 * FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
 * obj.changeRating(food,newRating);
 * String param_2 = obj.highestRated(cuisine);
 */