public interface IMovieTickets {

    // Method to calculate total movie sales from an array of ticket numbers
    int TotalMovieSales(int[] movieTicketSales);

    // Method to find the top movie based on sales
    String TopMovie(String[] movies, int[] totalSales);

}
