package SharedBathroomStall;

// PersonThread class to represent each user as a thread
public class PersonThread implements Runnable {
    private final FloorBathRoom bathroom;
    private final String userName;

    // Parameterized Constructor to set the initial variable values
    public PersonThread(FloorBathRoom bathroom, String userName) {
        this.bathroom = bathroom;
        this.userName = userName;
    }

    // Thread should use the Bathroom is the main functionality to be done
    @Override
    public void run() {
        bathroom.useBathroom(userName);
    }
}