package diet;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;



/**
 * Represents a takeaway restaurant chain.
 * It allows managing restaurants, customers, and orders.
 */
public class Takeaway {
	private Food food;
    private Map<String, Restaurant> restaurants;
	private Map<String, Customer> customerMap = new HashMap<>();
	private Set<Customer> customers = new TreeSet<>();

	/**
	 * Constructor
	 * @param food the reference {@link Food} object with materials and products info.
	 */
	public Takeaway(Food food){
		this.food = food;
        this.restaurants = new TreeMap<>();
	}

	/**
	 * Creates a new restaurant with a given name
	 *
	 * @param restaurantName name of the restaurant
	 * @return the new restaurant
	 */
	public Restaurant addRestaurant(String restaurantName) {
		Restaurant r = new Restaurant(restaurantName);
        restaurants.put(restaurantName, r);
        return r;
		
	}

	/**
	 * Retrieves the names of all restaurants
	 *
	 * @return collection of restaurant names
	 */
	public Collection<String> restaurants() {
		return restaurants.keySet();
	}

	public Restaurant getRestaurant(String name) {
        return restaurants.get(name);
    }

	/**
	 * Creates a new customer for the takeaway
	 * @param firstName first name of the customer
	 * @param lastName	last name of the customer
	 * @param email		email of the customer
	 * @param phoneNumber mobile phone number
	 *
	 * @return the object representing the newly created customer
	 */
	public Customer registerCustomer(String firstName, String lastName, String email, String phoneNumber) {
		Customer c = new Customer(firstName, lastName, email, phoneNumber);
		customers.add(c);
		return c;
	}

	/**
	 * Retrieves all registered customers
	 *
	 * @return sorted collection of customers
	 */
	public Set<Customer> customers(){
		return new TreeSet<>(customers);
    }
	


	/**
	 * Creates a new order for the chain.
	 *
	 * @param customer		 customer issuing the order
	 * @param restaurantName name of the restaurant that will take the order
	 * @param time	time of desired delivery
	 * @return order object
	 */
	public Order createOrder(Customer customer, String restaurantName, String time) {
		Restaurant restaurant = restaurants.get(restaurantName);
		if (restaurant == null){
			return null;
		}
		LocalTime deliveryTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("H:mm"));
        if (!restaurant.isOpenAt(time)) {
            deliveryTime = restaurant.nextOpenAfter(deliveryTime);
        }

		Order order = new Order(customer, restaurant, time);
		restaurant.addOrder(order);
		return order;
	}

	/**
	 * Find all restaurants that are open at a given time.
	 *
	 * @param time the time with format {@code "HH:MM"}
	 * @return the sorted collection of restaurants
	 */
	public Collection<Restaurant> openRestaurants(String time){
		return restaurants.values().stream()
				.filter(r -> r.isOpenAt(time))
                .sorted(Comparator.comparing(Restaurant::getName))
                .collect(Collectors.toList());
	}
}




