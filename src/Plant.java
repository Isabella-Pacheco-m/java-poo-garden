abstract class Plant {
    String commonName;
    String scientificName;
    boolean isIndoorPlant;
    boolean isToxic;
    int wateringDaysPerWeek;
    int lightLevel;
    boolean isAlive = true;
    int inventory = 10;
    int plantPrice;
    Pot pot = null;
    int id;
    static int nextId = 0;

    public Plant( String plantName, Integer price ){
        id = nextId++;
        commonName = plantName;
        plantPrice = price;
    }

    public void setPlantInfo(
            String plantName,
            String plantScientificName,
            boolean isIndoor,
            boolean isToxicPlant,
            int wateringDays,
            int lightNeeded
    ){
        commonName = plantName;
        scientificName = plantScientificName;
        isIndoorPlant = isIndoor;
        isToxic = isToxicPlant;
        setWateringDaysPerWeek(wateringDays);
        lightLevel = lightNeeded;
    }

    public void setPot( Pot pot ){
        this.pot = pot;
        System.out.println(commonName + " now has a new pot " + pot.potName);
    }

    public void setPlantPrice( Integer price ){
        plantPrice = price;
    }

    public void setScientificName( String plantScientificName ){
        scientificName = plantScientificName;
    }

    public void setIndoorPlant( boolean isIndoor ){
        isIndoorPlant = isIndoor;
    }

    public void setIsToxic( boolean isToxicPlant ){
        isToxic = isToxicPlant;
    }

    public void setWateringDaysPerWeek( int wateringDays ){
        if ( wateringDays < 8 ){
            wateringDaysPerWeek = wateringDays;
        } else {
            System.out.println("You can not water a plant more than once a day.");
        }
    }

    public void setLightLevel( int lightNeeded ){
        lightLevel = lightNeeded;
    }

    public void displayPlantInfo() {
        System.out.println("Plant name: " + commonName +
                "\nScientific name: " + scientificName +
                "\nIndoor plant: " + isIndoorPlant +
                "\nToxic for pets: " + isToxic +
                "\nWatering days pw: " + wateringDaysPerWeek +
                "\nLight level needed: " + lightLevel +
                "\nPot: " + pot
        );
    }

    public String getCommonName(){
        return commonName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public boolean getIsIndoorPlant() {
        return isIndoorPlant;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public int getWateringDaysPerWeek() {
        return wateringDaysPerWeek;
    }

    public int getLightLevel() {
        return lightLevel;
    }

    public abstract void growPlant();

    // creates a fresh plant of the same species (each one gets its own id)
    public abstract Plant newInstance();

    // makes an individual copy that keeps the current descriptive data
    public Plant copy() {
        Plant clone = newInstance();
        clone.commonName = commonName;
        clone.scientificName = scientificName;
        clone.isIndoorPlant = isIndoorPlant;
        clone.isToxic = isToxic;
        clone.wateringDaysPerWeek = wateringDaysPerWeek;
        clone.lightLevel = lightLevel;
        clone.plantPrice = plantPrice;
        return clone;
    }

    public void dryPlant(){
        System.out.println("The plant sadly has died of dehydration.");
        isAlive = false;
    }

    public void drownPlant(){
        System.out.println("The plant sadly has drowned.");
        isAlive = false;
    }
}

// Plants with full info

class Lavender extends Plant {
    public Lavender() {
        super("Lavender", 30);
        setPlantInfo("Lavender", "Lavandula angustifolia", true, false, 2, 7);
    }

    @Override
    public Plant newInstance() {
        return new Lavender();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is blooming into slender violet spikes, filling the air with a sweet, calming fragrance.");
    }
}

class Sunflower extends Plant {
    public Sunflower() {
        super("Sunflower", 25);
        setPlantInfo("Sunflower", "Helianthus annuus", false, false, 3, 10);
    }

    @Override
    public Plant newInstance() {
        return new Sunflower();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is stretching tall, unfurling a bold golden crown with a rich chocolate-brown center.");
    }
}

class PeaceLily extends Plant {
    public PeaceLily() {
        super("Peace Lily", 35);
        setPlantInfo("Peace Lily", "Spathiphyllum wallisii", true, true, 2, 4);
    }

    @Override
    public Plant newInstance() {
        return new PeaceLily();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is lifting an elegant white sail-shaped bloom above its deep, glossy green leaves.");
    }
}

class AloeVera extends Plant {
    public AloeVera() {
        super("Aloe Vera", 20);
        setPlantInfo("Aloe Vera", "Aloe barbadensis miller", true, false, 1, 8);
    }

    @Override
    public Plant newInstance() {
        return new AloeVera();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is pushing out a new plump, fleshy spike lined with tiny serrated edges — strong and resilient.");
    }
}

class AfricanViolet extends Plant {
    public AfricanViolet() {
        super("African Violet", 18);
        setPlantInfo("African Violet", "Saintpaulia ionantha", true, false, 3, 5);
    }

    @Override
    public Plant newInstance() {
        return new AfricanViolet();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is bursting with clusters of velvety deep-purple petals nestled among fuzzy rounded leaves.");
    }
}

class RosemaryPlant extends Plant {
    public RosemaryPlant() {
        super("Rosemary", 22);
        setPlantInfo("Rosemary", "Salvia rosmarinus", false, false, 2, 9);
    }

    @Override
    public Plant newInstance() {
        return new RosemaryPlant();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is sprouting dense, needle-like silver-green leaves with tiny pale-blue blossoms along the stems.");
    }
}

class Orchid extends Plant {
    public Orchid() {
        super("Orchid", 55);
        setPlantInfo("Orchid", "Phalaenopsis amabilis", true, false, 1, 6);
    }

    @Override
    public Plant newInstance() {
        return new Orchid();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is unfurling delicate white petals with a soft pink center, arching gracefully from its long stem.");
    }
}

class Pothos extends Plant {
    public Pothos() {
        super("Pothos", 15);
        setPlantInfo("Pothos", "Epipremnum aureum", true, true, 2, 3);
    }

    @Override
    public Plant newInstance() {
        return new Pothos();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is trailing new heart-shaped leaves splashed with golden-yellow and emerald green variegation.");
    }
}

// Plants pending user configuration

class Cactus extends Plant {
    public Cactus() {
        super("Cactus", 12);
    }

    @Override
    public Plant newInstance() {
        return new Cactus();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is slowly pushing out a new ribbed segment, firm and covered in fine golden spines.");
    }
}

class Hydrangea extends Plant {
    public Hydrangea() {
        super("Hydrangea", 40);
    }

    @Override
    public Plant newInstance() {
        return new Hydrangea();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is forming a full, rounded cluster of papery blooms in soft shades of blue and lilac.");
    }
}

class BostonFern extends Plant {
    public BostonFern() {
        super("Boston Fern", 28);
    }

    @Override
    public Plant newInstance() {
        return new BostonFern();
    }

    @Override
    public void growPlant() {
        System.out.println("✿ " + commonName + " is unfurling long, arching fronds of bright green, each leaflet delicate and feathery.");
    }
}
