import java.util.*;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<User> userList = new ArrayList<>();

    public static void main(String[] args){
        System.out.println("         wWWWw               wWWWw");
        System.out.println("   vVVVv (___) wWWWw         (___)  vVVVv");
        System.out.println("   (___)  ~Y~  (___)  vVVVv   ~Y~   (___)");
        System.out.println("    ~Y~   \\|    ~Y~   (___)    |/    ~Y~");
        System.out.println("    \\|   \\ |/   \\| /  \\~Y~/   \\|    \\ |/");
        System.out.println("   \\\\|// \\\\|// \\\\|/// \\\\|//  \\\\|// \\\\\\|///");
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("✿ ❀ ✾ ❁ Welcome to Isabella's garden ❁ ✾ ❀ ✿");

        boolean open = true;
        while (open) {
            System.out.println("\n✿ Are you (1) Admin or (2) Customer? Or (0) to leave the garden.");
            String firstOp = ask("Write your answer: ");
            switch (firstOp) {
                case "1" -> adminMenu();
                case "2" -> customerFlow();
                case "0" -> { open = false; System.out.println("✾ Thanks for visiting Isabella's garden. Come back soon! :)"); }
                default  -> System.out.println("Please select a valid option: 1 for admin, 2 for customer, 0 to leave.");
            }
        }
    }

    // small input helpers

    static String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    static int readInt(String prompt) {
        Integer value = null;
        while (value == null) {
            String line = ask(prompt);
            try {
                value = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please type a valid number, dear.");
            }
        }
        return value;
    }

    static boolean askYesNo(String prompt) {
        String s = ask(prompt).toLowerCase();
        while (!s.startsWith("y") && !s.startsWith("n")) {
            System.out.println("Please answer yes or no.");
            s = ask(prompt).toLowerCase();
        }
        return s.startsWith("y");
    }

    // customer entry: new vs returning

    static void customerFlow() {
        System.out.println("\nAre you new to our garden?\n (1) Yes, I'm new\n (2) No, I'm a returning client");
        String secOp = ask("Write your answer: ");
        if (secOp.equals("1")) {
            registerNewUser();
        } else if (secOp.equals("2")) {
            loginReturningUser();
        } else {
            System.out.println("Please select a valid option: 1 or 2.");
        }
    }

    static void registerNewUser() {
        String customerName = ask("It's lovely to meet a new member of our garden! Could you please give me your name? ");
        if (customerName.isEmpty()) {
            System.out.println("A gardener needs a name!");
        } else {
            User newUser = new User(customerName);
            userList.add(newUser);
            System.out.println("✿ Welcome " + customerName + "! You begin with " + newUser.points + " points to spend.");
            userMenu(newUser);
        }
    }

    static void loginReturningUser() {
        if (userList.isEmpty()) {
            System.out.println("We have no returning gardeners yet -- would you like to join us as a new member?");
        } else {
            String name = ask("Welcome back! What's your name? ");
            User match = findUserByName(name);
            if (match != null) {
                System.out.println("❀ Lovely to see you again, " + match.name + "!");
                userMenu(match);
            } else {
                System.out.println("We couldn't find a gardener named \"" + name + "\". Maybe join as a new member?");
            }
        }
    }

    static User findUserByName(String name) {
        User found = null;
        for (User u : userList) {
            if (u.name.equalsIgnoreCase(name)) {
                found = u;
            }
        }
        return found;
    }

    // main customer menu

    static void userMenu(User user) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n❀ ===== " + user.name + "'s Garden  |  Points: " + user.points + " ===== ❀");
            System.out.println("  1. Browse & buy plants");
            System.out.println("  2. Browse & buy pots");
            System.out.println("  3. Search for a plant");
            System.out.println("  4. View my plant inventory");
            System.out.println("  5. View my pot inventory");
            System.out.println("  6. See available (free) pots");
            System.out.println("  7. Assign a pot to a plant");
            System.out.println("  8. Unassign a pot");
            System.out.println("  9. Water a plant");
            System.out.println(" 10. Complete a plant's profile");
            System.out.println(" 11. Inventory summary");
            System.out.println("  0. Log out");
            String choice = ask("Choose an option: ");
            switch (choice) {
                case "1"  -> buyPlantsFlow(user);
                case "2"  -> buyPotsFlow(user);
                case "3"  -> searchPlantFlow(user);
                case "4"  -> viewPlantInventory(user);
                case "5"  -> viewPotInventory(user);
                case "6"  -> user.listFreePots();
                case "7"  -> assignPotFlow(user);
                case "8"  -> unassignPotFlow(user);
                case "9"  -> waterPlantFlow(user);
                case "10" -> completePlantFlow();
                case "11" -> user.displayInventorySummary();
                case "0"  -> { inMenu = false; System.out.println("✾ Happy gardening, " + user.name + "! See you soon. :)"); }
                default   -> System.out.println("That's not a valid option, sprout!");
            }
        }
    }

    // shopping

    static void buyPlantsFlow(User user) {
        System.out.println("\n✿ === Plant Shelf ===  (Your points: " + user.points + ")");
        List<Plant> plants = ShopCatalog.plants;
        for (int i = 0; i < plants.size(); i++) {
            Plant p = plants.get(i);
            System.out.println(" " + (i + 1) + ". " + p.getCommonName()
                    + " -- " + p.plantPrice + " pts  (in stock: " + p.inventory + ")");
        }
        int choice = readInt("Which plant would you like to adopt? (0 to cancel): ");
        if (choice >= 1 && choice <= plants.size()) {
            user.buyPlant(plants.get(choice - 1));
        } else if (choice != 0) {
            System.out.println("That's not on the shelf, dear.");
        }
    }

    static void buyPotsFlow(User user) {
        System.out.println("\n✾ === Pot Corner ===  (Your points: " + user.points + ")");
        List<Pot> pots = ShopCatalog.pots;
        for (int i = 0; i < pots.size(); i++) {
            Pot p = pots.get(i);
            System.out.println(" " + (i + 1) + ". " + p.potName + " (" + p.potColor + ")"
                    + " -- " + p.potPrice + " pts  (in stock: " + p.qnt + ")");
        }
        int choice = readInt("Which pot would you like? (0 to cancel): ");
        if (choice >= 1 && choice <= pots.size()) {
            user.buyPot(pots.get(choice - 1));
        } else if (choice != 0) {
            System.out.println("We don't carry that one.");
        }
    }

    static void searchPlantFlow(User user) {
        String q = ask("Search a plant by name: ").toLowerCase();
        List<Plant> matches = new ArrayList<>();
        for (Plant p : ShopCatalog.plants) {
            if (p.getCommonName().toLowerCase().contains(q)) matches.add(p);
        }
        if (matches.isEmpty()) {
            System.out.println("No plants matched \"" + q + "\". Try another name!");
        } else {
            for (int i = 0; i < matches.size(); i++) {
                Plant p = matches.get(i);
                System.out.println("\n" + (i + 1) + ") " + p.getCommonName()
                        + " -- " + p.plantPrice + " pts (in stock: " + p.inventory + ")");
                p.displayPlantInfo();
            }
            int choice = readInt("\nAdd one to your inventory? Enter its number (0 to skip): ");
            if (choice >= 1 && choice <= matches.size()) {
                user.buyPlant(matches.get(choice - 1));
            }
        }
    }

    // inventory views

    static void viewPlantInventory(User user) {
        List<Plant> inv = user.getPlantList();
        if (inv.isEmpty()) {
            System.out.println("Your plant shelf is empty -- go adopt a green friend!");
        } else {
            System.out.println("\n✿ === Your Plants === ✿");
            for (Plant p : inv) {
                String potInfo = (p.pot != null) ? " in " + p.pot.potName : " (no pot yet)";
                System.out.println(" - " + p.getCommonName() + " (id:" + p.id + ")" + potInfo);
            }
        }
    }

    static void viewPotInventory(User user) {
        Map<String, List<Pot>> pots = user.getPotList();
        if (pots.isEmpty()) {
            System.out.println("No pots yet -- the pot corner awaits!");
        } else {
            System.out.println("\n✾ === Your Pots === ✾");
            for (Map.Entry<String, List<Pot>> e : pots.entrySet()) {
                System.out.println(" " + e.getKey() + ":");
                for (Pot p : e.getValue()) {
                    System.out.println("    - id " + p.id + " -- " + p.potColor);
                }
            }
        }
    }

    // pots & plants pairing

    static Pot choosePotFromInventory(User user, String action) {
        List<Pot> all = new ArrayList<>();
        for (List<Pot> list : user.getPotList().values()) all.addAll(list);
        Pot chosen = null;
        if (all.isEmpty()) {
            System.out.println("You have no pots yet -- visit the pot corner!");
        } else {
            System.out.println("\nYour pots:");
            for (int i = 0; i < all.size(); i++) {
                Pot p = all.get(i);
                System.out.println(" " + (i + 1) + ". " + p.potName + " (id:" + p.id + ", " + p.potColor + ")");
            }
            int c = readInt("Pick a pot to " + action + " (0 to cancel): ");
            if (c >= 1 && c <= all.size()) {
                chosen = all.get(c - 1);
            }
        }
        return chosen;
    }

    static Plant choosePlantFromInventory(User user) {
        List<Plant> plants = user.getPlantList();
        Plant chosen = null;
        if (plants.isEmpty()) {
            System.out.println("You have no plants yet -- adopt one first!");
        } else {
            System.out.println("\nYour plants:");
            for (int i = 0; i < plants.size(); i++) {
                Plant p = plants.get(i);
                System.out.println(" " + (i + 1) + ". " + p.getCommonName() + " (id:" + p.id + ")");
            }
            int c = readInt("Pick a plant (0 to cancel): ");
            if (c >= 1 && c <= plants.size()) {
                chosen = plants.get(c - 1);
            }
        }
        return chosen;
    }

    static void assignPotFlow(User user) {
        Pot pot = choosePotFromInventory(user, "assign");
        if (pot != null) {
            Plant plant = choosePlantFromInventory(user);
            if (plant != null) {
                user.assignPot(pot, plant);
            }
        }
    }

    static void unassignPotFlow(User user) {
        Pot pot = choosePotFromInventory(user, "unassign");
        if (pot != null) {
            user.unassignPot(pot);
        }
    }

    static void waterPlantFlow(User user) {
        Plant plant = choosePlantFromInventory(user);
        if (plant != null) {
            user.waterPlant(plant);
        }
    }

    // complete a plant's missing info

    static void completePlantFlow() {
        List<Plant> incomplete = new ArrayList<>();
        for (Plant p : ShopCatalog.plants) {
            if (p.scientificName == null) incomplete.add(p);
        }
        if (incomplete.isEmpty()) {
            System.out.println("Every plant's profile is complete -- you're a true botanist!");
        } else {
            System.out.println("\n❀ These plants are missing some details. Help us learn about them!");
            for (int i = 0; i < incomplete.size(); i++) {
                System.out.println(" " + (i + 1) + ". " + incomplete.get(i).getCommonName());
            }
            int choice = readInt("Which plant would you like to research? (0 to cancel): ");
            if (choice >= 1 && choice <= incomplete.size()) {
                researchPlant(incomplete.get(choice - 1));
            }
        }
    }

    static void researchPlant(Plant p) {
        System.out.println("\n✿ Time to dig into " + p.getCommonName()
                + "! Grab a botany book or your favorite plant app and fill in what you find.");
        String sci = ask("Scientific name (genus + species): ");
        boolean indoor = askYesNo("Is it an indoor plant? (yes/no): ");
        boolean toxic = askYesNo("Is it toxic to pets? (yes/no): ");
        int water = readInt("How many days per week should it be watered? (1-7): ");
        int light = readInt("Light level it needs (1-10): ");

        p.setPlantInfo(p.getCommonName(), sci, indoor, toxic, water, light);
        System.out.println("\n✦ Thank you, botanist! " + p.getCommonName() + "'s profile is now complete:");
        p.displayPlantInfo();
    }

    // admin panel

    static void adminMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n✱ ===== ADMIN PANEL ===== ✱");
            System.out.println("  1. View plant stock (how many of each is left)");
            System.out.println("  2. Set a plant's stock to a new amount");
            System.out.println("  3. Restock / add more of a plant");
            System.out.println("  4. View pot stock");
            System.out.println("  0. Back to main menu");
            String choice = ask("Choose an option: ");
            switch (choice) {
                case "1" -> viewPlantStock();
                case "2" -> modifyPlantStock();
                case "3" -> addPlantStock();
                case "4" -> viewPotStock();
                case "0" -> inMenu = false;
                default  -> System.out.println("Not a valid admin option.");
            }
        }
    }

    static void viewPlantStock() {
        System.out.println("\n✿ === Plant Stock === ✿");
        List<Plant> plants = ShopCatalog.plants;
        for (int i = 0; i < plants.size(); i++) {
            Plant p = plants.get(i);
            System.out.println(" " + (i + 1) + ". " + p.getCommonName() + " -- " + p.inventory + " left");
        }
    }

    static void modifyPlantStock() {
        viewPlantStock();
        int choice = readInt("Which plant's stock would you like to set? (0 to cancel): ");
        List<Plant> plants = ShopCatalog.plants;
        if (choice >= 1 && choice <= plants.size()) {
            Plant p = plants.get(choice - 1);
            int q = readInt("New stock quantity for " + p.getCommonName() + ": ");
            if (q < 0) {
                System.out.println("Stock can't be negative.");
            } else {
                p.inventory = q;
                System.out.println("✓ " + p.getCommonName() + " now has " + p.inventory + " in stock.");
            }
        }
    }

    static void addPlantStock() {
        viewPlantStock();
        int choice = readInt("Which plant would you like to restock? (0 to cancel): ");
        List<Plant> plants = ShopCatalog.plants;
        if (choice >= 1 && choice <= plants.size()) {
            Plant p = plants.get(choice - 1);
            int amount = readInt("How many would you like to add to " + p.getCommonName() + "? ");
            if (amount <= 0) {
                System.out.println("Add a positive amount.");
            } else {
                p.inventory += amount;
                System.out.println("✓ " + p.getCommonName() + " restocked -- now " + p.inventory + " in stock.");
            }
        }
    }

    static void viewPotStock() {
        System.out.println("\n✾ === Pot Stock === ✾");
        List<Pot> pots = ShopCatalog.pots;
        for (int i = 0; i < pots.size(); i++) {
            Pot p = pots.get(i);
            System.out.println(" " + (i + 1) + ". " + p.potName + " (" + p.potColor + ") -- " + p.qnt + " left");
        }
    }
}
