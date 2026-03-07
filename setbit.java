public class setbit {
    public static void main(String[]args)
    {
        int n=5;
        int i=1;
        int bitMask=1<<i;
        int newNumber=n|bitMask;
        System.out.println("original number:"+n);
        System.out.println("After setting 2nd bit"+newNumber);
        
    }
    
}
