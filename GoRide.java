import java.util.ArrayList;


/*
 * CUSTOMER
 *
 * Customer HAS-A multiple Rides
 */
class Customer {

    private final int customerId;
    private String name;
    private String mobileNumber;

    private ArrayList<Ride> rides = new ArrayList<>();


    Customer(
            int customerId,
            String name,
            String mobileNumber) {

        this.customerId = customerId;
        this.name = name;
        this.mobileNumber = mobileNumber;
    }


    public int getCustomerId() {
        return customerId;
    }


    public String getName() {
        return name;
    }


    public String getMobileNumber() {
        return mobileNumber;
    }


    public void setName(String name) {

        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }


    public void setMobileNumber(String mobileNumber) {

        if (mobileNumber != null && !mobileNumber.isEmpty()) {
            this.mobileNumber = mobileNumber;
        }
    }


    /*
     * addRide(Ride ride) : boolean
     */
    public boolean addRide(Ride ride) {

        if (ride == null) {
            return false;
        }

        return rides.add(ride);
    }


    /*
     * removeRide(int rideId) : boolean
     */
    public boolean removeRide(int rideId) {

        Ride ride = findRide(rideId);

        if (ride != null) {
            rides.remove(ride);
            return true;
        }

        return false;
    }


    /*
     * findRide(int rideId) : Ride
     */
    public Ride findRide(int rideId) {

        for (Ride ride : rides) {

            if (ride.getRideId() == rideId) {
                return ride;
            }
        }

        return null;
    }


    /*
     * hasRide(int rideId) : boolean
     */
    public boolean hasRide(int rideId) {

        return findRide(rideId) != null;
    }


    /*
     * searchVehicle(...) : Vehicle[]
     */
    public Vehicle[] searchVehicle(
            String location,
            String vehicleType,
            GoRideSystem system) {

        if (system == null) {
            return new Vehicle[0];
        }

        return system.searchVehicle(
                location,
                vehicleType
        );
    }


    /*
     * bookRide(...) : Ride
     */
    public Ride bookRide(
            Vehicle vehicle,
            String pickup,
            String destination,
            double distance,
            Driver driver,
            GoRideSystem system) {

        if (system == null) {
            return null;
        }

        return system.bookRide(
                this,
                vehicle,
                driver,
                pickup,
                destination,
                distance
        );
    }


    /*
     * rateDriver(Driver driver, int rating) : boolean
     */
    public boolean rateDriver(
            Driver driver,
            int rating) {

        if (driver == null) {
            return false;
        }

        return driver.updateRating(rating);
    }


    /*
     * getRideHistory() : Ride[]
     */
    public Ride[] getRideHistory() {

        return rides.toArray(
                new Ride[0]
        );
    }


    public Ride getLatestRide() {

        if (rides.isEmpty()) {
            return null;
        }

        return rides.get(
                rides.size() - 1
        );
    }


    public int getTotalRides() {

        return rides.size();
    }


    public int getCompletedRides() {

        int count = 0;

        for (Ride ride : rides) {

            if (ride.isCompleted()) {
                count++;
            }
        }

        return count;
    }


    public int getCancelledRides() {

        int count = 0;

        for (Ride ride : rides) {

            if (ride.isCancelled()) {
                count++;
            }
        }

        return count;
    }


    public double getTotalFarePaid() {

        double total = 0;

        for (Ride ride : rides) {

            if (ride.getPayment() != null
                    && ride.getPayment().isPaid()) {

                total += ride.getFare();
            }
        }

        return total;
    }


    public void displayCustomerDetails() {

        System.out.println(
                "\nCustomer ID: "
                + customerId
        );

        System.out.println(
                "Name: "
                + name
        );

        System.out.println(
                "Mobile Number: "
                + mobileNumber
        );

        System.out.println(
                "Total Rides: "
                + getTotalRides()
        );

        System.out.println(
                "Completed Rides: "
                + getCompletedRides()
        );

        System.out.println(
                "Cancelled Rides: "
                + getCancelledRides()
        );

        System.out.println(
                "Total Fare Paid: ₹"
                + getTotalFarePaid()
        );
    }


    public void displayRideHistory() {

        System.out.println(
                "\n========== RAHUL'S RIDE HISTORY =========="
        );

        if (rides.isEmpty()) {

            System.out.println(
                    "No previous rides."
            );

            return;
        }

        for (Ride ride : rides) {
            ride.displayRideDetails();
        }
    }
}


/*
 * ABSTRACT VEHICLE
 *
 * Car IS-A Vehicle
 * Bike IS-A Vehicle
 * Auto IS-A Vehicle
 */
abstract class Vehicle {

    private final String vehicleNumber;

    private String vehicleModel;

    private String currentLocation;

    private boolean available;

    private double farePerKilometer;


    Vehicle(
            String vehicleNumber,
            String vehicleModel,
            String currentLocation,
            double farePerKilometer) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleModel = vehicleModel;
        this.currentLocation = currentLocation;
        this.farePerKilometer = farePerKilometer;

