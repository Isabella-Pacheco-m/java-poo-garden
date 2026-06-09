import java.util.*;
import java.time.LocalDate;

class User {
    String name;
    List<Plant> plantInventory;
    Map<String, List<Pot>> potInventory = new HashMap<>();
    Map<Integer, Plant> potAssignments = new HashMap<>();
    Dictionary<Plant, WateringData> wateringHistory;
    int points = 50;

    public User( String username ){
        name = username;
        plantInventory = new ArrayList<>();
        potInventory = new HashMap<>();
        wateringHistory = new Hashtable<>();
    }

    public List<Plant> getPlantList() {
        return plantInventory;
    }

    public Map<String, List<Pot>> getPotList() {
        return potInventory;
    }

    public void buyPlant( Plant plant ) {
        if (plant.plantPrice <= points) {
            if (plant.inventory > 0 ) {
                String plantName = plant.getCommonName();
                plant.inventory -= 1;
                points -= plant.plantPrice;
                Plant newPlant = plant.copy();
                newPlant.inventory = 1;
                plantInventory.add(newPlant);
                System.out.println("Nice! You just bought a " + plantName + ". The plant's ID is " + newPlant.id + ".");
            } else {
                System.out.println("There is not enough inventory of this plant.");
            }
        } else {
            System.out.println("You don't have enough points to buy this plant.");
        }
    }

    public void buyPot( Pot pot ){
        if(pot.potPrice <= points ){
            if ( pot.qnt > 0 ){
                pot.qnt -= 1;
                points -= pot.potPrice;
                Pot newPot = new Pot(pot.potName, pot.potPrice, pot.potColor);
                newPot.setPotQnt(1);
                System.out.println("Nice! You just bought a " + newPot.potName + ". The pot's ID is " + newPot.id + ".");
                if ( potInventory.get(pot.potName) == null ) {
                    List<Pot> newList = new ArrayList<>();
                    newList.add(newPot);
                    potInventory.put(pot.potName, newList);
                } else {
                    potInventory.get(pot.potName).add(newPot);
                }
            } else {
                System.out.println("There is not enough inventory of this pot.");
            }
        } else {
            System.out.println("You don't have enough points to buy this pot.");
        }
    }

    public void waterPlant( Plant plant ) {
        WeekOfCurYear weekAux = new WeekOfCurYear();
        int curWeek = weekAux.getWeekOfYear();
        LocalDate curDate = LocalDate.now();

        if ( plantInventory.contains(plant) ) {
            if (wateringHistory.get(plant) == null) {
                System.out.println("It's your first time watering " + plant.getCommonName() + ".");
                WateringData wateringData = new WateringData(plant, curWeek, 1, curDate);
                wateringHistory.put(plant, wateringData);
            } else {
                if (wateringHistory.get(plant).lastWatered.equals(curDate)) {
                    System.out.println("You can not water a plant twice a day.");
                } else {
                    System.out.println("Your plant " + plant.getCommonName() + " is being watered.");
                    if (wateringHistory.get(plant).getWeeklyHistory().containsKey(curWeek)) {
                        wateringHistory.get(plant).getWeeklyHistory().merge(curWeek, 1, Integer::sum);
                        wateringHistory.get(plant).setLastWatered(curDate);
                        if (wateringHistory.get(plant).getWeeklyHistory().get(curWeek) > plant.wateringDaysPerWeek) {
                            plant.drownPlant();
                            points -= 20;
                            plantInventory.remove(plant);
                        } else {
                            plant.growPlant();
                            points += 20;
                        }
                    } else {
                        wateringHistory.get(plant).getWeeklyHistory().put(curWeek, 1);
                        wateringHistory.get(plant).setLastWatered(curDate);
                        plant.growPlant();
                        points += 20;
                    }
                }
            }

            if (weekAux.isLastDayOfWeek(curDate)) {
                if (wateringHistory.get(plant).getWeeklyHistory().containsKey(curWeek)) {
                    if (wateringHistory.get(plant).getWeeklyHistory().get(curWeek) < plant.wateringDaysPerWeek) {
                        plant.dryPlant();
                        points -= 20;
                        plantInventory.remove(plant);
                    }
                } else {
                    plant.dryPlant();
                    points -= 20;
                    plantInventory.remove(plant);
                }
            }

        } else {
            System.out.println("You can not water a plant that is not in your inventory.");
        }
    }

    public void assignPot( Pot pot, Plant plant ){
        if ( potInventory.get(pot.potName) != null ){
            if( plantInventory.contains(plant) ){
                if ( potAssignments.containsValue(plant) ){
                    System.out.println(plant.getCommonName() + " already has a pot. A plant can only have one.");
                } else if ( !potAssignments.containsKey(pot.id) ){
                    plant.setPot(pot);
                    potAssignments.put(pot.id, plant);
                } else {
                    System.out.println("This pot is already taken by another plant. Pot id is: " + pot.id + ".");
                }
            } else {
                System.out.println("You don't have this plant in your inventory.");
            }
        } else {
            System.out.println("You don't have this pot in your inventory.");
        }
    }

    public void unassignPot( Pot pot ){
        if ( potInventory.get(pot.potName) != null ){
            if ( potAssignments.containsKey(pot.id) ){
                Plant assignedPlant = potAssignments.get(pot.id);
                assignedPlant.pot = null;
                potAssignments.remove(pot.id);
                System.out.println(pot.potName + " has been unassigned.");
            } else {
                System.out.println("This pot has no plant assigned.");
            }
        } else {
            System.out.println("You don't have this pot in your inventory.");
        }
    }

    public void listFreePots(){
        if ( !potInventory.isEmpty() ) {
            System.out.println("Here is the list of available pots: ");
            for ( Map.Entry<String, List<Pot>> entry : potInventory.entrySet() ){
                String potName = entry.getKey();
                List<Pot> pots = entry.getValue();
                for ( Pot curPot : pots ){
                    if ( !potAssignments.containsKey(curPot.id) ){
                        System.out.println("The pot " + potName + " with id: " + curPot.id + " is available.");
                    }
                }
            }
        } else {
            System.out.println("You don't have any pots yet.");
        }
    }

    public void displayInventorySummary(){
        System.out.println("❀ Inventory Summary ❀");

        int totalPlants = plantInventory.size();
        System.out.println("Total plants: " + totalPlants);

        int totalPots = 0;
        for ( List<Pot> pots : potInventory.values() ){
            totalPots += pots.size();
        }
        System.out.println("Total pots: " + totalPots);

        System.out.println("\nPot Assignments: ");
        for ( Map.Entry<String, List<Pot>> entry : potInventory.entrySet() ){
            String potName = entry.getKey();
            List<Pot> pots = entry.getValue();
            for ( Pot curPot : pots ){
                if ( potAssignments.containsKey(curPot.id) ){
                    Plant assignedPlant = potAssignments.get(curPot.id);
                    System.out.println(potName + " (id: " + curPot.id + ") -> " + assignedPlant.getCommonName());
                } else {
                    System.out.println(potName + " (id: " + curPot.id + ") -> available");
                }
            }
        }
    }
}
