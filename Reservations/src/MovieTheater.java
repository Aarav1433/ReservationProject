public class MovieTheater {
    private Reservation[][] seats = new  Reservation[4][10];

    public void printSeats() {
        System.out.println("--------------------");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null) {
                    System.out.printf("* ");
                }
                else System.out.printf("%s ","X");
            }
            System.out.println();
        }
    }

    public double getSeatPrice() {
        System.out.println("Seats taken: "+getSeatsReserved());
        return 19 + Math.pow(10, ((double) getSeatsReserved() /28));
    }

    public int getSeatsReserved() {
        int numSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] != null) {
                    numSeats++;
                }
            }
        }
        return numSeats;
    }

    public int getSeatsLeft() {
        return 40 - getSeatsReserved();
    }



    public void reserveSeat(int row, int col, Reservation reservation) {
        seats[row][col] = reservation;
    }
}


