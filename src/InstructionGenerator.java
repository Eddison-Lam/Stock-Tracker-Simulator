
import java.io.FileNotFoundException;
import java.util.Random;
import java.io.PrintStream;
import java.util.HashSet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eddis
 */
public class InstructionGenerator {
    static final String OUTPUTFILE="instruction.txt";
    public static void main(String[] args) throws FileNotFoundException{
        HashSet<Integer> IDSet=new HashSet<>();
        PrintStream ps = new PrintStream(OUTPUTFILE);
        Random rand = new Random();
        int ID,vol;
        float price;
        while(IDSet.size()<10000){
            ID=rand.nextInt(1, 1000001);
            ps.printf("insertNewStock %d, 0\n", ID);
            if(!IDSet.contains(ID))
                IDSet.add(ID);
        }
        int i=0;
        for(Integer id:IDSet){
            i++;
            price=rand.nextFloat()*99+1;
            ps.printf("updatePrice %d, %f\n", id,price);
            if(i%1000==0)
                ps.printf("priceRange %f, %f\n",price,price+2);
        }
        i=0;
        for(Integer id:IDSet){
            i++;
            vol=rand.nextInt(1,101);
            ps.printf("increaseVolume %d, %d\n", id,vol);
            if(i%100==0)
                ps.printf("maxVol\n");
        }
        for(Integer id:IDSet){
            ps.printf("lookupByID %d\n", id);
        }
        
    }
}
