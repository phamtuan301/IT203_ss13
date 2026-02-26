import java.util.ArrayList;
import java.util.Scanner;

interface IManager<T> {
    void add(T item);
    void update(T item);
    void delete(int id);
    void displayAll();
}

class Category {
    private int id;
    private String name;
    private String description;
    public Category() {}
    public Category(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void displayData() {
        System.out.println("ID: " + id +
                " | Name: " + name +
                " | Description: " + description);
    }
}

class Book {
    private int id;
    private String title;
    private String author;
    private int categoryId;
    public Book() {}
    public Book(int id, String title, String author, int categoryId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.categoryId = categoryId;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void displayData() {
        System.out.println("ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Category ID: " + categoryId);
    }
}

class CategoryManager implements IManager<Category> {

    private ArrayList<Category> categories = new ArrayList<>();

    @Override
    public void add(Category item) {
        categories.add(item);
        System.out.println("Thêm danh mục thành công!");
    }

    @Override
    public void update(Category item) {

        boolean found = false;

        for (Category c : categories) {
            if (c.getId() == item.getId()) {

                c.setName(item.getName());
                c.setDescription(item.getDescription());

                found = true;
                System.out.println("Cập nhật thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy ID!");
        }
    }

    @Override
    public void delete(int id) {

        Category found = null;

        for (Category c : categories) {
            if (c.getId() == id) {
                found = c;
                break;
            }
        }

        if (found != null) {
            categories.remove(found);
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy ID!");
        }
    }

    @Override
    public void displayAll() {

        if (categories.isEmpty()) {
            System.out.println("Danh sách danh mục trống!");
            return;
        }

        System.out.println("===== DANH SÁCH DANH MỤC =====");

        for (Category c : categories) {
            c.displayData();
        }
    }
}

class BookManager implements IManager<Book> {

    private ArrayList<Book> books = new ArrayList<>();

    @Override
    public void add(Book item) {

        books.add(item);

        System.out.println("Thêm sách thành công!");
    }

    @Override
    public void update(Book item) {

        boolean found = false;

        for (Book b : books) {

            if (b.getId() == item.getId()) {

                b.setTitle(item.getTitle());
                b.setAuthor(item.getAuthor());
                b.setCategoryId(item.getCategoryId());

                found = true;

                System.out.println("Cập nhật thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy ID!");
        }
    }

    @Override
    public void delete(int id) {

        Book found = null;

        for (Book b : books) {

            if (b.getId() == id) {
                found = b;
                break;
            }
        }

        if (found != null) {

            books.remove(found);

            System.out.println("Xóa thành công!");
        }
        else {
            System.out.println("Không tìm thấy ID!");
        }
    }

    @Override
    public void displayAll() {

        if (books.isEmpty()) {

            System.out.println("Danh sách sách trống!");
            return;
        }

        System.out.println("===== DANH SÁCH SÁCH =====");

        for (Book b : books) {
            b.displayData();
        }
    }
}

public class btth {

    static Scanner sc = new Scanner(System.in);

    static IManager<Category> categoryManager = new CategoryManager();
    static IManager<Book> bookManager = new BookManager();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========= MENU CHÍNH =========");

            System.out.println("1. Quản lý danh mục");
            System.out.println("2. Quản lý sách");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    categoryMenu();
                    break;

                case 2:
                    bookMenu();
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

    }

    static void categoryMenu() {

        int choice;

        do {

            System.out.println("\n----- QUẢN LÝ DANH MỤC -----");

            System.out.println("1. Thêm danh mục");
            System.out.println("2. Sửa danh mục");
            System.out.println("3. Xóa danh mục");
            System.out.println("4. Hiển thị danh mục");
            System.out.println("0. Quay lại");

            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Nhập ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập mô tả: ");
                    String des = sc.nextLine();

                    categoryManager.add(new Category(id, name, des));

                    break;

                case 2:

                    System.out.print("Nhập ID sửa: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Tên mới: ");
                    name = sc.nextLine();

                    System.out.print("Mô tả mới: ");
                    des = sc.nextLine();

                    categoryManager.update(new Category(id, name, des));

                    break;

                case 3:

                    System.out.print("Nhập ID xóa: ");
                    id = sc.nextInt();

                    categoryManager.delete(id);

                    break;

                case 4:

                    categoryManager.displayAll();

                    break;
            }

        } while (choice != 0);
    }

    /*
        BOOK MENU
    */
    static void bookMenu() {

        int choice;

        do {

            System.out.println("\n----- QUẢN LÝ SÁCH -----");

            System.out.println("1. Thêm sách");
            System.out.println("2. Sửa sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Hiển thị sách");
            System.out.println("0. Quay lại");

            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("Danh mục hiện có:");
                    categoryManager.displayAll();

                    System.out.print("Nhập ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nhập title: ");
                    String title = sc.nextLine();

                    System.out.print("Nhập author: ");
                    String author = sc.nextLine();

                    System.out.print("Nhập categoryId: ");
                    int categoryId = sc.nextInt();

                    bookManager.add(new Book(id, title, author, categoryId));

                    break;

                case 2:

                    System.out.print("Nhập ID sửa: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title mới: ");
                    title = sc.nextLine();

                    System.out.print("Author mới: ");
                    author = sc.nextLine();

                    System.out.print("CategoryId mới: ");
                    categoryId = sc.nextInt();

                    bookManager.update(new Book(id, title, author, categoryId));

                    break;

                case 3:

                    System.out.print("Nhập ID xóa: ");
                    id = sc.nextInt();

                    bookManager.delete(id);

                    break;

                case 4:

                    bookManager.displayAll();

                    break;
            }

        } while (choice != 0);
    }
}