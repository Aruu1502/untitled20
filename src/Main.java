import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // TASK 1 - Library Management //

        System.out.println("=== TASK 1 ===");

        ArrayList<Book> books = new ArrayList<>();

        books.add(new EBook("Java Basics", "Smith"));
        books.add(new PrintedBook("OOP Guide", "Johnson"));

        for (Book b : books) {
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            b.getFormat();
            System.out.println();
        }

        // TASK 2 - Game Characters //

        System.out.println("=== TASK 2 ===");

        ArrayList<Character> characters = new ArrayList<>();

        characters.add(new Warrior());
        characters.add(new Mage());
        characters.add(new Archer());

        for (Character c : characters) {
            c.attack();
            c.defend();
            System.out.println();
        }


        // TASK 3 - Banking System //

        System.out.println("=== TASK 3 ===");

        Account savings = new SavingsAccount(100);
        Account checking = new CheckingAccount(100);

        savings.withdraw(150);  // не должно разрешить
        checking.withdraw(150); // уйдет в минус

        savings.printBalance();
        checking.printBalance();
    }
}

// TASK 1 Classes //

class Book {
    protected String title;
    protected String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void getFormat() {
        System.out.println("Generic book format");
    }
}

class EBook extends Book {

    public EBook(String title, String author) {
        super(title, author);
    }

    @Override
    public void getFormat() {
        System.out.println("Digital format");
    }
}

class PrintedBook extends Book {

    public PrintedBook(String title, String author) {
        super(title, author);
    }

    @Override
    public void getFormat() {
        System.out.println("Paper format");
    }
}

// TASK 2 Classes //

class Character {

    public void attack() {
        System.out.println("Character attacks");
    }

    public void defend() {
        System.out.println("Character defends");
    }
}

class Warrior extends Character {

    @Override
    public void attack() {
        System.out.println("Warrior swings sword");
    }
}

class Mage extends Character {

    @Override
    public void attack() {
        System.out.println("Mage casts fireball");
    }
}

class Archer extends Character {

    @Override
    public void attack() {
        System.out.println("Archer shoots arrow");
    }
}

// TASK 3 Classes //
class Account {

    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void printBalance() {
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Not enough money!");
        }
    }
}

class CheckingAccount extends Account {

    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount; // может уйти в минус
    }
}