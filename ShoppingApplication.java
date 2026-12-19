import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/*
 * ShopZone - Java OOP Assessment (single file so it compiles with: javac ShoppingApplication.java)
 *
 * DESIGN JUSTIFICATION (Q40)
 * 1. abstract class Product      -> generic product can't be instantiated; one common reference type.
 * 2. abstract methods            -> runtime polymorphism: same call, product-specific rule (no if/else on type).
 * 3. private final productId     -> identity never changes; no setter. PLATFORM_NAME is static final.
 * 4. final methods               -> equals/hashCode/toString/getFinalPrice can't be replaced by subclasses.
 * 5. interfaces w/ default       -> Bluetooth, Expirable, SpecialShipping are shared only by classes that need
 *                                   them (unrelated categories, no duplication, no forced implementation).
 * 6. equals + hashCode on ID     -> logical identity for arrays, cart merge, HashSet.
 * 7. clone() (Cloneable)         -> independent copies; ElectronicProduct overrides it to deep-copy Manufacturer.
 * 8. snapshots = clone()         -> later changes never touch stored history.
 * 9. toString template method    -> Product prints common fields once, subclasses add extraDetails().
 * 10. Overloading                -> addProduct(p) / (p,qty) / (p,qty,coupon); search(...) with different params.
 * 11. Class<?> based category    -> new category only needs adding to CATEGORIES; service/cart untouched.
 */

// ===================== CAPABILITY INTERFACES =====================
interface Bluetooth {
    default void connectBluetooth() { System.out.println("Searching for nearby Bluetooth devices..."); }
    default void disconnectBluetooth() { System.out.println("Bluetooth disconnected."); }
}

interface Expirable {
    LocalDate getExpiryDate();

    default boolean checkExpiry() {
        System.out.println("Checking whether the product has expired...");
        return getExpiryDate().isBefore(LocalDate.now());
    }
}

interface SpecialShipping {
    default void prepareForShipping() { System.out.println("Preparing product for special transportation..."); }
}

// ===================== NESTED OBJECT =====================
class Manufacturer {
    private String name;
    private String country;

    Manufacturer(String name, String country) { this.name = name; this.country = country; }
    Manufacturer(Manufacturer m) { this(m.name, m.country); }          // copy constructor

    String getName() { return name; }
    void setName(String name) { this.name = name; }
    String getCountry() { return country; }
    void setCountry(String country) { this.country = country; }

    @Override public String toString() { return name + " (" + country + ")"; }
}

// ===================== BASE CLASS =====================
abstract class Product implements Cloneable {
    public static final String PLATFORM_NAME = "ShopZone";
    static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final String productId;             // never changes
    private String name;
    private String brand;
    private double price;
    private int quantity;

    protected Product(String productId, String name, String brand, double price, int quantity) {
        if (productId == null || productId.trim().isEmpty())
            throw new IllegalArgumentException("Product ID is required");
        this.productId = productId;
        this.name = name;
        this.brand = brand;
        setPrice(price);
        setQuantity(quantity);
    }

    // ---- getters / allowed setters (no setProductId) ----
    public final String getProductId() { return productId; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setName(String name) { this.name = name; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }
    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
    }
    public final void reduceStock(int q) { this.quantity -= q; }

    // ---- common operations: every concrete product provides its own behaviour ----
    public abstract double calculateDiscount();          // per unit, amount
    public abstract double calculateTax();               // per unit, amount
    public abstract double calculateDeliveryCharge();    // per line, amount
    public abstract int getReturnPeriod();               // days
    public abstract double applyFestivalOffer();         // per unit, amount
    public abstract String getDescription();
    public abstract String getPostPurchaseMessage();

    public void displayProductDetails() { System.out.println(this); }

    // ---- common, NOT replaceable behaviour ----
    protected final double taxable() { return price - calculateDiscount() - applyFestivalOffer(); }

    public final double getFinalPrice() {   // per unit (delivery included once)
        return price - calculateDiscount() - applyFestivalOffer() + calculateTax() + calculateDeliveryCharge();
    }

    public final void updateFrom(Product other) {   // everything except the ID
        this.name = other.name;
        this.brand = other.brand;
        this.price = other.price;
        this.quantity = other.quantity;
    }

    // ---- printing: common part once, subclasses append details ----
    protected String extraDetails() { return ""; }

    @Override
    public final String toString() {
        return getClass().getSimpleName() + " { productId='" + productId + "', name='" + name
                + "', brand='" + brand + "', price=" + price + ", quantity=" + quantity
                + extraDetails() + " }";
    }

