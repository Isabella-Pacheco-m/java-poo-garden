import java.util.*;

// Shop pot catalog

class ShopPots {
    Pot terracottaA  = new Pot("Terracotta Classic", 15, "terracotta");
    Pot terracottaB  = new Pot("Terracotta Classic", 15, "terracotta");
    Pot terracottaC  = new Pot("Terracotta Classic", 15, "terracotta");

    Pot ceramicMint     = new Pot("Pastel Ceramic", 20, "mint");
    Pot ceramicBlush    = new Pot("Pastel Ceramic", 20, "blush pink");
    Pot ceramicLavender = new Pot("Pastel Ceramic", 20, "lavender");

    Pot bohoBasketA = new Pot("Boho Woven Basket", 18, "natural beige");
    Pot bohoBasketB = new Pot("Boho Woven Basket", 18, "natural beige");

    Pot matteBlack = new Pot("Modern Matte Pot", 28, "matte black");
    Pot matteWhite = new Pot("Modern Matte Pot", 28, "matte white");
    Pot matteSage  = new Pot("Modern Matte Pot", 28, "sage green");

    Pot glassGlobe = new Pot("Hanging Glass Globe", 35, "clear");
}

class ShopCatalog {
    public static final List<Plant> plants = new ArrayList<>(List.of(
            new Lavender(),
            new Sunflower(),
            new PeaceLily(),
            new AloeVera(),
            new AfricanViolet(),
            new RosemaryPlant(),
            new Orchid(),
            new Pothos(),
            new Cactus(),
            new Hydrangea(),
            new BostonFern()
    ));

    public static final List<Pot> pots = new ArrayList<>(List.of(
            new Pot("Terracotta Classic", 15, "terracotta"),
            new Pot("Pastel Ceramic", 20, "mint"),
            new Pot("Pastel Ceramic", 20, "blush pink"),
            new Pot("Pastel Ceramic", 20, "lavender"),
            new Pot("Boho Woven Basket", 18, "natural beige"),
            new Pot("Modern Matte Pot", 28, "matte black"),
            new Pot("Modern Matte Pot", 28, "matte white"),
            new Pot("Modern Matte Pot", 28, "sage green"),
            new Pot("Hanging Glass Globe", 35, "clear")
    ));
}
