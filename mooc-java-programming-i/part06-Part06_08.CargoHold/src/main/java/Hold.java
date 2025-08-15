
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author mahmoud
 */
public class Hold {

    private int maxWeight;
    private int currWeight;
    private ArrayList<Suitcase> suitcases;

    public Hold(int maxWeight) {
        this.maxWeight = maxWeight;
        this.suitcases = new ArrayList<>();
    }
    
    public void addSuitcase(Suitcase suitcase) {
        if (!suitcases.contains(suitcase) && suitcase.totalWeight()+ currWeight <= maxWeight) {
            suitcases.add(suitcase);
            currWeight += suitcase.totalWeight();
        }
    }
    
    public void printItems(){
        for(Suitcase suitcase : suitcases){
            suitcase.printItems();
        }
    }
    
    @Override
    public String toString() {
        if (suitcases.size() == 0) {
            return "no suitcases (0 kg)";
        }
        if (suitcases.size() == 1) {
            return suitcases.size() + " suitcase (" + currWeight + " kg)";
        }

        return suitcases.size() + " suitcases (" + currWeight + " kg)";
    }
}