    // ---- logical identity ----
    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;   // also handles null
        return productId.equals(((Product) o).productId);
    }

    @Override
    public final int hashCode() { return Objects.hash(productId); }

    // ---- copying ----
    @Override
    public Product clone() {
        try {
            return (Product) super.clone();          // shallow copy is enough for String/primitives/LocalDate
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}

// ===================== ELECTRONICS =====================
abstract class ElectronicProduct extends Product {
    private Manufacturer manufacturer;
    private String warranty;
    private double powerConsumption;

    protected ElectronicProduct(String id, String name, String brand, double price, int qty,
                                Manufacturer manufacturer, String warranty, double powerConsumption) {
        super(id, name, brand, price, qty);
        this.manufacturer = manufacturer;
        this.warranty = warranty;
        this.powerConsumption = powerConsumption;
    }

    public Manufacturer getManufacturer() { return manufacturer; }
    public String getWarranty() { return warranty; }
    public double getPowerConsumption() { return powerConsumption; }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("   Manufacturer: " + manufacturer + " | Warranty: " + warranty
                + " | Power: " + powerConsumption + "W");
    }

    @Override public String getDescription() { return getName() + " | " + getBrand() + " | " + warranty + " Warranty"; }

    @Override
    public ElectronicProduct clone() {               // DEEP copy of the nested mutable object
        ElectronicProduct c = (ElectronicProduct) super.clone();
        if (manufacturer != null) c.manufacturer = new Manufacturer(manufacturer);
        return c;
    }
}

class Laptop extends ElectronicProduct implements SpecialShipping {
    private String processor;
    private String ram;

    Laptop(String id, String name, String brand, double price, int qty, Manufacturer m,
           String warranty, double power, String processor, String ram) {
        super(id, name, brand, price, qty, m, warranty, power);
        this.processor = processor;
        this.ram = ram;
    }

    public double calculateDiscount() { return getPrice() * 0.10; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 500; }
    public int getReturnPeriod() { return 15; }
    public double applyFestivalOffer() { return getPrice() * 0.05; }
    @Override public String getDescription() { return getName() + " | " + processor + " | " + ram + " RAM | " + getWarranty() + " Warranty"; }
    public String getPostPurchaseMessage() { return "Please register your warranty within 30 days."; }
    @Override protected String extraDetails() { return ", processor='" + processor + "', ram='" + ram + "', warranty='" + getWarranty() + "'"; }
}

class Television extends ElectronicProduct implements SpecialShipping {
    private int screenInches;

    Television(String id, String name, String brand, double price, int qty, Manufacturer m,
               String warranty, double power, int screenInches) {
        super(id, name, brand, price, qty, m, warranty, power);
        this.screenInches = screenInches;
    }

    public double calculateDiscount() { return getPrice() * 0.08; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 800; }
    public int getReturnPeriod() { return 10; }
    public double applyFestivalOffer() { return getPrice() * 0.03; }
    @Override public String getDescription() { return getName() + " | " + screenInches + " inch | " + getWarranty() + " Warranty"; }
    public String getPostPurchaseMessage() { return "Book a free installation demo within 7 days."; }
    @Override protected String extraDetails() { return ", screen=" + screenInches + " inch, warranty='" + getWarranty() + "'"; }
}

class BluetoothSpeaker extends ElectronicProduct implements Bluetooth {
    BluetoothSpeaker(String id, String name, String brand, double price, int qty, Manufacturer m,
                     String warranty, double power) {
        super(id, name, brand, price, qty, m, warranty, power);
    }

    public double calculateDiscount() { return getPrice() * 0.12; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 150; }
    public int getReturnPeriod() { return 7; }
    public double applyFestivalOffer() { return getPrice() * 0.07; }
    public String getPostPurchaseMessage() { return "Charge the device completely before first use."; }

    @Override public void connectBluetooth() {          // specialised: reuses default + adds own step
        Bluetooth.super.connectBluetooth();
        System.out.println("Speaker paired in stereo mode.");
    }
}

class WirelessHeadphones extends ElectronicProduct implements Bluetooth {
    WirelessHeadphones(String id, String name, String brand, double price, int qty, Manufacturer m,
                       String warranty, double power) {
        super(id, name, brand, price, qty, m, warranty, power);
    }

    public double calculateDiscount() { return getPrice() * 0.10; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 100; }
    public int getReturnPeriod() { return 7; }
    public double applyFestivalOffer() { return getPrice() * 0.05; }
    public String getPostPurchaseMessage() { return "Clean the ear cushions regularly and charge fully first."; }
}

class SmartWatch extends ElectronicProduct implements Bluetooth {
    SmartWatch(String id, String name, String brand, double price, int qty, Manufacturer m,
               String warranty, double power) {
        super(id, name, brand, price, qty, m, warranty, power);
    }

    public double calculateDiscount() { return getPrice() * 0.10; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 100; }
    public int getReturnPeriod() { return 7; }
    public double applyFestivalOffer() { return getPrice() * 0.05; }
    public String getPostPurchaseMessage() { return "Pair the watch with your phone app to start tracking."; }
}

class Refrigerator extends ElectronicProduct implements SpecialShipping {
    Refrigerator(String id, String name, String brand, double price, int qty, Manufacturer m,
                 String warranty, double power) {
        super(id, name, brand, price, qty, m, warranty, power);
    }

