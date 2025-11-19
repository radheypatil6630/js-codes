package mathematical.convert;

public class converter {
    public String decimaltoBinary(int decimal){
        return Integer.toBinaryString(decimal);
    }
    public String decimaltoOctal(int decimal){
        return Integer.toOctalString(decimal);
    }
    public String decimaltoHexadecimal(int decimal){
        return Integer.toHexString(decimal);
    }
    
}
