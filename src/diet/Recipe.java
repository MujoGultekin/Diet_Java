package diet;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.ToDoubleFunction;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {

	private String name;
    private Food food;  // to look up raw materials by name
    private Map<String, Integer> ingredients = new LinkedHashMap<>();
    private int totalGrams = 0;

	public Recipe(String name, Food food) {
        this.name = name;
        this.food = food;
    }
	
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	
	public Recipe addIngredient(String material, double quantity) {
		NutritionalElement rawMaterial = food.getRawMaterial(material);
        if (rawMaterial == null) {
            throw new IllegalArgumentException("Raw material '" + material + "' not found");
        }
        ingredients.put(material, (int) (ingredients.getOrDefault(material, 0) + quantity));
        totalGrams += quantity;
        return this;
    }

	@Override
	public String getName() {
		return name;
	}

	private double computeNutrient(ToDoubleFunction<NutritionalElement> getter) {
        if (totalGrams == 0) return 0.0;
        double total = 0.0;
        for (Map.Entry<String, Integer> e : ingredients.entrySet()) {
            NutritionalElement rawMaterial = food.getRawMaterial(e.getKey());
            int grams = e.getValue();
            // Since raw materials are per 100g:
            double nutrientPer100g = getter.applyAsDouble(rawMaterial);
            total += nutrientPer100g * grams / 100.0;
        }
        // scale to per 100g of recipe
        return total * 100.0 / totalGrams;
    }

	
	@Override
	public double getCalories() {
		return computeNutrient(NutritionalElement::getCalories);
	}
	

	@Override
	public double getProteins() {
		return computeNutrient(NutritionalElement::getProteins);
	}

	@Override
	public double getCarbs() {
		return computeNutrient(NutritionalElement::getCarbs);
	}

	@Override
	public double getFat() {
		return computeNutrient(NutritionalElement::getFat);
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (Map.Entry<String, Integer> ingredient : ingredients.entrySet()) {
			sb.append(ingredient.getKey()).append(" -> ").append(ingredient.getValue()).append("\n");
		}
		return sb.toString().trim(); // remove trailing newline
}

	
}