    public double calculateDiscount() { return getPrice() * 0.12; }
    public double calculateTax() { return taxable() * 0.18; }
    public double calculateDeliveryCharge() { return 1000; }
    public int getReturnPeriod() { return 10; }
    public double applyFestivalOffer() { return getPrice() * 0.04; }
    public String getPostPurchaseMessage() { return "Let the refrigerator stand for 24 hours before switching on."; }
}

// ===================== GROCERY =====================
abstract class GroceryProduct extends Product {
    private LocalDate manufacturingDate;
    private LocalDate expiryDate;
    private String weight;

    protected GroceryProduct(String id, String name, String brand, double price, int qty,
                             LocalDate mfg, LocalDate exp, String weight) {
        super(id, name, brand, price, qty);
        this.manufacturingDate = mfg;
        this.expiryDate = exp;
        this.weight = weight;
    }

    public LocalDate getExpiryDate() { return expiryDate; }        // also satisfies Expirable
    public LocalDate getManufacturingDate() { return manufacturingDate; }
    public String getWeight() { return weight; }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("   Mfg: " + manufacturingDate.format(DATE_FMT) + " | Exp: " + expiryDate.format(DATE_FMT)
                + " | Weight: " + weight);
    }

    @Override public String getDescription() { return getName() + " | " + weight + " | Expires: " + expiryDate.format(DATE_FMT); }
    @Override protected String extraDetails() { return ", weight='" + weight + "', expiryDate='" + expiryDate.format(DATE_FMT) + "'"; }
}

class Milk extends GroceryProduct implements Expirable {
    Milk(String id, String name, String brand, double price, int qty, LocalDate mfg, LocalDate exp, String weight) {
        super(id, name, brand, price, qty, mfg, exp, weight);
    }
    public double calculateDiscount() { return getPrice() * 0.02; }
    public double calculateTax() { return taxable() * 0.05; }
    public double calculateDeliveryCharge() { return 30; }
    public int getReturnPeriod() { return 0; }
    public double applyFestivalOffer() { return 0; }
    public String getPostPurchaseMessage() { return "Keep refrigerated and consume before expiry."; }
}

class Bread extends GroceryProduct implements Expirable {
    Bread(String id, String name, String brand, double price, int qty, LocalDate mfg, LocalDate exp, String weight) {
        super(id, name, brand, price, qty, mfg, exp, weight);
    }
    public double calculateDiscount() { return getPrice() * 0.03; }
    public double calculateTax() { return taxable() * 0.05; }
    public double calculateDeliveryCharge() { return 20; }
    public int getReturnPeriod() { return 0; }
    public double applyFestivalOffer() { return 0; }
    public String getPostPurchaseMessage() { return "Store in a cool, dry place and consume within 3 days."; }
}

class Juice extends GroceryProduct implements Expirable {
    Juice(String id, String name, String brand, double price, int qty, LocalDate mfg, LocalDate exp, String weight) {
        super(id, name, brand, price, qty, mfg, exp, weight);
    }
    public double calculateDiscount() { return getPrice() * 0.05; }
    public double calculateTax() { return taxable() * 0.12; }
    public double calculateDeliveryCharge() { return 40; }
    public int getReturnPeriod() { return 2; }
    public double applyFestivalOffer() { return getPrice() * 0.02; }
    public String getPostPurchaseMessage() { return "Shake well and refrigerate after opening."; }
}

class Biscuits extends GroceryProduct {      // does NOT expire-track -> no Expirable
    Biscuits(String id, String name, String brand, double price, int qty, LocalDate mfg, LocalDate exp, String weight) {
        super(id, name, brand, price, qty, mfg, exp, weight);
    }
    public double calculateDiscount() { return getPrice() * 0.04; }
    public double calculateTax() { return taxable() * 0.12; }
    public double calculateDeliveryCharge() { return 25; }
    public int getReturnPeriod() { return 0; }
    public double applyFestivalOffer() { return 0; }
    public String getPostPurchaseMessage() { return "Seal the pack tightly after opening."; }
}

// ===================== CLOTHING =====================
abstract class ClothingProduct extends Product {
    private String size;
    private String material;
    private String genderCategory;

    protected ClothingProduct(String id, String name, String brand, double price, int qty,
                              String size, String material, String genderCategory) {
        super(id, name, brand, price, qty);
        this.size = size;
        this.material = material;
        this.genderCategory = genderCategory;
    }

    public String getSize() { return size; }
    public String getMaterial() { return material; }
    public String getGenderCategory() { return genderCategory; }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("   Size: " + size + " | Material: " + material + " | For: " + genderCategory);
    }

    @Override public String getDescription() { return getName() + " | Size " + size + " | " + genderCategory; }
    @Override protected String extraDetails() { return ", size='" + size + "', material='" + material + "'"; }
}

