package diet;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {

	private String name;
    private Food food;
    private Map<String, Integer> recipePortions = new TreeMap<>();
    private Set<String> productss = new TreeSet<>();

	public Menu(String name, Food food) {
        this.name = name;
        this.food = food;
    }


	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
    public Menu addRecipe(String recipe, double quantity) {
		if (recipePortions.containsKey(recipe)) {
            recipePortions.put(recipe, (int) quantity); // overwrite
        } else {
            recipePortions.put(recipe, (int) quantity);
        }
        return this;
	}

	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
		productss.add(product);
        return this;
	}

	@Override
	public String getName() {
		return name;
	}

	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		double totalCalories = 0.0;
        for (Map.Entry<String, Integer> e : recipePortions.entrySet()) {
            Recipe recipe = (Recipe) food.getRecipe(e.getKey());
            if (recipe != null) {
                double calPer100g = recipe.getCalories();
                totalCalories += calPer100g * e.getValue() / 100.0;
            }
        }
        for (String productName : productss) {
            NutritionalElement product = food.getProduct(productName);
            if (product != null) {
                totalCalories += product.getCalories();
            }
        }
        return totalCalories;

	}

	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		double total = 0;
        for (var e : recipePortions.entrySet()) {
            Recipe r = (Recipe) food.getRecipe(e.getKey());
            if (r != null) total += r.getProteins() * e.getValue() / 100.0;
        }
        for (String p : productss) {
            NutritionalElement prod = food.getProduct(p);
            if (prod != null) total += prod.getProteins();
        }
        return total;
	}

	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		double total = 0;
        for (var e : recipePortions.entrySet()) {
            Recipe r = (Recipe) food.getRecipe(e.getKey());
            if (r != null) total += r.getCarbs() * e.getValue() / 100.0;
        }
        for (String p : productss) {
            NutritionalElement prod = food.getProduct(p);
            if (prod != null) total += prod.getCarbs();
        }
        return total;
	}

	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		double total = 0;
        for (var e : recipePortions.entrySet()) {
            Recipe r = (Recipe) food.getRecipe(e.getKey());
            if (r != null) total += r.getFat() * e.getValue() / 100.0;
        }
        for (String p : productss) {
            NutritionalElement prod = food.getProduct(p);
            if (prod != null) total += prod.getFat();
        }
        return total;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}

	@Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + ":\n");
        for (var e : recipePortions.entrySet()) {
            sb.append("\t" + e.getKey() + "->" + e.getValue() + "\n");
        }
        for (String p : productss) {
            sb.append("\t" + p + "\n");
        }
        return sb.toString().trim();
    }
}

