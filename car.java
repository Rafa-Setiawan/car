
public class car {
    int numDoors;
    Boolean isElectric; 

    public car () {
        numDoors = 6; 
        isElectric = true;
    }
    public car (int numDoors, Boolean isElectric) {
        this.numDoors = numDoors; 
        this.isElectric = isElectric;
    }
    public void print() {
        System.out.println("Number of Doors: "+numDoors);
        System.out.println("Is Electric: "+isElectric);
    }

    
}