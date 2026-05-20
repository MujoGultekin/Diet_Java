package diet;
import java.util.*;

/**
 * Facade class for the diet management.
 * It allows defining and retrieving raw materials and products.
 *
 */
public class Food {
	private Map<String, RawMaterial> rawMaterials = new TreeMap<>();
	private Map<String, NutritionalElement> products = new TreeMap<>();
	private Map<String, Recipe> recipes = new HashMap<>();
	private Map<String, Menu> menus = new TreeMap<>();

    private Map<String, Recipe> recipess = new TreeMap<>();
    private Map<String, NutritionalElement> productss = new TreeMap<>();

	/**
	 * Define a new raw material.
	 * The nutritional values are specified for a conventional 100g quantity
	 * @param name unique name of the raw material
	 * @param calories calories per 100g
	 * @param proteins proteins per 100g
	 * @param carbs carbs per 100g
	 * @param fat fats per 100g
	 */
	public void defineRawMaterial(String name, double calories, double proteins, double carbs, double fat) {
		rawMaterials.put(name, new RawMaterial(name, calories, proteins, carbs, fat));
	}

	/**
	 * Retrieves the collection of all defined raw materials
	 * @return collection of raw materials though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> rawMaterials() {
		return new ArrayList<>(rawMaterials.values());
	}

	/**
	 * Retrieves a specific raw material, given its name
	 * @param name  name of the raw material
	 * @return  a raw material though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRawMaterial(String name) {
		return rawMaterials.get(name);
	}

	/**
	 * Define a new packaged product.
	 * The nutritional values are specified for a unit of the product
	 * @param name unique name of the product
	 * @param calories calories for a product unit
	 * @param proteins proteins for a product unit
	 * @param carbs carbs for a product unit
	 * @param fat fats for a product unit
	 */
	public void defineProduct(String name, double calories, double proteins, double carbs, double fat) {
		NutritionalElement product = new NutritionalElement() {
            public String getName() { return name; }
            public double getCalories() { return calories; }
            public double getProteins() { return proteins; }
            public double getCarbs() { return carbs; }
            public double getFat() { return fat; }
            public boolean per100g() { return false; }
        };
		products.put(name, product);
	}

	/**
	 * Retrieves the collection of all defined products
	 * @return collection of products though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> products() {
		return Collections.unmodifiableCollection(products.values());
	}

	/**
	 * Retrieves a specific product, given its name
	 * @param name  name of the product
	 * @return  a product though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getProduct(String name) {
		return products.get(name);
	}

	/**
	 * Creates a new recipe stored in this Food container.
	 *  
	 * @param name name of the recipe
	 * @return the newly created Recipe object
	 */
	public Recipe createRecipe(String name) {
		if (name == null || name.isEmpty())
        throw new IllegalArgumentException("Recipe name cannot be null or empty");
		if (recipes.containsKey(name)){
			return recipes.get(name); 
		}
		Recipe r = new Recipe(name, this);  
		recipes.put(name, r);
		return r;
	}
	
	/**
	 * Retrieves the collection of all defined recipes
	 * @return collection of recipes though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> recipes() {
		List<Recipe> list = new ArrayList<>(recipes.values());
		list.sort(Comparator.comparing(Recipe::getName)); 
		return new ArrayList<>(list);
	}

	/**
	 * Retrieves a specific recipe, given its name
	 * @param name  name of the recipe
	 * @return  a recipe though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRecipe(String name) {
		return recipes.get(name);
	}

	/**
	 * Creates a new menu
	 * 
	 * @param name name of the menu
	 * @return the newly created menu
	 */

	public Menu getMenu(String name) {
		return menus.get(name);
    }

	public Collection<Menu> menus() {
        return menus.values();
    }

	public Menu createMenu(String name) {
        Menu menu = new Menu(name, this);
        menus.put(name, menu);
        return menu;
	}
}