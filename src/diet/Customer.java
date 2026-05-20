package diet;
import java.lang.Comparable;
import java.util.Objects;

public class Customer implements Comparable<Customer> {
	private String firstName;
    private String lastName;
    private String email;
    private String phone;

	public Customer(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

	
	public String getLastName() {
		return lastName;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void SetEmail(String email) {
		this.email = email;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return firstName.equals(c.firstName) && lastName.equals(c.lastName)
               && email.equals(c.email) && phone.equals(c.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, email, phone);
    }

    @Override
    public int compareTo(Customer c) {
        int lastCmp = lastName.compareTo(c.lastName);
        if (lastCmp != 0) return lastCmp;
        return firstName.compareTo(c.firstName);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }


}

