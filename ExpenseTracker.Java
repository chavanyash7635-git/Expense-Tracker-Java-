import java.util.*;

public class ExpenseTracker {
    static class Expense {
        String title, category, date;
        double amount;
        Expense(String t, double a, String c, String d) {
            title = t; amount = a; category = c; date = d;
        }
        public String toString() {
            return title + " | Rs." + amount + " | " + category + " | " + date;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> list = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n1.Add 2.View 3.Total 4.Delete 5.Search 6.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt(); sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Title: "); String t = sc.nextLine();
                    System.out.print("Amount: "); double a = sc.nextDouble(); sc.nextLine();
                    System.out.print("Category: "); String c = sc.nextLine();
                    System.out.print("Date (dd/mm/yyyy): "); String d = sc.nextLine();
                    list.add(new Expense(t, a, c, d));
                    System.out.println("Expense Added!");
                    break;
                case 2:
                    if (list.isEmpty()) System.out.println("No expenses");
                    for (int i = 0; i < list.size(); i++)
                        System.out.println((i+1) + ". " + list.get(i));
                    break;
                case 3:
                    double total = 0;
                    for (Expense e : list) total += e.amount;
                    System.out.println("Total Expense: Rs." + total);
                    break;
                case 4:
                    System.out.print("Enter number to delete: ");
                    int n = sc.nextInt();
                    if (n >= 1 && n <= list.size()) {
                        list.remove(n-1);
                        System.out.println("Deleted!");
                    } else System.out.println("Invalid number");
                    break;
                case 5:
                    System.out.print("Enter category: "); String s = sc.nextLine();
                    for (Expense e : list)
                        if (e.category.equalsIgnoreCase(s)) System.out.println(e);
                    break;
                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while (choice != 6);
        sc.close();
    }
}
