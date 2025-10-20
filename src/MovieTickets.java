public class MovieTickets implements IMovieTickets {

    // Q.1.1 - Implementation using 2D arrays
    // Method to create and display a movie sales report
    public void generateMovieReport() {
        // Step 1: Declare and populate arrays

        // Movie names - single dimensional array
        String[] movies = {"Napoleon", "Oppenheimer"};

        // Ticket sales - two dimensional array [rows][columns]
        // rows = movies, columns = months
        int[][] ticketSales = {
                {3000, 1500, 1700},  // Napoleon sales for Jan, Feb, Mar
                {3500, 1200, 1600}   // Oppenheimer sales for Jan, Feb, Mar
        };

        // Array for Month names
        String[] months = {"JAN", "FEB", "MAR"};

        // Step 2: Display the report header
        System.out.println("Movie Ticket Sales Report - 2024");
        System.out.println();

        // Step 3: Display the table header (month names)
        System.out.print("            "); // Space for movie names column
        for (String month : months) {
            System.out.print(month + "    ");
        }
        System.out.println();

        // Step 4: Display movie data and calculate totals
        int[] totalSalesPerMovie = new int[movies.length];

        for (int i = 0; i < movies.length; i++) {
            System.out.print(movies[i] + "   ");

            // Display monthly sales and calculate total
            for (int j = 0; j < months.length; j++) {
                System.out.print(ticketSales[i][j] + "    ");
                totalSalesPerMovie[i] += ticketSales[i][j];
            }
            System.out.println();
        }

        System.out.println();

        // Step 5: Display total sales for each movie
        for (int i = 0; i < movies.length; i++) {
            System.out.println("Total movie tickets sales for " + movies[i] + ": " + totalSalesPerMovie[i]);
        }

        // Step 6: Find and display top performing movie
        String topMovie = TopMovie(movies, totalSalesPerMovie);
        System.out.println("\nTop performing movie: " + topMovie);
    }

    // Interface method implementation
    @Override
    public int TotalMovieSales(int[] movieTicketsSales) {
        int total = 0;
        for (int sales : movieTicketsSales) {
            total += sales;
        }
        return total;
    }

    // Interface method implementation
    @Override
    public String TopMovie(String[] movies, int[] totalSales) {
        if (totalSales.length == 0) return "No movies";

        int maxIndex = 0;
        for (int i = 1; i < totalSales.length; i++) {
            if (totalSales[i] > totalSales[maxIndex]) {
                maxIndex = i;
            }
        }
        return movies[maxIndex];
    }
}

