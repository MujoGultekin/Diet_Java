package diet;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant {
	private String name;
    private List<TimeInterval> hours;
    private Map<String, Menu> menus;
	private List<Order> orders;

	private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("H:mm");

	public Restaurant(String name) {
        this.name = name;
        this.hours = new ArrayList<>();
        this.menus = new HashMap<>();
		this.orders = new ArrayList<>();
    }
	
	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return name;
	}

	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	public void setHours(String ... hm) {
		if (hm.length % 2 != 0)
            throw new IllegalArgumentException("Hours must be in pairs");
        hours.clear();
        for (int i = 0; i < hm.length; i += 2) {
            LocalTime start = LocalTime.parse(hm[i], fmt);
            LocalTime end = LocalTime.parse(hm[i + 1], fmt);
            hours.add(new TimeInterval(start, end));
        }
	}

	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time){
		LocalTime t = LocalTime.parse(time, fmt);
        for (TimeInterval interval : hours) {
            if (interval.includes(t)){
				return true;
			}      
        }
        return false;
	}

	public LocalTime nextOpenAfter(LocalTime time) {
		LocalTime nextOpen = null;
        for (TimeInterval interval : hours) {
            if (interval.start.isAfter(time)) {
                if (nextOpen == null || interval.start.isBefore(nextOpen)){
					nextOpen = interval.start;
				}     
            }
        }
        // if none found after time, wrap around and return earliest opening time of next day
        if (nextOpen == null && !hours.isEmpty()) {
            nextOpen = hours.get(0).start;
        }
        return nextOpen;
    }

	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu	the menu
	 */
	public void addMenu(Menu menu) {
		menus.put(menu.getName(), menu);
	}

	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name	name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		return menus.get(name);
	}

	/**
	 * Retrieve all order with a given status with all the relative details in text format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */

	 private static class TimeInterval {
        LocalTime start, end;

        TimeInterval(LocalTime s, LocalTime e) {
            this.start = s;
            this.end = e;
        }

        boolean includes(LocalTime t) {
			if (end.equals(LocalTime.MIDNIGHT)) {
                return !t.isBefore(start);
            }
            return !t.isBefore(start) && !t.isAfter(end);
        }
    }
	public String ordersWithStatus(OrderStatus status) {
		Comparator<Order> orderComparator = Comparator
                .comparing((Order o) -> o.getCustomer().getLastName())
                .thenComparing(o -> o.getCustomer().getFirstName())
                .thenComparing(Order::getDeliveryTime);

		StringBuilder sb = new StringBuilder();
        orders.stream()
                .filter(o -> o.getStatus() == status)
                .sorted(orderComparator)
                .forEach(o -> {
                    sb.append(o.toString()).append("\n");
                });

        return sb.toString().trim();
	}

	public List<LocalTime> getOpeningTimes() {
        List<LocalTime> openings = new ArrayList<>();
        for (TimeInterval interval : hours) {
            openings.add(interval.start);
        }
        Collections.sort(openings);
        return openings;
    }

	public void addOrder(Order order) {
        orders.add(order);
    }
}