        available = true;
    }


    /*
     * FINAL VARIABLE
     *
     * Registration number cannot change.
     */
    public final String getVehicleNumber() {

        return vehicleNumber;
    }


    public String getVehicleModel() {

        return vehicleModel;
    }


    public String getCurrentLocation() {

        return currentLocation;
    }


    public boolean isAvailable() {

        return available;
    }


    public double getFarePerKilometer() {

        return farePerKilometer;
    }


    public void setVehicleModel(
            String vehicleModel) {

        if (
                vehicleModel != null
                && !vehicleModel.isEmpty()
        ) {

            this.vehicleModel = vehicleModel;
        }
    }


    public void setFarePerKilometer(
            double farePerKilometer) {

        if (farePerKilometer > 0) {

            this.farePerKilometer =
                    farePerKilometer;
        }
    }


    /*
     * markAvailable() : void
     */
    public void markAvailable() {

        available = true;

        System.out.println(
                vehicleNumber
                + " is now AVAILABLE."
        );
    }


    /*
     * markUnavailable() : void
     */
    public void markUnavailable() {

        available = false;

        System.out.println(
                vehicleNumber
                + " is now UNAVAILABLE."
        );
    }


    /*
     * updateLocation(String location) : void
     */
    public void updateLocation(
            String location) {

        if (
                location != null
                && !location.isEmpty()
        ) {

            currentLocation = location;
        }
    }


    /*
     * calculateFare(double distance) : double
     */
    public double calculateFare(
            double distance) {

        if (distance <= 0) {
            return 0;
        }

        return distance * farePerKilometer;
    }


    /*
     * getFareForDistance(double distance)
     */
    public double getFareForDistance(
            double distance) {

        return calculateFare(distance);
    }


    /*
     * isAvailableAt(String location) : boolean
     */
    public boolean isAvailableAt(
            String location) {

        if (location == null) {
            return false;
        }

        return available
                && currentLocation
                .equalsIgnoreCase(location);
    }


    /*
     * isSameLocation(String location) : boolean
     */
    public boolean isSameLocation(
            String location) {

        if (location == null) {
            return false;
        }

        return currentLocation
                .equalsIgnoreCase(location);
    }


    /*
     * getVehicleSummary() : String
     */
    public String getVehicleSummary() {

        return getVehicleType()
                + " "
                + vehicleModel
                + " ("
                + vehicleNumber
                + ")";
    }


    /*
     * FINAL METHOD
     *
     * Cannot be overridden by subclasses.
     */
    public final boolean safetyVerification() {

        System.out.println(
                "Safety verification completed for "
                + vehicleNumber
        );

        return true;
    }


    public abstract String getVehicleType();


    public abstract void displayVehicleDetails();
}


/*
 * CAR
 *
 * Car IS-A Vehicle
 */
class Car extends Vehicle {

    private int numberOfSeats;

    private boolean airConditioning;


    Car(
            String vehicleNumber,
            String vehicleModel,
            String currentLocation,
            double farePerKilometer,
            int numberOfSeats,
            boolean airConditioning) {

        super(
                vehicleNumber,
                vehicleModel,
                currentLocation,
                farePerKilometer
        );

        this.numberOfSeats =
                numberOfSeats;

        this.airConditioning =
                airConditioning;
    }


    public int getNumberOfSeats() {

        return numberOfSeats;
    }


    public boolean hasAirConditioning() {

        return airConditioning;
    }


    public void setNumberOfSeats(
            int numberOfSeats) {

        if (numberOfSeats > 0) {

            this.numberOfSeats =
                    numberOfSeats;
        }
    }


    public void setAirConditioning(
            boolean airConditioning) {

        this.airConditioning =
                airConditioning;
    }


    public void turnAirConditioningOn() {

        airConditioning = true;
    }


    public void turnAirConditioningOff() {

        airConditioning = false;
    }


    public boolean canAccommodate(
            int passengers) {

        return passengers > 0
                && passengers <= numberOfSeats;
    }


    @Override
    public String getVehicleType() {

        return "Car";
    }


    @Override
    public void displayVehicleDetails() {

        System.out.println(
                "Car"
                + " | Number: "
                + getVehicleNumber()
                + " | Model: "
                + getVehicleModel()
                + " | Location: "
                + getCurrentLocation()
                + " | Fare: ₹"
                + getFarePerKilometer()
                + "/km"
                + " | Seats: "
                + numberOfSeats
                + " | AC: "
                + (
                    airConditioning
                    ? "Yes"
                    : "No"
                )
                + " | Available: "
                + isAvailable()
        );
    }
}


/*
 * BIKE
 *
 * Bike IS-A Vehicle
 */
class Bike extends Vehicle {

    private boolean helmetAvailable;


    Bike(
            String vehicleNumber,
            String vehicleModel,
            String currentLocation,
            double farePerKilometer,
            boolean helmetAvailable) {

        super(
                vehicleNumber,
                vehicleModel,
                currentLocation,
                farePerKilometer
        );

        this.helmetAvailable =
                helmetAvailable;
    }


    public boolean isHelmetAvailable() {

        return helmetAvailable;
    }


    public void setHelmetAvailable(
            boolean helmetAvailable) {

        this.helmetAvailable =
                helmetAvailable;
    }


    public void provideHelmet() {

        helmetAvailable = true;
    }


    public void removeHelmet() {

        helmetAvailable = false;
    }


    public boolean canCarryPassenger() {

        return helmetAvailable;
    }


    @Override
    public String getVehicleType() {

        return "Bike";
    }


    @Override
    public void displayVehicleDetails() {

        System.out.println(
                "Bike"
                + " | Number: "
                + getVehicleNumber()
                + " | Model: "
                + getVehicleModel()
                + " | Location: "
                + getCurrentLocation()
                + " | Fare: ₹"
                + getFarePerKilometer()
                + "/km"
                + " | Helmet: "
                + (
                    helmetAvailable
                    ? "Available"
                    : "Not Available"
                )
                + " | Available: "
                + isAvailable()
        );
    }
}


/*
 * AUTO
 *
 * Auto IS-A Vehicle
 */
class Auto extends Vehicle {

    private int maximumPassengers;


    Auto(
            String vehicleNumber,
            String vehicleModel,
            String currentLocation,
            double farePerKilometer,
            int maximumPassengers) {

        super(
                vehicleNumber,
                vehicleModel,
                currentLocation,
                farePerKilometer
        );

        this.maximumPassengers =
                maximumPassengers;
    }