class Shirt extends ClothingProduct {
    Shirt(String id, String name, String brand, double price, int qty, String size, String material, String gender) {
        super(id, name, brand, price, qty, size, material, gender);
    }
    public double calculateDiscount() { return getPrice() * 0.20; }
    public double calculateTax() { return taxable() * 0.12; }
    public double calculateDeliveryCharge() { return 80; }
    public int getReturnPeriod() { return 30; }
    public double applyFestivalOffer() { return getPrice() * 0.10; }
    public String getPostPurchaseMessage() { return "Please retain the tags for returns."; }
}

class Jeans extends ClothingProduct {
    Jeans(String id, String name, String brand, double price, int qty, String size, String material, String gender) {
        super(id, name, brand, price, qty, size, material, gender);
    }
    public double calculateDiscount() { return getPrice() * 0.15; }
    public double calculateTax() { return taxable() * 0.12; }
    public double calculateDeliveryCharge() { return 100; }
    public int getReturnPeriod() { return 30; }
    public double applyFestivalOffer() { return getPrice() * 0.08; }
    public String getPostPurchaseMessage() { return "Wash inside-out in cold water to keep the colour."; }
}

class Jacket extends ClothingProduct {
    Jacket(String id, String name, String brand, double price, int qty, String size, String material, String gender) {
        super(id, name, brand, price, qty, size, material, gender);
    }
    public double calculateDiscount() { return getPrice() * 0.10; }
    public double calculateTax() { return taxable() * 0.12; }
    public double calculateDeliveryCharge() { return 150; }
    public int getReturnPeriod() { return 20; }
    public double applyFestivalOffer() { return getPrice() * 0.05; }
    public String getPostPurchaseMessage() { return "Dry clean only; keep the tags for returns."; }
}

// ===================== MEDICINE =====================
class Medicine extends Product implements Expirable, SpecialShipping {
    private String medicineName;
    private String manufacturer;
    private LocalDate expiryDate;
    private String dosage;
    private boolean returnable;

    Medicine(String id, String name, String brand, double price, int qty, String medicineName,
             String manufacturer, LocalDate expiryDate, String dosage, boolean returnable) {
        super(id, name, brand, price, qty);
        this.medicineName = medicineName;
        this.manufacturer = manufacturer;
        this.expiryDate = expiryDate;
        this.dosage = dosage;
        this.returnable = returnable;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public double calculateDiscount() { return getPrice() * 0.05; }
    public double calculateTax() { return taxable() * 0.05; }
    public double calculateDeliveryCharge() { return 50; }
    public int getReturnPeriod() { return returnable ? 7 : 0; }
    public double applyFestivalOffer() { return 0; }
    public String getDescription() { return medicineName + " | " + dosage + " | " + manufacturer + " | Expires: " + expiryDate.format(DATE_FMT); }
    public String getPostPurchaseMessage() { return "Store according to the manufacturer's instructions."; }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("   Medicine: " + medicineName + " | Dosage: " + dosage + " | Returnable: " + returnable);
    }

    @Override protected String extraDetails() {
        return ", medicine='" + medicineName + "', dosage='" + dosage + "', expiryDate='" + expiryDate.format(DATE_FMT) + "'";
    }
}

// ===================== PRICE HISTORY (snapshots) =====================
class ProductHistory {
    private final Product current;
    private final List<Product> snapshots = new ArrayList<Product>();

    ProductHistory(Product current) { this.current = current; }

    void updatePrice(double newPrice) {
        snapshots.add(current.clone());      // snapshot BEFORE the change
        current.setPrice(newPrice);
    }

    void display() {
        for (int i = 0; i < snapshots.size(); i++)
            System.out.println("Snapshot " + (i + 1) + ": " + snapshots.get(i).getName() + " Rs " + snapshots.get(i).getPrice());
        System.out.println("Current   : " + current.getName() + " Rs " + current.getPrice());
    }
}

// ===================== PRODUCT SERVICE =====================
class ProductService {
    private Product[] products = new Product[5];
    private int count = 0;

    // categories known to the service - add a new category here only
    private static final List<Class<? extends Product>> CATEGORIES = Arrays.<Class<? extends Product>>asList(
            ElectronicProduct.class, GroceryProduct.class, ClothingProduct.class, Medicine.class);

    // ---------- inventory ----------
    private int indexOf(Product p) {
        for (int i = 0; i < count; i++) if (products[i].equals(p)) return i;
        return -1;
    }

    public boolean containsProduct(Product p) { return indexOf(p) >= 0; }

    public boolean addProduct(Product p) {
        if (p == null || containsProduct(p)) return false;      // no duplicate logical entries
        if (count == products.length) products = Arrays.copyOf(products, count * 2);
        products[count++] = p;
        return true;
    }

    public boolean updateProduct(Product p) {
        int i = indexOf(p);
        if (i < 0) return false;
        products[i].updateFrom(p);                              // same entry updated, no 2nd E101
        return true;
    }

    public Product[] getProducts() { return Arrays.copyOf(products, count); }

