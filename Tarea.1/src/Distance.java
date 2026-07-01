public class Distance {
    int feet;
    float inches;
    Distance(int f, float i) {
        feet = f;
        inches = i;
    }
    Distance restar(Distance d2) {
        int newFeet = feet - d2.feet;
        float newInches = inches - d2.inches;

        if (newInches < 0) {
            newInches += 12;
            newFeet--;
        }
        return new Distance(newFeet, newInches);
    }
    void display() {
        System.out.println(feet + "' " + inches + "\"");
    }
    public static void main(String[] args) {
        Distance dist1 = new Distance(5, 10.5f);
        Distance dist2 = new Distance(3, 8.0f);
        Distance dist3 = dist1.restar(dist2);

        dist1.display();
        dist2.display();
        dist3.display();
    }
}