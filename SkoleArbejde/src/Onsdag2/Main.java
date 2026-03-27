package Onsdag2;

    import java.io.File;
    import java.io.FileNotFoundException;
    import java.io.FileWriter;
    import java.io.IOException;
    import java.util.ArrayList;
    import java.util.Scanner;

    public class Main {

        static String header;
        static Scanner reader;
        static ArrayList<Guest> guestList = new ArrayList<>();
        static ArrayList<Services> serviceList = new ArrayList<>();

        public static void main(String[] args) {
            File service = new File("data/services.csv");
            File rentals = new File("data/guestrental.csv");

            try {
                reader = new Scanner(service);
                header = reader.nextLine();

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split(",");

                    String name = data[0].trim();
                    int price = Integer.parseInt(data[1].trim());

                    Services serviceName = new Services(name, price);
                    serviceList.add(serviceName);
                }

            } catch (FileNotFoundException e) {
                System.out.println("File not found");
            }


            try {
                reader = new Scanner(rentals);
                header = reader.nextLine();

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split(",");

                    String name = data[0].trim();
                    int pbService = Integer.parseInt(data[1].trim());
                    int bfService = Integer.parseInt(data[2].trim());

                    Guest guest = new Guest(name, pbService, bfService);
                    guestList.add(guest);

                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found");
            }

            printServiceList();
            printGuestRentalList();
            printTotalPrice();
            saveGuest();

        }

        public static void printServiceList() {
            System.out.println("***** Pricelist *****");
            for (Services s : serviceList) {
                System.out.println(s);
            }
            System.out.println();
        }

        public static void printGuestRentalList() {
            System.out.println("***** Guestlist *****");
            for (Guest g : guestList) {
                System.out.println(g);
            }
            System.out.println();
        }

        public static void saveGuest() {
            try {
                FileWriter writer = new FileWriter("data/guestrental.csv");
                    writer.write(header + "\n");
                    for(Guest g : guestList){
                        writer.write(g.getName() + ", " + g.getPbCount() +  ", " + g.getBfCount() + "\n");
                    }
                    writer.close();
            } catch (IOException e) {
                System.out.println("Vi fik ikke skrevet til filen");
            }
        }

        public static void printTotalPrice(){
            System.out.println("***** Total Price *****");
            for(Guest g : guestList){
                int total = 0;
                for(Services s : serviceList){
                    total += s.getPrice();
                }
                System.out.println(g.getName() + " - Total price: " + ((g.getPbCount() + g.getBfCount()) * total) + " kr.");
            }
        }

        public static void addBfCount(String guestName, int extraPb, int extraBf){
            for(Guest g : guestList){ //Looper igennem alle gæster i listen


            }
        }
    }