    public int getMaximumPassengers() {

        return maximumPassengers;
    }


    public void setMaximumPassengers(
            int maximumPassengers) {

        if (maximumPassengers > 0) {

            this.maximumPassengers =
                    maximumPassengers;
        }
    }


    public boolean canAccommodate(
            int passengers) {

        return passengers > 0
                && passengers <= maximumPassengers;
    }


    @Override
    public String getVehicleType() {

        return "Auto";
    }


    @Override
    public void displayVehicleDetails() {

        System.out.println(
                "Auto"
                + " | Number: "
                + getVehicleNumber()
                + " | Model: "
                + getVehicleModel()
                + " | Location: "
                + getCurrentLocation()
                + " | Fare: ₹"
                + getFarePerKilometer()
                + "/km"
                + " | Max Passengers: "
                + maximumPassengers
                + " | Available: "
                + isAvailable()
        );
    }
}


/*
 * DRIVER
 *
 * Driver HAS-A Vehicle
 */
class Driver {

    private final int driverId;

    private String name;

    private String mobileNumber;

    private double rating;

    private String currentLocation;

    private boolean available;

    private Vehicle vehicle;


    Driver(
            int driverId,
            String name,
            String mobileNumber,
            double rating,
            String currentLocation) {

        this.driverId = driverId;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.rating = rating;
        this.currentLocation = currentLocation;

        available = true;
    }


    public int getDriverId() {

        return driverId;
    }


    public String getName() {

        return name;
    }


    public String getMobileNumber() {

        return mobileNumber;
    }


    public double getRating() {

        return rating;
    }


    public String getCurrentLocation() {

        return currentLocation;
    }


    public boolean isAvailable() {

        return available;
    }


    public Vehicle getVehicle() {

        return vehicle;
    }


    /*
     * associateVehicle(Vehicle vehicle)
     * : boolean
     */
    public boolean associateVehicle(
            Vehicle vehicle) {

        if (vehicle == null) {
            return false;
        }

        this.vehicle = vehicle;

        return true;
    }


    public boolean hasVehicle() {

        return vehicle != null;
    }


    public boolean canAcceptRide() {

        return available
                && vehicle != null;
    }


    public boolean isAtLocation(
            String location) {

        if (location == null) {
            return false;
        }

        return currentLocation
                .equalsIgnoreCase(location);
    }


    public String getVehicleNumber() {

        if (vehicle == null) {
            return "No vehicle";
        }

        return vehicle.getVehicleNumber();
    }


    public String getDriverSummary() {

        return name
                + " (ID: "
                + driverId
                + ", Rating: "
                + rating
                + ")";
    }


    /*
     * acceptRide(Ride ride) : boolean
     */
    public boolean acceptRide(
            Ride ride) {

        if (ride == null) {
            return false;
        }

        if (ride.getDriver() != this) {
            return false;
        }

        if (!canAcceptRide()) {
            return false;
        }

        System.out.println(
                name
                + " accepted Ride ID "
                + ride.getRideId()
        );

        available = false;

        vehicle.markUnavailable();

        ride.setDriverAccepted(true);

        return true;
    }


    /*
     * rejectRide(Ride ride) : boolean
     */
    public boolean rejectRide(
            Ride ride) {

        if (ride == null) {
            return false;
        }

        if (ride.getDriver() != this) {
            return false;
        }

        System.out.println(
                name
                + " rejected Ride ID "
                + ride.getRideId()
        );

        ride.setDriverAccepted(false);

        return true;
    }


    /*
     * updateLocation(String location)
     */
    public void updateLocation(
            String location) {

        if (
                location != null
                && !location.isEmpty()
        ) {

            currentLocation = location;

            if (vehicle != null) {
                vehicle.updateLocation(location);
            }
        }
    }


    /*
     * startRide(Ride ride) : boolean
     */
    public boolean startRide(
            Ride ride) {

        if (ride == null) {
            return false;
        }

        if (ride.getDriver() != this) {
            return false;
        }

        return ride.startRide();
    }


    /*
     * completeRide(Ride ride) : boolean
     */
    public boolean completeRide(
            Ride ride) {

        if (ride == null) {
            return false;
        }

        if (ride.getDriver() != this) {
            return false;
        }

        boolean completed =
                ride.completeRide();

        if (completed) {

            resetAvailability();
        }

        return completed;
    }


    public void resetAvailability() {

        available = true;

        if (vehicle != null) {
            vehicle.markAvailable();
        }
    }


    public void markAvailable() {

        available = true;

        if (vehicle != null) {
            vehicle.markAvailable();
        }
    }


    public void markUnavailable() {

        available = false;

        if (vehicle != null) {
            vehicle.markUnavailable();
        }
    }


    /*
     * updateRating(int rating) : boolean
     */
    public boolean updateRating(
            int rating) {

        if (rating < 1 || rating > 5) {
            return false;
        }

        this.rating = rating;

        return true;
    }


    public void displayDriverDetails() {

        System.out.println(
                "Driver ID: "
                + driverId
                + " | Name: "
                + name
                + " | Mobile: "
                + mobileNumber
                + " | Rating: "
                + rating
                + " | Location: "
                + currentLocation
                + " | Available: "
                + available
                + " | Vehicle: "
                + getVehicleNumber()
        );
    }
}


/*
 * RIDE
 *
 * Ride HAS-A Customer
 * Ride HAS-A Driver
 * Ride HAS-A Vehicle
 * Ride HAS-A Payment
 */
class Ride {

    public static final String BOOKED =
            "Booked";

    public static final String IN_PROGRESS =
            "In Progress";

