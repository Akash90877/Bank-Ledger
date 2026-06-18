package org.bank;
import java.sql.SQLException;
import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) throws SQLException {
        Scanner nexus = new Scanner(System.in);
        CustomerDAO dao = new CustomerDAO();
        while (true) {
            System.out.println("\n1.Create/Add Account 2.Deposit 3.Withdraw 4.Check Balance 5.Delete 6.Exit");
            int choice = nexus.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter AccNo:");
                    int id = nexus.nextInt(); nexus.nextLine();
                    System.out.println("Enter Name:");
                    String name = nexus.nextLine();
                    System.out.println("Enter Address:");
                    String address = nexus.nextLine();
                    System.out.println("Enter Pincode:");
                    int pincode = nexus.nextInt(); nexus.nextLine();
                    System.out.println("Enter Phone:");
                    String phone = nexus.nextLine();
                    System.out.println("Enter Deposit:");
                    double deposit = nexus.nextDouble();
                    Customer c = new Customer(id, name, address, pincode, phone, deposit);
                    dao.insert(c);
                    break;
                    case 2:
                        System.out.println("Enter AccNo:");
                        int did = nexus.nextInt();
                        System.out.println("Enter deposit amount:");
                        double damt = nexus.nextDouble();
                        dao.deposit(did, damt);
                        break;
                    case 3:
                        System.out.println("Enter AccNo:");
                        int wid = nexus.nextInt();
                        System.out.println("Enter withdraw amount:");
                        double wamt = nexus.nextDouble();
                        dao.withdraw(wid, wamt);
                        break;

                    case 4:
                        System.out.println("Enter AccNo:");
                        int cid = nexus.nextInt();
                        dao.checkBalance(cid);
                        break;

                    case 5:
                        System.out.println("Enter AccNo you want to delete:");
                        dao.delete(nexus.nextInt());
                        break;

                    case 6:
                        System.exit(0);
                            }
                        }
                    }
                }
