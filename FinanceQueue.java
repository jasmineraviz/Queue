package project2;

import project.Finance;

import java.io.*;
import java.util.*;

class Request {
    String name;
    String contact;
    String position;
    String type;
    String urgency;
    String amount;
    String details;

    public Request (String name, String contact, String position, String type, String urgency, String amount, String details ) {
        this.name = name;
        this.contact = contact;
        this.position = position;
        this.type = type;
        this.urgency = urgency;
        this.amount = amount;
        this.details = details;
    }
        @Override
        public String toString() {
            return "Name: " + name + "\nContact: " + contact + "\nPosition: " + position +
                    "\nUrgency: " + urgency + "\nAmount: " + amount + "\nDetails: " + details + "\n";
        }
}

public class FinanceQueue {
    private static final String REQUESTS_FILE = "requestsQueue.txt";
    private static PriorityQueue<Request> priorityQueue;
    private static Queue<Request> regularQueue = new LinkedList<>() {
    };

    private static final Comparator<Request> Urgency = new Comparator<Request>() {
        @Override
        public int compare(Request r1, Request r2) {
            if (r1.urgency.equalsIgnoreCase("Urgent") && r2.urgency.equalsIgnoreCase("Medium")) {
                return -1;
            } else if (r1.urgency.equalsIgnoreCase("Urgent") && r2.urgency.equalsIgnoreCase("Non-Urgent")) {
                return -1;
            } else if (r1.urgency.equalsIgnoreCase("Medium") && r2.urgency.equalsIgnoreCase("Urgent")) {
                return 1;
            } else if (r1.urgency.equalsIgnoreCase("Medium") && r2.urgency.equalsIgnoreCase("Non-urgent")) {
                return -1;
            } else if (r1.urgency.equalsIgnoreCase("Non-Urgent") && r2.urgency.equalsIgnoreCase("Urgent")) {
                return 1;
            } else if (r1.urgency.equalsIgnoreCase("Non-Urgent") && r2.urgency.equalsIgnoreCase("Medium")) {
                return 1;
            } else {
                return 0;
            }
        }
    };

    public static void FinanceRequests() {
        priorityQueue = new PriorityQueue<>(Urgency);
    }

    public static void main(String[] args) {
        FinanceRequests();
        Scanner scanner = new Scanner(System.in);

        while(true) {
        System.out.println("Finance Queue\n1. Add a request\n2. Process requests\n3. View Request");
        String action = scanner.nextLine();

            switch (action) {
                case "1":
                    addRequest();
                    break;
                case "2":
                    processRequests();
                    break;
                case "3":
                    System.out.println("Viewing requests...");
                    viewRequests();
                    break;
                default:
                    System.out.println("Invalid input. Try again.");
            }
        }
    }

    private static void addRequest() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of Requester: ");
        String name = scanner.nextLine();
        System.out.println("Contact: ");
        String contact = scanner.nextLine();
        System.out.println("Position: ");
        String position = scanner.nextLine();
        System.out.println("Type of Request (Cash Advance, Payment, Employee Expenses: ");
        String type = scanner.nextLine();
        System.out.println("Type of Urgency (Urgent, Medium, Non-Urgent: ");
        String urgency = scanner.nextLine();
        System.out.println("Amount: ");
        String amount = scanner.nextLine();
        System.out.println("Request Details: ");
        String details = scanner.nextLine();

        Request newRequest = new Request(name, contact, position, type, urgency, amount, details);

        System.out.println("Submit: Yes or No");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            if (newRequest.urgency.equalsIgnoreCase("Urgent")) {
                priorityQueue.offer(newRequest);
            } else if (newRequest.urgency.equalsIgnoreCase("Medium") || newRequest.urgency.equalsIgnoreCase("Non-Urgent")) {
                regularQueue.offer(newRequest);
            }
            saveRequestToFile2(newRequest);
            System.out.println("Request added successfully!");
        }
    }

    private static void cashAdvanceRequests(PriorityQueue<Request> cashAdvanceQueue) {

    }

    private static void paymentRequest(PriorityQueue<Request> paymentQueue) {

    }

    private static void expensesRequests(PriorityQueue<Request> expensesQueue) {

    }

    private static void processRequests() {
        if (!priorityQueue.isEmpty() || !regularQueue.isEmpty()) {
            if (!priorityQueue.isEmpty()) {
                System.out.println("Processing urgent requests...");
                System.out.println(priorityQueue.poll());
            } else if (!regularQueue.isEmpty()) {
                System.out.println("Processing normal requests...");
                System.out.println(regularQueue.poll());
            }
        } else {
            System.out.println("\nNo request to process as of the moment.");
        }
    }

    private static void viewRequests() {
        List<Request> loadedRequests = loadingRequestsFromFile();
        for (Request requests : loadedRequests) {
            System.out.println(requests);
        }
    }

    private static void saveRequestToFile2(Request request) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REQUESTS_FILE, true))) {
            writer.write("Name of Requester: " + request.name);
            writer.newLine();
            writer.write("Contact: " + request.contact);
            writer.newLine();
            writer.write("Position: " + request.position);
            writer.newLine();
            writer.write("Type of Request: " + request.type);
            writer.newLine();
            writer.write("Type of Urgency: " + request.urgency);
            writer.newLine();
            writer.write("Amount: " + request.amount);
            writer.newLine();
            writer.write("Request Details: " + request.details);
            writer.newLine();
            writer.write("--------------------------------------------------------------------------------------");
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static java.util.List<Request> loadingRequestsFromFile() {
        List<Request> loadedRequests = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(REQUESTS_FILE))) {
            String line;
            String name = null;
            String contact = null;
            String position = null;
            String type = null;
            String urgency = null;
            String amount = null;
            String details = null;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Name of Requester: ")) {
                    name = line.substring("Name of Requester: ".length());
                } else if (line.startsWith("Contact: ")) {
                    contact = line.substring("Contact: ".length());
                } else if (line.startsWith("Position: ")) {
                    position = line.substring("Position: ".length());
                }else if (line.startsWith("Type of Request: ")) {
                    type = line.substring("Type of Request: ".length());
                } else if (line.startsWith("Type of Urgency: ")) {
                    urgency = line.substring("Type of Urgency: ".length());
                } else if (line.startsWith("Amount: ")) {
                    amount = line.substring("Amount: ".length());
                } else if (line.startsWith("Request Details: ")) {
                    details = line.substring("Request Details: ".length());
                }else if (line.startsWith("----")) {
                    if (name != null && contact != null && position != null && type != null && urgency != null && amount != null && details != null) {
                        loadedRequests.add(new Request(name, contact, position, type, urgency, amount, details));
                        name = contact = position = type = urgency = amount = details = null;
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return loadedRequests;
    }
}
