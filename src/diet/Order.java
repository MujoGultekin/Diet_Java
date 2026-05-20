package diet;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Represents and order issued by an {@link Customer} for a {@link Restaurant}.
 *
 * When an order is printed to a string is should look like:
 * <pre>
 *  RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : DELIVERY(HH:MM):
 *  	MENU_NAME_1->MENU_QUANTITY_1
 *  	...
 *  	MENU_NAME_k->MENU_QUANTITY_k
 * </pre>
 */
public class Order {

	private Customer customer;
    private Restaurant restaurant;
    private LocalTime deliveryTime;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
    private Map<String, Integer> menus; // menuName -> quantity (sorted)

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("H:mm");

	/**
	 * Possible order statuses
	 */
	public enum OrderStatus {
		ORDERED, READY, DELIVERED
	}

	/**
	 * Accepted payment methods
	 */
	public enum PaymentMethod {
		PAID, CASH, CARD
	}

	public Order(Customer customer, Restaurant restaurant, String requestedTime) {
        this.customer = customer;
        this.restaurant = restaurant;
        this.menus = new TreeMap<>();
        this.status = OrderStatus.ORDERED;  // default
        this.paymentMethod = PaymentMethod.CASH; // default

        LocalTime requested = LocalTime.parse(requestedTime, fmt);

        // Adjust delivery time to the first successive opening hour if outside opening hours
        if (restaurant.isOpenAt(requestedTime)) {
            this.deliveryTime = requested;
        } else {
            // Find next opening time after requested
            this.deliveryTime = findNextOpeningTime(restaurant, requested);
        }
    }

	private LocalTime findNextOpeningTime(Restaurant restaurant, LocalTime requested) {
        
        LocalTime checkTime = requested.plusMinutes(1);
        for (int i = 0; i < 24 * 60; i++) {
            if (restaurant.isOpenAt(checkTime.format(fmt))) {
                return checkTime;
            }
            checkTime = checkTime.plusMinutes(1);
        }
        // fallback (should never happen): return requested
        return requested;
    }

	/**
	 * Set payment method
	 * @param pm the payment method
	 */
	public void setPaymentMethod(PaymentMethod pm) {
		if (pm != null){
			this.paymentMethod = pm;
		}     
	}

	/**
	 * Retrieves current payment method
	 * @return the current method
	 */
	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * Set the new status for the order
	 * @param os new status
	 */
	public void setStatus(OrderStatus os) {
		if (os != null){
			this.status = os;
		}
            
	}

	/**
	 * Retrieves the current status of the order
	 *
	 * @return current status
	 */
	public OrderStatus getStatus() {
		return status;
	}

	/**
	 * Add a new menu to the order with a given quantity
	 *
	 * @param menu	menu to be added
	 * @param quantity quantity
	 * @return the order itself (allows method chaining)
	 */
	public Order addMenus(String menu, int quantity) {
		if (quantity <= 0) {
            menus.remove(menu); // remove if quantity <= 0
        } else {
            menus.put(menu, quantity); // overwrite if exists
        }
        return this;
	}

	@Override
	public String toString() {
		String formattedTime = deliveryTime.format(DateTimeFormatter.ofPattern("HH:mm"));
		StringBuilder sb = new StringBuilder();
		sb.append(restaurant.getName())
          .append(", ")
          .append(customer.getFirstName())
          .append(" ")
          .append(customer.getLastName())
          .append(" : (")
          .append(formattedTime)
          .append("):\n");
		  menus.keySet().stream()
             .sorted()
             .forEach(menuName -> {
				sb.append("\t").append(menuName).append("->").append(menus.get(menuName)).append("\n");
			});
			if(sb.length() > 0) {
				sb.setLength(sb.length() - 1);
			}
			return sb.toString();
	}

    // Getters if needed
    public Customer getCustomer() {
        return customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public LocalTime getDeliveryTime() {
        return deliveryTime;
	}
}

