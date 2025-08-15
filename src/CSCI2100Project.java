/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.io.*;
import java.util.*;
class UnknownInstructionException extends Exception{
    public UnknownInstructionException(String message){
        super(message);
    }
}
class ExcessArgumentException extends Exception{
    public ExcessArgumentException(String message){
        super(message);
    }
}
class Stock {
    int ID;
    float price;
    int vol;

    public Stock(int ID, float price) {
        this.ID = ID;
        this.price = price;
        this.vol = 0;
    }
}

class StockTracker {

    private HashMap<Integer, Stock> stockMap;
    private TreeSet<Stock> priceSet;
    private TreeSet<Stock> volSet;

    public StockTracker() {
        stockMap = new HashMap<>();
        priceSet = new TreeSet<>(Comparator.comparingDouble((Stock s)->(double)s.price).thenComparingInt((Stock s)->s.ID));
        volSet = new TreeSet<>(Comparator.comparingInt((Stock s)->s.vol).thenComparingInt((Stock s)->s.ID));
    }

    public void insertNewStock(int ID, float price) {
        if (stockMap.containsKey(ID)) {
            return;
        }
        Stock stock = new Stock(ID, price);
        stockMap.put(ID, stock);
        priceSet.add(stock);
        volSet.add(stock);       
    }
    public void updatePrice(int ID, float price){
        Stock stock = stockMap.get(ID);
        if(stock==null) return;
        priceSet.remove(stock);
        stock.price=price;
        priceSet.add(stock);
    }

    public void increaseVol(int ID,int vol){
        Stock stock=stockMap.get(ID);
        if(stock==null) return;
        volSet.remove(stock);
        stock.vol+=vol;
        volSet.add(stock);
    }
    
    public String lookupByID(int ID){
        Stock stock=stockMap.get(ID);
        if(stock==null) return "Stock not found";
        return String.format("ID: %d,Price: %.3f, Volume: %d", stock.ID, stock.price, stock.vol);
    }
    public LinkedList<Stock> priceRange(float price1, float price2){
        LinkedList<Stock> result = new LinkedList<>();
        Stock lo =new Stock(0,price1);
        Stock hi =new Stock(0,price2);
        for(Stock stock : priceSet.subSet(lo, true, hi, true))
            result.add(stock);
        return result;
    }
    
    public int maxVol(){
        if(volSet.isEmpty())
            return 0;
        Stock maxStock=volSet.last();
        return maxStock.vol;
    }
}

/**
 *
 * @author eddis
 */
public class CSCI2100Project {
    static final String INPUTFILE="instruction.txt";
    static final String OUTPUTFILE="result.txt";
    static PrintStream ps;
    static Scanner obj;
    /**
     * @param args the command line arguments
     */
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        String inst;
        int lineNo=0;
        try{
            ps = new PrintStream(OUTPUTFILE);
            obj = new Scanner(new File(INPUTFILE));
            StockTracker tracker = new StockTracker();
            while(obj.hasNextLine()){
                lineNo++;
                inst=obj.nextLine();
                String[] token = inst.replace(",", " ").split("\\s+");
                switch(token[0]){
                    case "insertNewStock"->{
                        if(token.length>3)
                            throw new ExcessArgumentException(String.format("Excess argument for insertNewStock in line: %d",lineNo));
                        int ID = Integer.parseInt(token[1]);
                        float price = Float.parseFloat(token[2]);   
                        tracker.insertNewStock(ID,price);
                    }
                    case "updatePrice"->{
                        if(token.length>3)
                            throw new ExcessArgumentException(String.format("Excess argument for updatePrice in line: %d",lineNo));
                        int ID = Integer.parseInt(token[1]);
                        float price = Float.parseFloat(token[2]);
                        tracker.updatePrice(ID, price);
                    }
                    case "increaseVolume"->{
                        if(token.length>3)
                            throw new ExcessArgumentException(String.format("Excess argument for increaseVolume in line: %d",lineNo));
                        int ID = Integer.parseInt(token[1]);
                        int vol = Integer.parseInt(token[2]);
                        tracker.increaseVol(ID, vol);
                    }
                    case "lookupByID"->{
                        if(token.length>2)
                            throw new ExcessArgumentException(String.format("Excess argument for lookupByID in line: %d",lineNo));
                        int ID = Integer.parseInt(token[1]);
                        ps.println(tracker.lookupByID(ID));
                    }
                    case "priceRange"->{
                        ps.println(inst+": ");
                        if(token.length>3)
                            throw new ExcessArgumentException(String.format("Excess argument for priceRange in line: %d",lineNo));
                        float price1 = Float.parseFloat(token[1]);
                        float price2 = Float.parseFloat(token[2]);
                        LinkedList<Stock> result = tracker.priceRange(price1, price2);
                        int i=0;
                        for(Stock s: result){
                            ps.printf("ID:%07d(price:%010f)",s.ID,s.price);
                            i++;
                            if(i!=result.size())
                                ps.print(", ");
                        }
                        ps.println();

                    }
                    case "maxVol"->{
                        if(token.length>1)
                            throw new ExcessArgumentException(String.format("Excess argument for maxVol in line: %d",lineNo));
                        ps.printf("Max volume: %d\n",tracker.maxVol());
                    }
                    default->{
                        throw new UnknownInstructionException(String.format("Unknown Instruction at line: %d",lineNo));
                    } 
                }
            }
            ps.printf("All instructions have been complete. Total instruction lines: %d\n",lineNo);
        }catch(FileNotFoundException e){
            ps.println("Input bin not found! Make sure you have run \"InstructionGenerator.java\" to generated \"instruction.txt\".\n");
        }catch(ArrayIndexOutOfBoundsException e){
            ps.printf("Missing argument for instruction at line: %d!\n",lineNo);
        }catch(UnknownInstructionException e){
            ps.println(e.getMessage());
        }catch(ExcessArgumentException ex) {
            ps.println(ex.getMessage());
        }
    }

}
