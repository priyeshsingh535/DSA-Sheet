package Corejava;

public class ReverseWord {
    public static String reverse1(String s)
    {
        char[] ch=s.toCharArray();
        int low=0,high=ch.length-1;
        while(low<=high)
        {
            char temp=ch[low];
            ch[low]=ch[high];
            ch[high]=temp;
            low++;
            high--;
        }
        return new String(ch);
    }
    public static void main(String[] args) {
        String str="  hello world  ";
        String[] str1=str.split(" +");
        StringBuilder sb=new StringBuilder();
        for(int i=str1.length-1;i>=0;i--)
        {
            sb.append(reverse1(str1[i]));
            sb.append(" ");
        }
        System.out.println(sb);
    }
}
