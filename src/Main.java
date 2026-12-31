import service.*;
import storage.FileStorage;
import ui.ConsoleMenu;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FileStorage storage=new FileStorage();
        AuthService auth=new AuthService();
        Scanner scanner=new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("       LIFE LINK ADMIN LOGIN");
        System.out.println("====================================");
        System.out.print("Username: "); String username=scanner.nextLine().trim();
        System.out.print("Password: "); String password=scanner.nextLine().trim();
        if(!auth.login(username,password)) { System.out.println("Invalid login. Access denied."); return; }
        System.out.println("Login successful. Welcome, Administrator!");
        InventoryService inventory=new InventoryService(storage);
        DonorService donors=new DonorService(storage);
        RequestService requests=new RequestService(storage,inventory);
        new ConsoleMenu(donors,inventory,requests,scanner).start();
    }
}