    // ---------- searches ----------
    public Product findById(String id) {
        for (int i = 0; i < count; i++) if (products[i].getProductId().equalsIgnoreCase(id)) return products[i];
        return null;
    }

    public Product findByName(String name) {
        for (int i = 0; i < count; i++) if (products[i].getName().equalsIgnoreCase(name)) return products[i];
        return null;
    }

    public List<Product> search(String keyword) {                       // by name keyword
        List<Product> r = new ArrayList<Product>();
        for (int i = 0; i < count; i++)
            if (products[i].getName().toLowerCase().contains(keyword.toLowerCase())) r.add(products[i]);
        return r;
    }

    public List<Product> search(double min, double max) {               // by price range
        List<Product> r = new ArrayList<Product>();
        for (int i = 0; i < count; i++)
            if (products[i].getPrice() >= min && products[i].getPrice() <= max) r.add(products[i]);
        return r;
    }

    public List<Product> search(Class<? extends Product> category) {    // by category
        List<Product> r = new ArrayList<Product>();
        for (int i = 0; i < count; i++) if (category.isInstance(products[i])) r.add(products[i]);
        return r;
    }

    // ---------- statistics ----------
    public Product highestPriced() {
        Product best = null;
        for (int i = 0; i < count; i++) if (best == null || products[i].getPrice() > best.getPrice()) best = products[i];
        return best;
    }

    public Product lowestPriced() {
        Product best = null;
        for (int i = 0; i < count; i++) if (best == null || products[i].getPrice() < best.getPrice()) best = products[i];
        return best;
    }

    public double averagePrice() {
        if (count == 0) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) sum += products[i].getPrice();
        return sum / count;
    }

    public double averagePrice(Class<? extends Product> category) {
        List<Product> list = search(category);
        if (list.isEmpty()) return 0;
        double sum = 0;
        for (Product p : list) sum += p.getPrice();
        return sum / list.size();
    }

    public double inventoryValue() {
        double v = 0;
        for (int i = 0; i < count; i++) v += products[i].getPrice() * products[i].getQuantity();
        return v;
    }

    public double inventoryValue(Class<? extends Product> category) {
        double v = 0;
        for (Product p : search(category)) v += p.getPrice() * p.getQuantity();
        return v;
    }

    public Product mostExpensive(Class<? extends Product> category) {
        Product best = null;
        for (Product p : search(category)) if (best == null || p.getPrice() > best.getPrice()) best = p;
        return best;
    }

    public int countByCategory(Class<? extends Product> category) { return search(category).size(); }

    public void displayByCategory() {
        for (Class<? extends Product> c : CATEGORIES) {
            System.out.println("-- " + c.getSimpleName() + " (" + countByCategory(c) + ") --");
            for (Product p : search(c)) System.out.println("   " + p.getProductId() + " " + p.getName());
        }
    }

    // ---------- capability processing (no concrete class names) ----------
    public void processExpiry() {
        for (int i = 0; i < count; i++) {
            if (products[i] instanceof Expirable) {
                Expirable e = (Expirable) products[i];
                boolean expired = e.checkExpiry();
                System.out.println("   " + products[i].getName() + " expires " + e.getExpiryDate().format(Product.DATE_FMT)
                        + (expired ? " -> EXPIRED" : " -> OK"));
            }
        }
    }

    public void processBluetooth() {
        for (int i = 0; i < count; i++) {
            if (products[i] instanceof Bluetooth) {
                Bluetooth b = (Bluetooth) products[i];
                System.out.println("   " + products[i].getName());
                b.connectBluetooth();
                b.disconnectBluetooth();
            }
        }
    }

    public void processSpecialShipping() {
        for (int i = 0; i < count; i++) {
            if (products[i] instanceof SpecialShipping) {
                System.out.println("   " + products[i].getName());
                ((SpecialShipping) products[i]).prepareForShipping();
            }
        }
    }

    // ---------- common processing / audit ----------
    public static void processProduct(Product p) {
        double d = p.calculateDiscount(), f = p.applyFestivalOffer();
        System.out.println("Product Name     : " + p.getName());
        System.out.printf ("Original Price   : Rs %.2f%n", p.getPrice());
        System.out.printf ("Discount         : Rs %.2f%n", d);
        System.out.printf ("Festival Discount: Rs %.2f%n", f);
        System.out.printf ("Tax              : Rs %.2f%n", p.calculateTax());
        System.out.printf ("Delivery Charge  : Rs %.2f%n", p.calculateDeliveryCharge());
        System.out.println("Return Period    : " + p.getReturnPeriod() + " days");
        System.out.printf ("Final Price      : Rs %.2f%n", p.getFinalPrice());
        System.out.println("Message          : " + p.getPostPurchaseMessage());
        System.out.println();
    }

    public static void auditInventory(Product[] products) {
        for (Product product : products) System.out.println(product);
    }
}