    public static final String COMPLETED =
            "Completed";

    public static final String CANCELLED =
            "Cancelled";


    private final int rideId;

    private Customer customer;

    private Driver driver;

    private Vehicle vehicle;

    private String pickupLocation;

    private String destination;

    private double distance;

    private double fare;

    private String status;

    private Payment payment;

    private boolean driverAccepted;


    Ride(
            int rideId,
            Customer customer,
            Vehicle vehicle,
            Driver driver,
            String pickupLocation,
            String destination,
            double distance) {

        this.rideId = rideId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.driver = driver;
        this.pickupLocation =
                pickupLocation;
        this.destination =
                destination;
        this.distance = distance;

        this.fare =
                vehicle.calculateFare(distance);

        this.status = BOOKED;

        driverAccepted = false;
    }


    public int getRideId() {

        return rideId;
    }


    public Customer getCustomer() {

        return customer;
    }


    public Driver getDriver() {

        return driver;
    }


    public Vehicle getVehicle() {

        return vehicle;
    }


    public String getPickupLocation() {

        return pickupLocation;
    }


    public String getDestination() {

        return destination;
    }


    public double getDistance() {

        return distance;
    }


    public double getFare() {

        return fare;
    }


    public String getStatus() {

        return status;
    }


    public Payment getPayment() {

        return payment;
    }


    public boolean isDriverAccepted() {

        return driverAccepted;
    }


    public boolean setDriverAccepted(
            boolean accepted) {

        driverAccepted = accepted;

        return true;
    }


    /*
     * assignDriver(Driver driver)
     * : boolean
     */
    public boolean assignDriver(
            Driver driver) {

        if (
                driver == null
                || !driver.isAvailable()
        ) {

            return false;
        }

        if (
                driver.getVehicle() != vehicle
        ) {

            return false;
        }

        this.driver = driver;

        System.out.println(
                "Driver "
                + driver.getName()
                + " assigned to Ride ID "
                + rideId
        );

        return true;
    }


    /*
     * startRide() : boolean
     */
    public boolean startRide() {

        if (!isBooked()) {
            return false;
        }

        if (!driverAccepted) {
            return false;
        }

        if (driver == null || vehicle == null) {
            return false;
        }

        if (!vehicle.safetyVerification()) {
            return false;
        }

        status = IN_PROGRESS;

        System.out.println(
                "Ride ID "
                + rideId
                + " started."
        );

        return true;
    }


    /*
     * completeRide() : boolean
     */
    public boolean completeRide() {

        if (!isInProgress()) {
            return false;
        }

        status = COMPLETED;

        System.out.println(
                "Ride ID "
                + rideId
                + " completed."
        );

        return true;
    }


    /*
     * cancelRide() : boolean
     */
    public boolean cancelRide() {

        if (
                isCompleted()
                || isCancelled()
                || isInProgress()
        ) {

            System.out.println(
                    "Ride cannot be cancelled."
            );

            return false;
        }

        status = CANCELLED;

        driverAccepted = false;

        if (driver != null) {
            driver.resetAvailability();
        }

        if (vehicle != null) {
            vehicle.markAvailable();
        }

        System.out.println(
                "Ride ID "
                + rideId
                + " cancelled successfully."
        );

        return true;
    }


    /*
     * calculateFare() : double
     */
    public double calculateFare() {

        fare =
                vehicle.calculateFare(distance);

        return fare;
    }


    /*
     * createPayment(...) : Payment
     */
    public Payment createPayment(
            int paymentId,
            String mode) {

        if (!isCompleted()) {
            return null;
        }

        payment =
                new Payment(
                        paymentId,
                        fare,
                        mode,
                        this
                );

        return payment;
    }


    public boolean isCompleted() {

        return status.equals(COMPLETED);
    }


    public boolean isCancelled() {

        return status.equals(CANCELLED);
    }


    public boolean isBooked() {

        return status.equals(BOOKED);
    }


    public boolean isInProgress() {

        return status.equals(IN_PROGRESS);
    }


    public boolean hasDriver() {

        return driver != null;
    }


    public boolean hasPayment() {

        return payment != null;
    }


    public boolean isPaymentCompleted() {

        return payment != null
                && payment.isPaid();
    }


    public String getPaymentStatus() {

        if (payment == null) {
            return "Not Created";
        }

        return payment.getPaymentStatus();
    }


    public String getVehicleDetails() {

        return vehicle.getVehicleType()
                + " - "
                + vehicle.getVehicleNumber()
                + " - "
                + vehicle.getVehicleModel();
    }


    public void updateDistance(
            double distance) {

        if (
                distance > 0
                && isInProgress()
        ) {

            this.distance = distance;

            this.fare =
                    calculateFare();
        }
    }


    public void updatePickupLocation(
            String pickupLocation) {

        if (
                isBooked()
                && pickupLocation != null
                && !pickupLocation.isEmpty()
        ) {

            this.pickupLocation =
                    pickupLocation;
        }
    }


    public void updateDestination(
            String destination) {

        if (
                isBooked()
                && destination != null
                && !destination.isEmpty()
        ) {

            this.destination =
                    destination;
        }
    }


    public void displayRideDetails() {

        System.out.println(
                "\n-----------------------------"
        );

        System.out.println(
                "Ride ID: "
                + rideId
        );

        System.out.println(
                "Driver Name: "
                + (
                    driver != null
                    ? driver.getName()
                    : "Not Assigned"
                )
        );

        System.out.println(
                "Vehicle: "
                + getVehicleDetails()
        );

        System.out.println(
                "Pickup: "
                + pickupLocation
        );

        System.out.println(
                "Destination: "
                + destination
        );

        System.out.println(
                "Distance: "
                + distance
                + " km"
        );

        System.out.println(
                "Fare: ₹"
                + fare
        );

        System.out.println(
                "Ride Status: "
                + status
        );

        System.out.println(
                "Payment Status: "
                + getPaymentStatus()
        );
    }
}


