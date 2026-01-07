public class SolidRectangle {
    public static void main(String[] args) {
        int rows = 4;    // Height of the rectangle
        int columns = 10; // Width of the rectangle

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {
            // Inner loop for columns
            for (int j = 1; j <= columns; j++) {
                System.out.print("*");
            }
            // Move to the next line after finishing a row
            System.out.println();
        }
    }
}
