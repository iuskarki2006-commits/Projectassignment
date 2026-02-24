package utils;

import accounts.Account;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "accounts.dat";

    public static void saveAccounts(ArrayList<Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Account> loadAccounts() {
        ArrayList<Account> accounts = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (ArrayList<Account>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No existing data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
        return accounts;
    }
}