/*
 * PAYMENT
 *
 * Payment HAS-A Ride
 */
class Payment {

    public static final String PENDING =
            "Pending";

    public static final String PAID =
            "Paid";


    private final int paymentId;

    private double amount;

    private String paymentMode;

    private String paymentStatus;

    private Ride ride;


    Payment(
            int paymentId,
            double amount,
            String paymentMode,
            Ride ride) {

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentStatus = PENDING;
        this.ride = ride;
    }


    public int getPaymentId() {

        return paymentId;
    }


    public double getAmount() {

        return amount;
    }


    public String getPaymentMode() {

        return paymentMode;
    }


    public String getPaymentStatus() {

        return paymentStatus;
    }


    public Ride getRide() {

        return ride;
    }


    public void setPaymentMode(
            String paymentMode) {

        if (
                paymentMode != null
                && !paymentMode.isEmpty()
                && paymentStatus.equals(PENDING)
        ) {

            this.paymentMode =
                    paymentMode;
        }
    }


    /*
     * makePayment(double amount)
     * : boolean
     */
    public boolean makePayment(
            double amount) {

        if (
                amount <= 0
                || amount != this.amount
                || !canBePaid()
        ) {

            return false;
        }

        paymentStatus = PAID;

        System.out.println(
                "Payment of ₹"
                + amount
                + " completed using "
                + paymentMode
        );

        return true;
    }


    public boolean isValidAmount(
            double amount) {

        return amount == this.amount;
    }


    public boolean canBePaid() {

        return paymentStatus.equals(PENDING);
    }


    public boolean isPaid() {

        return paymentStatus.equals(PAID);
    }


    public boolean isPending() {

        return paymentStatus.equals(PENDING);
    }


    public boolean changePaymentMode(
            String mode) {

        if (
                !isPending()
                || mode == null
                || mode.isEmpty()
        ) {

            return false;
        }

        paymentMode = mode;

        return true;
    }


    public String getReceipt() {

        return "Payment ID: "
                + paymentId
                + " | Amount: ₹"
                + amount
                + " | Mode: "
                + paymentMode
                + " | Status: "
                + paymentStatus;
    }


    public void displayPaymentDetails() {

        System.out.println(
                "\nPayment ID: "
                + paymentId
                + " | Amount: ₹"
                + amount
                + " | Mode: "
                + paymentMode
                + " | Status: "
                + paymentStatus
        );
    }
}


/*
 * FINAL CLASS
 *
 * PaymentSecurityConfiguration
 * cannot be inherited.
 */
final class PaymentSecurityConfiguration {

    private String paymentGatewayName;

    private final String merchantCode;

    private String securityMode;

    private int transactionTimeout;


    PaymentSecurityConfiguration(
            String paymentGatewayName,
            String merchantCode,
            String securityMode,
            int transactionTimeout) {

        this.paymentGatewayName =
                paymentGatewayName;

        this.merchantCode =
                merchantCode;

        this.securityMode =
                securityMode;

        this.transactionTimeout =
                transactionTimeout;
    }


    public String getPaymentGatewayName() {

        return paymentGatewayName;
    }


    public String getMerchantCode() {

        return merchantCode;
    }


    public String getSecurityMode() {

        return securityMode;
    }


    public int getTransactionTimeout() {

        return transactionTimeout;
    }


    public void setPaymentGatewayName(
            String paymentGatewayName) {

        if (
                paymentGatewayName != null
                && !paymentGatewayName.isEmpty()
        ) {

            this.paymentGatewayName =
                    paymentGatewayName;
        }
    }


    public void setSecurityMode(
            String securityMode) {

        if (
                securityMode != null
                && !securityMode.isEmpty()
        ) {

            this.securityMode =
                    securityMode;
        }
    }


    public void setTransactionTimeout(
            int transactionTimeout) {

        if (transactionTimeout > 0) {

            this.transactionTimeout =
                    transactionTimeout;
        }
    }


    public boolean validateConfiguration() {

        return paymentGatewayName != null
                && !paymentGatewayName.isEmpty()
                && merchantCode != null
                && !merchantCode.isEmpty()
                && securityMode != null
                && !securityMode.isEmpty()
                && transactionTimeout > 0;
    }


    public boolean isSecure() {

        return validateConfiguration()
                && transactionTimeout <= 120;
    }


    public void displayConfiguration() {

        System.out.println(
                "\n========== PAYMENT SECURITY CONFIGURATION =========="
        );

        System.out.println(
                "Payment Gateway: "
                + paymentGatewayName
        );

        System.out.println(
                "Merchant Code: "
                + merchantCode
        );

        System.out.println(
                "Security Mode: "
                + securityMode
        );

        System.out.println(
                "Transaction Timeout: "
                + transactionTimeout
                + " seconds"
        );

        System.out.println(
                "Configuration Valid: "
                + validateConfiguration()
        );
    }
}


/*
 * GORIDE SYSTEM
 *
 * HAS-A Vehicles
 * HAS-A Drivers
 */
class GoRideSystem {

    private ArrayList<Vehicle> vehicles =
            new ArrayList<>();

    private ArrayList<Driver> drivers =
            new ArrayList<>();

    private int nextRideId = 1001;


    /*
     * registerVehicle(Vehicle vehicle)
     * : boolean
     */
    public boolean registerVehicle(
            Vehicle vehicle) {

        if (vehicle == null) {
            return false;
        }

        if (
                findVehicle(
                        vehicle.getVehicleNumber()
                ) != null
        ) {

            return false;
        }

        return vehicles.add(vehicle);
    }