// ===================== SHOPPING CART =====================
class CartItem {
    final Product product;
    int quantity;
    String coupon;

    CartItem(Product product, int quantity, String coupon) {
        this.product = product;
        this.quantity = quantity;
        this.coupon = coupon;
    }

    double original() { return product.getPrice() * quantity; }
    double discount() { return product.calculateDiscount() * quantity; }
    double couponDiscount() { return "FESTIVE20".equalsIgnoreCase(coupon) ? original() * 0.20 : 0; }   // assumption
    double festival() { return product.applyFestivalOffer() * quantity + couponDiscount(); }
    double tax() { return product.calculateTax() * quantity; }
    double delivery() { return product.calculateDeliveryCharge(); }          // once per line item
    double finalPrice() { return original() - discount() - festival() + tax() + delivery(); }
}

class ShoppingCart {
    private final List<CartItem> items = new ArrayList<CartItem>();

    private CartItem find(Product p) {
        for (CartItem ci : items) if (ci.product.equals(p)) return ci;     // logical identity
        return null;
    }

    public boolean addProduct(Product p) { return addProduct(p, 1, null); }
    public boolean addProduct(Product p, int qty) { return addProduct(p, qty, null); }

    public boolean addProduct(Product p, int qty, String coupon) {
        if (p == null || qty <= 0) { System.out.println("Invalid product/quantity."); return false; }
        CartItem existing = find(p);
        int total = qty + (existing == null ? 0 : existing.quantity);
        Product stockSource = existing == null ? p : existing.product;
        if (total > stockSource.getQuantity()) {
            System.out.println("Cannot add " + p.getName() + ": requested " + total + " but only "
                    + stockSource.getQuantity() + " in stock.");
            return false;
        }
        if (existing == null) items.add(new CartItem(p, qty, coupon));
        else {
            existing.quantity = total;                                     // merge
            if (coupon != null) existing.coupon = coupon;
        }
        return true;
    }

    public boolean removeProduct(Product p) {
        CartItem ci = find(p);
        return ci != null && items.remove(ci);
    }

    public double calculateTotal() {
        double t = 0;
        for (CartItem ci : items) t += ci.finalPrice();
        return t;
    }

    public void displayCart() {
        System.out.println("=========== " + Product.PLATFORM_NAME + " CART ===========");
        double sub = 0, disc = 0, fest = 0, tax = 0, del = 0;
        for (CartItem ci : items) {
            System.out.println(ci.product.getName() + "  x" + ci.quantity
                    + (ci.coupon != null ? "  [coupon " + ci.coupon + "]" : ""));
            System.out.printf("   Original %.2f - Discount %.2f - Festival %.2f + Tax %.2f + Delivery %.2f = Final %.2f%n",
                    ci.original(), ci.discount(), ci.festival(), ci.tax(), ci.delivery(), ci.finalPrice());
            System.out.println("   Return Period: " + ci.product.getReturnPeriod() + " days | "
                    + ci.product.getPostPurchaseMessage());
            sub += ci.original(); disc += ci.discount(); fest += ci.festival(); tax += ci.tax(); del += ci.delivery();
        }
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal                : Rs %.2f%n", sub);
        System.out.printf("Total Discount          : Rs %.2f%n", disc);
        System.out.printf("Total Festival Discount : Rs %.2f%n", fest);
        System.out.printf("Total Tax               : Rs %.2f%n", tax);
        System.out.printf("Total Delivery Charge   : Rs %.2f%n", del);
        System.out.printf("GRAND TOTAL             : Rs %.2f%n", calculateTotal());
    }

    public void checkout() {
        displayCart();
        for (CartItem ci : items) ci.product.reduceStock(ci.quantity);
        items.clear();
        System.out.println("Checkout complete. Thank you for shopping at " + Product.PLATFORM_NAME + "!");
    }
}

// ===================== MAIN =====================
public class ShoppingApplication {
    static void header(String s) { System.out.println("\n########## " + s + " ##########"); }

