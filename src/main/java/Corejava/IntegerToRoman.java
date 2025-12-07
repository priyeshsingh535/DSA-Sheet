package Corejava;

public class IntegerToRoman {
    public static String intToRoman(int num)
    {
        int[] value={1000,900,500,400,100,90,50,40,10,9,5,4,1};

        String[] roman={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        String ans="";
        for(int i=0;i<13;i++)
        {
            while(num>=value[i])
            {
                ans=ans+roman[i];
                num=num-value[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int num=3749;
        String result=intToRoman(num);
        System.out.println(result);
    }
}