    /*
     * removeVehicle(String vehicleNumber)
     * : boolean
     */
    public boolean removeVehicle(
            String vehicleNumber) {

        Vehicle vehicle =
                findVehicle(vehicleNumber);

        if (vehicle != null) {

            vehicles.remove(vehicle);

            return true;
        }

        return false;
    }


    /*
     * findVehicle(String vehicleNumber)
     * : Vehicle
     */
    public Vehicle findVehicle(
            String vehicleNumber) {

        if (vehicleNumber == null) {
            return null;
        }

        for (Vehicle vehicle : vehicles) {

            if (
                    vehicle.getVehicleNumber()
                    .equalsIgnoreCase(
                            vehicleNumber
                    )
            ) {

                return vehicle;
            }
        }

        return null;
    }


    /*
     * registerDriver(Driver driver)
     * : boolean
     */
    public boolean registerDriver(
            Driver driver) {

        if (driver == null) {
            return false;
        }

        if (
                findDriver(
                        driver.getDriverId()
                ) != null
        ) {

            return false;
        }

        return drivers.add(driver);
    }


    /*
     * findDriver(int driverId)
     * : Driver
     */
    public Driver findDriver(
            int driverId) {

        for (Driver driver : drivers) {

            if (
                    driver.getDriverId()
                    == driverId
            ) {

                return driver;
            }
        }

        return null;
    }


    /*
     * searchVehicle(
     * String location,
     * String vehicleType
     * ) : Vehicle[]
     */
    public Vehicle[] searchVehicle(
            String location,
            String vehicleType) {

        ArrayList<Vehicle> result =
                new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            boolean locationMatch =
                    vehicle.isAvailableAt(
                            location
                    );

            boolean typeMatch =
                    vehicleType == null
                    || vehicleType.equalsIgnoreCase("All")
                    || vehicle.getVehicleType()
                    .equalsIgnoreCase(vehicleType);

            if (
                    locationMatch
                    && typeMatch
            ) {

                result.add(vehicle);
            }
        }

        return result.toArray(
                new Vehicle[0]
        );
    }


    public Vehicle[] searchAvailableVehicles(
            String location) {

        return searchVehicle(
                location,
                "All"
        );
    }


    public Vehicle[] searchAvailableCars(
            String location) {

        return searchVehicle(
                location,
                "Car"
        );
    }


    public Vehicle[] searchAvailableBikes(
            String location) {

        return searchVehicle(
                location,
                "Bike"
        );
    }


    public Vehicle[] searchAvailableAutos(
            String location) {

        return searchVehicle(
                location,
                "Auto"
        );
    }


    /*
     * findAvailableVehicle(...)
     * : Vehicle
     */
    public Vehicle findAvailableVehicle(
            String location,
            String vehicleType) {

        Vehicle[] result =
                searchVehicle(
                        location,
                        vehicleType
                );

        if (result.length > 0) {
            return result[0];
        }

        return null;
    }


    /*
     * findAvailableDriver(...)
     * : Driver
     */
    public Driver findAvailableDriver(
            String location) {

        for (Driver driver : drivers) {

            if (
                    driver.isAvailable()
                    && driver.isAtLocation(location)
                    && driver.hasVehicle()
            ) {

                return driver;
            }
        }

        return null;
    }


    /*
     * bookRide(...) : Ride
     */
    public Ride bookRide(
            Customer customer,
            Vehicle vehicle,
            Driver driver,
            String pickup,
            String destination,
            double distance) {

        if (
                customer == null
                || vehicle == null
                || driver == null
        ) {

            return null;
        }

        if (
                pickup == null
                || destination == null
                || pickup.isEmpty()
                || destination.isEmpty()
                || distance <= 0
        ) {

            return null;
        }

        if (!vehicle.isAvailable()) {

            System.out.println(
                    "Vehicle is unavailable."
            );

            return null;
        }

        if (!driver.isAvailable()) {

            System.out.println(
                    "Driver is unavailable."
            );

            return null;
        }

        if (driver.getVehicle() != vehicle) {

            System.out.println(
                    "Driver is not associated with selected vehicle."
            );

            return null;
        }

        Ride ride =
                new Ride(
                        nextRideId++,
                        customer,
                        vehicle,
                        driver,
                        pickup,
                        destination,
                        distance
                );

        customer.addRide(ride);

        System.out.println(
                "Ride ID "
                + ride.getRideId()
                + " booked successfully."
        );

        return ride;
    }


    public int getVehicleCount() {

        return vehicles.size();
    }


    public int getDriverCount() {

        return drivers.size();
    }


    public int getAvailableVehicleCount() {

        int count = 0;

        for (Vehicle vehicle : vehicles) {

            if (vehicle.isAvailable()) {
                count++;
            }
        }

        return count;
    }


    public int getAvailableDriverCount() {

        int count = 0;

        for (Driver driver : drivers) {

            if (driver.isAvailable()) {
                count++;
            }
        }

        return count;
    }


    public Vehicle[] findVehiclesByType(
            String vehicleType) {

        ArrayList<Vehicle> result =
                new ArrayList<>();

        if (vehicleType == null) {
            return new Vehicle[0];
        }

        for (Vehicle vehicle : vehicles) {

            if (
                    vehicle.getVehicleType()
                    .equalsIgnoreCase(
                            vehicleType
                    )
            ) {

                result.add(vehicle);
            }
        }

        return result.toArray(
                new Vehicle[0]
        );
    }


    public boolean updateVehicleLocation(
            String vehicleNumber,
            String location) {

        Vehicle vehicle =
                findVehicle(vehicleNumber);

        if (vehicle == null) {
            return false;
        }

        vehicle.updateLocation(location);

        return true;
    }


    public boolean updateDriverLocation(
            int driverId,
            String location) {

        Driver driver =
                findDriver(driverId);

        if (driver == null) {
            return false;
        }

        driver.updateLocation(location);

        return true;
    }


    public void displayAvailableVehicles(
            String location) {

        Vehicle[] result =
                searchAvailableVehicles(
                        location
                );

        System.out.println(
                "\nAvailable vehicles at "
                + location
                + ":"
        );

        if (result.length == 0) {

            System.out.println(
                    "No vehicles available."
            );

            return;
        }

        for (Vehicle vehicle : result) {
            vehicle.displayVehicleDetails();
        }
    }


    public void displayAllVehicles() {

        System.out.println(
                "\n========== ALL VEHICLES =========="
        );

        if (vehicles.isEmpty()) {

            System.out.println(
                    "No vehicles registered."
            );

            return;
        }

        for (Vehicle vehicle : vehicles) {
            vehicle.displayVehicleDetails();
        }
    }


    public void displayAllDrivers() {

        System.out.println(
                "\n========== ALL DRIVERS =========="
        );

        if (drivers.isEmpty()) {

            System.out.println(
                    "No drivers registered."
            );

            return;
        }

        for (Driver driver : drivers) {
            driver.displayDriverDetails();
        }
    }
}


