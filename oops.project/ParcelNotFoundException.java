/** User-defined exception used when a parcel ID does not exist. */
public class ParcelNotFoundException extends Exception {
    public ParcelNotFoundException(String message) {
        super(message);
    }
}