    public static void main(String[] args) {
        // ---- objects ----
        Laptop laptop1 = new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell Technologies", "USA"), "1 Year", 65, "Intel Core i7", "16GB");
        Laptop laptop2 = new Laptop("E103", "HP Pavilion", "HP", 58000, 8, new Manufacturer("HP Inc", "USA"), "1 Year", 60, "Intel Core i5", "8GB");
        Television tv = new Television("E102", "Samsung Television", "Samsung", 42000, 5, new Manufacturer("Samsung Electronics", "South Korea"), "2 Years", 120, 55);
        BluetoothSpeaker jbl = new BluetoothSpeaker("E104", "JBL Speaker", "JBL", 4500, 25, new Manufacturer("Harman", "USA"), "1 Year", 20);
        WirelessHeadphones phones = new WirelessHeadphones("E105", "Sony Headphones", "Sony", 9000, 15, new Manufacturer("Sony Corp", "Japan"), "1 Year", 5);
        SmartWatch watch = new SmartWatch("E106", "Noise Watch", "Noise", 3500, 30, new Manufacturer("Nexxbase", "India"), "1 Year", 2);
        Refrigerator fridge = new Refrigerator("E107", "LG Refrigerator", "LG", 30000, 4, new Manufacturer("LG Electronics", "South Korea"), "2 Years", 200);

        Milk milk = new Milk("G101", "Amul Taaza", "Amul", 68, 50, LocalDate.of(2026, 9, 28), LocalDate.of(2026, 10, 12), "1 Litre");
        Bread bread = new Bread("G102", "Britannia Bread", "Britannia", 40, 30, LocalDate.of(2026, 9, 28), LocalDate.of(2026, 10, 3), "400 g");
        Juice juice = new Juice("G103", "Real Fruit Juice", "Real", 110, 40, LocalDate.of(2026, 9, 1), LocalDate.of(2027, 3, 1), "1 Litre");

        Shirt shirt = new Shirt("C101", "Cotton Shirt", "Allen Solly", 1499, 20, "L", "Cotton", "Men");
        Jeans jeans = new Jeans("C102", "Slim Fit Jeans", "Levis", 2999, 15, "32", "Denim", "Men");

        Medicine med1 = new Medicine("M101", "Paracetamol 500", "Crocin", 30, 100, "Paracetamol", "GSK", LocalDate.of(2027, 3, 31), "500mg", true);
        Medicine med2 = new Medicine("M102", "Cough Syrup", "Benadryl", 120, 60, "Diphenhydramine", "Johnson & Johnson", LocalDate.of(2027, 1, 15), "10ml twice daily", false);

        // ---- store together in ONE Product[] ----
        Product[] products = { laptop1, laptop2, tv, jbl, phones, watch, fridge, milk, bread, juice, shirt, jeans, med1, med2 };

        ProductService service = new ProductService();
        for (Product p : products) service.addProduct(p);

        // ---- A. common reference ----
        header("A. Same Product reference, different behaviour");
        Product currentProduct;
        currentProduct = laptop1;
        currentProduct.displayProductDetails();
        System.out.println("Discount: " + currentProduct.calculateDiscount());
        currentProduct = milk;
        currentProduct.displayProductDetails();
        System.out.println("Discount: " + currentProduct.calculateDiscount());
        currentProduct = shirt;
        currentProduct.displayProductDetails();
        System.out.println("Discount: " + currentProduct.calculateDiscount());
        currentProduct = jbl;
        currentProduct.displayProductDetails();
        System.out.println("Discount: " + currentProduct.calculateDiscount());

        // ---- B. mixed array, one loop ----
        header("B. Mixed array - single loop");
        for (Product p : products) {
            p.displayProductDetails();
            System.out.println("   Discount=" + p.calculateDiscount() + " Tax=" + p.calculateTax()
                    + " Delivery=" + p.calculateDeliveryCharge() + " Return=" + p.getReturnPeriod() + "d");
            System.out.println("   " + p.getDescription());
            System.out.println("   " + p.getPostPurchaseMessage());
        }

        header("B2. processProduct() works for any product");
        ProductService.processProduct(laptop1);
        ProductService.processProduct(milk);
        ProductService.processProduct(med2);

        // ---- C. capabilities ----
        header("C. Capabilities");
        System.out.println("Bluetooth:");  service.processBluetooth();
        System.out.println("Expiry:");     service.processExpiry();
        System.out.println("Special shipping:"); service.processSpecialShipping();

        // ---- D. searches ----
        header("D. Searches");
        System.out.println("By ID E102     : " + service.findById("E102").getName());
        System.out.println("By name        : " + service.findByName("Amul Taaza").getProductId());
        System.out.println("Keyword 'dell' : " + service.search("dell").size() + " match(es)");
        System.out.println("Price 1000-5000:");
        for (Product p : service.search(1000, 5000)) System.out.println("   " + p.getName() + " Rs " + p.getPrice());
        System.out.println("Clothing       :");
        for (Product p : service.search(ClothingProduct.class)) System.out.println("   " + p.getName());

        // ---- E. statistics ----
        header("E. Statistics");
        System.out.println("Highest priced : " + service.highestPriced().getName());
        System.out.println("Lowest priced  : " + service.lowestPriced().getName());
        System.out.printf ("Average price  : %.2f%n", service.averagePrice());
        System.out.printf ("Inventory value: %.2f%n", service.inventoryValue());
        System.out.printf ("Electronic value: %.2f%n", service.inventoryValue(ElectronicProduct.class));
        System.out.printf ("Grocery avg price: %.2f%n", service.averagePrice(GroceryProduct.class));
        System.out.println("Most expensive Electronic: " + service.mostExpensive(ElectronicProduct.class).getName());
        service.displayByCategory();

        // ---- F. comparison ----
        header("F. Product identity");
        Product p1 = new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "Intel Core i7", "16GB");
        Product p2 = new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "Intel Core i7", "16GB");
        Product p3 = new Laptop("E205", "Lenovo IdeaPad", "Lenovo", 50000, 5, new Manufacturer("Lenovo", "China"), "1 Year", 60, "Ryzen 5", "8GB");
        System.out.println("p1.equals(p1)     : " + p1.equals(p1));
        System.out.println("p1.equals(p2)     : " + p1.equals(p2) + "   (same ID, separate objects)");
        System.out.println("p1 == p2          : " + (p1 == p2));
        System.out.println("p1.equals(p3)     : " + p1.equals(p3));
        System.out.println("p1.equals(null)   : " + p1.equals(null));
        System.out.println("p1.equals(String) : " + p1.equals("E101"));

        header("F2. Duplicate prevention / update / HashSet");
        System.out.println("containsProduct(another E101): " + service.containsProduct(p2));
        System.out.println("add duplicate E101 accepted? : " + service.addProduct(p2));
        Laptop newer = new Laptop("E101", "Dell Inspiron", "Dell", 62000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "Intel Core i7", "16GB");
        service.updateProduct(newer);
        System.out.println("After updateProduct, E101 price = " + service.findById("E101").getPrice()
                + ", total products still " + service.getProducts().length);
        laptop1.setPrice(65000);   // restore for later demos

        Set<Product> set = new HashSet<Product>();
        set.add(new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "i7", "16GB"));
        set.add(new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "i7", "16GB"));
        set.add(new Laptop("E102", "Second Laptop", "Dell", 55000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "i5", "8GB"));
        set.add(new Milk("G101", "Amul Taaza", "Amul", 68, 50, LocalDate.of(2026, 9, 28), LocalDate.of(2026, 10, 12), "1 Litre"));
        set.add(new Milk("G101", "Amul Taaza", "Amul", 68, 50, LocalDate.of(2026, 9, 28), LocalDate.of(2026, 10, 12), "1 Litre"));
        set.add(new Shirt("C101", "Cotton Shirt", "Allen Solly", 1499, 20, "L", "Cotton", "Men"));
        System.out.println("HashSet size (expected 4): " + set.size());

        // ---- G. independent copy ----
        header("G. Independent copy");
        BluetoothSpeaker sony = new BluetoothSpeaker("E501", "Sony Bluetooth Speaker", "Sony", 8000, 10, new Manufacturer("Sony Corp", "Japan"), "1 Year", 25);
        BluetoothSpeaker sonyCopy = (BluetoothSpeaker) sony.clone();
        System.out.println("Before -> original: " + sony.getPrice() + ", copy: " + sonyCopy.getPrice());
        sonyCopy.setPrice(7500);
        System.out.println("After  -> original: " + sony.getPrice() + ", copy: " + sonyCopy.getPrice());
        System.out.println("Same object? " + (sony == sonyCopy));

        Laptop lapCopy = (Laptop) laptop1.clone();
        System.out.println("Copied laptop -> " + lapCopy);
        Milk milkCopy = (Milk) milk.clone();
        System.out.println("Copied milk   -> " + milkCopy);
        Shirt shirtCopy = (Shirt) shirt.clone();
        System.out.println("Copied shirt  -> " + shirtCopy);

        header("G2. Nested object (Manufacturer) deep copy");
        lapCopy.getManufacturer().setName("CHANGED-ON-COPY");
        System.out.println("Original manufacturer: " + laptop1.getManufacturer());
        System.out.println("Copy manufacturer    : " + lapCopy.getManufacturer());

        // ---- H. snapshots & history ----
        header("H. Snapshot / price history");
        Laptop dell = new Laptop("E101", "Dell Inspiron", "Dell", 65000, 10, new Manufacturer("Dell", "USA"), "1 Year", 65, "Intel Core i7", "16GB");
        ProductHistory history = new ProductHistory(dell);
        history.updatePrice(62000);
        history.updatePrice(60000);
        history.display();

        // ---- I. printing ----
        header("I. Direct printing");
        System.out.println(laptop1);
        System.out.println(milk);
        System.out.println(shirt);

        header("I2. Inventory audit");
        ProductService.auditInventory(products);

        // ---- J. cart ----
        header("J. Mixed cart");
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(laptop1);
        cart.addProduct(milk, 2);
        cart.addProduct(shirt);
        cart.addProduct(jbl);
        cart.addProduct(med1);
        cart.checkout();

        header("J2. Merge, stock check, coupon");
        ShoppingCart cart2 = new ShoppingCart();
        cart2.addProduct(laptop2);
        cart2.addProduct(new Laptop("E103", "HP Pavilion", "HP", 58000, 8, new Manufacturer("HP Inc", "USA"), "1 Year", 60, "Intel Core i5", "8GB"), 2, "FESTIVE20");
        cart2.addProduct(tv, 99);      // exceeds stock -> rejected
        cart2.displayCart();           // HP Pavilion x3 (merged)
    }
}