/*
 * MAIN CLASS
 *
 * File name: GoRide.java
 */
public class GoRide {

    public static void main(String[] args) {


        System.out.println(
                "=========================================="
        );

        System.out.println(
                "          GORIDE CAB BOOKING SYSTEM"
        );

        System.out.println(
                "=========================================="
        );


        /*
         * 1. Create Rahul
         */

        Customer rahul =
                new Customer(
                        501,
                        "Rahul",
                        "9876543210"
                );


        /*
         * 2. Create GoRide system
         */

        GoRideSystem system =
                new GoRideSystem();


        /*
         * 3. Create multiple vehicles
         */

        Car car1 =
                new Car(
                        "TS09AB1234",
                        "Honda City",
                        "Ameerpet",
                        20,
                        5,
                        true
                );


        Car car2 =
                new Car(
                        "TS09CD5678",
                        "Hyundai Verna",
                        "Ameerpet",
                        20,
                        5,
                        true
                );


        Bike bike1 =
                new Bike(
                        "TS10EF1111",
                        "Honda Activa",
                        "Ameerpet",
                        10,
                        true
                );


        Bike bike2 =
                new Bike(
                        "TS10GH2222",
                        "TVS Jupiter",
                        "Ameerpet",
                        10,
                        true
                );


        Auto auto1 =
                new Auto(
                        "TS11IJ3333",
                        "Bajaj Auto",
                        "Ameerpet",
                        15,
                        3
                );


        /*
         * 4. Register vehicles
         */

        system.registerVehicle(car1);
        system.registerVehicle(car2);
        system.registerVehicle(bike1);
        system.registerVehicle(bike2);
        system.registerVehicle(auto1);


        /*
         * 5. Create drivers
         */

        Driver ramesh =
                new Driver(
                        301,
                        "Ramesh",
                        "9000000001",
                        4.7,
                        "Ameerpet"
                );


        Driver suresh =
                new Driver(
                        302,
                        "Suresh",
                        "9000000002",
                        4.5,
                        "Ameerpet"
                );


        Driver anil =
                new Driver(
                        303,
                        "Anil",
                        "9000000003",
                        4.6,
                        "Ameerpet"
                );


        /*
         * 6. Register drivers
         */

        system.registerDriver(ramesh);
        system.registerDriver(suresh);
        system.registerDriver(anil);


        /*
         * 7. Associate drivers with vehicles
         */

        ramesh.associateVehicle(car1);
        suresh.associateVehicle(car2);
        anil.associateVehicle(bike1);


        /*
         * 8. Display customer details
         */

        rahul.displayCustomerDetails();


        /*
         * 9. Search all vehicles at Ameerpet
         */

        System.out.println(
                "\n========== AVAILABLE VEHICLES AT AMEERPET =========="
        );

        Vehicle[] availableVehicles =
                system.searchAvailableVehicles(
                        "Ameerpet"
                );

        for (Vehicle vehicle : availableVehicles) {
            vehicle.displayVehicleDetails();
        }


        /*
         * 10. Search specifically for cars
         */

        System.out.println(
                "\n========== AVAILABLE CARS =========="
        );

        Vehicle[] availableCars =
                system.searchAvailableCars(
                        "Ameerpet"
                );

        for (Vehicle vehicle : availableCars) {
            vehicle.displayVehicleDetails();
        }


        /*
         * 11. Rahul selects car1
         */

        Vehicle selectedCar = car1;

        System.out.println(
                "\nRahul selected: "
                + selectedCar.getVehicleSummary()
        );


        /*
         * 12. Create ride
         */

        Ride ride1 =
                rahul.bookRide(
                        selectedCar,
                        "Ameerpet",
                        "Hitech City",
                        12,
                        ramesh,
                        system
                );


        /*
         * 13. Assign Ramesh
         */

        if (ride1 != null) {
            ride1.assignDriver(ramesh);
        }


        /*
         * 14. Ramesh accepts ride
         */

        if (ride1 != null) {
            ramesh.acceptRide(ride1);
        }


        /*
         * 15. Verify unavailable
         */

        System.out.println(
                "\nVehicle available: "
                + selectedCar.isAvailable()
        );

        System.out.println(
                "Driver available: "
                + ramesh.isAvailable()
        );


        /*
         * 16. Start ride
         */

        if (ride1 != null) {
            ramesh.startRide(ride1);
        }


        /*
         * 17. Update driver's location
         */

        ramesh.updateLocation(
                "Punjagutta"
        );

        ramesh.updateLocation(
                "Madhapur"
        );


        System.out.println(
                "\nDriver current location: "
                + ramesh.getCurrentLocation()
        );


        /*
         * 18. Calculate fare
         */

        if (ride1 != null) {

            double fare =
                    ride1.calculateFare();

            System.out.println(
                    "\nFare for 12 km: ₹"
                    + fare
            );
        }


        /*
         * 19. Complete ride
         */

        ramesh.updateLocation(
                "Hitech City"
        );

        if (ride1 != null) {
            ramesh.completeRide(ride1);
        }


        /*
         * 20. Verify availability
         */

        System.out.println(
                "\nAfter completion:"
        );

        System.out.println(
                "Vehicle available: "
                + selectedCar.isAvailable()
        );

        System.out.println(
                "Driver available: "
                + ramesh.isAvailable()
        );


        /*
         * 21. Create payment
         */

        Payment payment = null;

        if (ride1 != null) {

            payment =
                    ride1.createPayment(
                            7001,
                            "UPI"
                    );
        }


        /*
         * 22. Make payment
         */

        System.out.println(
                "\n========== PAYMENT =========="
        );

        if (payment != null) {

            payment.displayPaymentDetails();

            boolean paymentSuccessful =
                    payment.makePayment(240);

            System.out.println(
                    "Payment successful: "
                    + paymentSuccessful
            );

            payment.displayPaymentDetails();
        }


        /*
         * 23. Rahul rates Ramesh
         */

        System.out.println(
                "\n========== DRIVER RATING =========="
        );

        boolean ratingAccepted =
                rahul.rateDriver(
                        ramesh,
                        5
                );

        System.out.println(
                "Rating accepted: "
                + ratingAccepted
        );

        System.out.println(
                "Ramesh new rating: "
                + ramesh.getRating()
        );


        /*
         * 24. Display ride history
         */

        rahul.displayRideHistory();


        /*
         * 25. Create second ride
         */

        System.out.println(
                "\n========== SECOND RIDE =========="
        );

        Ride ride2 =
                rahul.bookRide(
                        car1,
                        "Ameerpet",
                        "Kukatpally",
                        8,
                        ramesh,
                        system
                );


        /*
         * 26. Assign driver
         */

        if (ride2 != null) {
            ride2.assignDriver(ramesh);
        }


        /*
         * 27. Accept ride
         */

        if (ride2 != null) {
            ramesh.acceptRide(ride2);
        }


        /*
         * 28. Cancel before starting
         */

        if (ride2 != null) {

            boolean cancelled =
                    ride2.cancelRide();

            System.out.println(
                    "Cancellation successful: "
                    + cancelled
            );
        }


        /*
         * 29. Verify availability
         */

        System.out.println(
                "Vehicle available after cancellation: "
                + car1.isAvailable()
        );

        System.out.println(
                "Driver available after cancellation: "
                + ramesh.isAvailable()
        );


        /*
         * 30. Test final safety verification
         */

        System.out.println(
                "\n========== SAFETY VERIFICATION =========="
        );

        car1.safetyVerification();
        bike1.safetyVerification();
        auto1.safetyVerification();


        /*
         * 31. Payment Security Configuration
         */

        System.out.println(
                "\n========== PAYMENT SECURITY =========="
        );

        PaymentSecurityConfiguration security =
                new PaymentSecurityConfiguration(
                        "GoRidePay",
                        "GORIDE123",
                        "Two-Factor",
                        60
                );

        security.displayConfiguration();

        System.out.println(
                "Secure Configuration: "
                + security.isSecure()
        );


        /*
         * 32. Polymorphism
         */

        System.out.println(
                "\n========== POLYMORPHISM =========="
        );

        Vehicle[] vehicles = {

                car1,
                car2,
                bike1,
                bike2,
                auto1
        };

        for (Vehicle vehicle : vehicles) {

            vehicle.displayVehicleDetails();

            System.out.println(
                    "Fare for 10 km: ₹"
                    + vehicle.calculateFare(10)
            );
        }


        /*
         * 33. Fleet statistics
         */

        System.out.println(
                "\n========== FLEET STATISTICS =========="
        );

        System.out.println(
                "Total Vehicles: "
                + system.getVehicleCount()
        );

        System.out.println(
                "Available Vehicles: "
                + system.getAvailableVehicleCount()
        );

        System.out.println(
                "Total Drivers: "
                + system.getDriverCount()
        );

        System.out.println(
                "Available Drivers: "
                + system.getAvailableDriverCount()
        );


        /*
         * 34. Customer statistics
         */

        System.out.println(
                "\n========== CUSTOMER STATISTICS =========="
        );

        System.out.println(
                "Total Rides: "
                + rahul.getTotalRides()
        );

        System.out.println(
                "Completed Rides: "
                + rahul.getCompletedRides()
        );

        System.out.println(
                "Cancelled Rides: "
                + rahul.getCancelledRides()
        );

        System.out.println(
                "Total Fare Paid: ₹"
                + rahul.getTotalFarePaid()
        );


        /*
         * 35. Display all vehicles
         */

        system.displayAllVehicles();


        /*
         * 36. Display all drivers
         */

        system.displayAllDrivers();


        /*
         * 37. Final ride history
         */

        rahul.displayRideHistory();


        System.out.println(
                "\n=========================================="
        );

        System.out.println(
                "          GORIDE PROGRAM ENDED"
        );

        System.out.println(
                "=========================================="
        );
    }
}
