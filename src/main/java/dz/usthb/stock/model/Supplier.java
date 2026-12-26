package dz.usthb.stock.model;

public class Supplier implements Identifiable {
    private final int id;
    private String name;
    private String phone;
    private String email;
    private String address;

    public Supplier(int id, String name, String phone, String email, String address) {
        this.id = Check.positive(id, "Supplier ID");
        update(name, phone, email, address);
    }

    /** Validates everything first, so a bad value changes nothing. */
    public void update(String name, String phone, String email, String address) {
        String n = Check.notBlank(name, "Supplier name");
        String p = Check.phone(phone);
        String e = Check.email(email);
        String a = Check.notBlank(address, "Address");
        this.name = n;
        this.phone = p;
        this.email = e;
        this.address = a;
    }

    @Override public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
}
