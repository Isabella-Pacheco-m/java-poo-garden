class Pot {
    String potName;
    String potColor;
    int potPrice;
    int qnt = 10;
    int id;
    static int nextId = 0;

    public Pot( String name, Integer price, String color){
        id = nextId++;
        potName = name;
        potColor = color;
        potPrice = price;
    }

    public void setPotQnt( Integer quantity ){
        qnt = quantity;
    }
}
