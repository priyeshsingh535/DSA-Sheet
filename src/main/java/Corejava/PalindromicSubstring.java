package Corejava;

public class PalindromicSubstring {

    public static boolean isPalindrome(String s1,int low,int high)
    {
        while(low<=high)
        {
            if(s1.charAt(low)!=s1.charAt(high))
                return false;
            low++;
            high--;
        }
        return true;
    }
    public static int longestPalindromic(String str)
    {
        int start=0,end=0,maxLength=0;
        for(int i=0;i<str.length();i++)
        {
            for(int j=i;j<str.length();j++)
            {
                if(isPalindrome(str,i,j))
                {
                    if(j-i+1>maxLength)
                    {
                        maxLength=j-i+1;
                        start=i;
                        end=j;
                    }
                }
            }
        }
        return maxLength;
    }
    public static void main(String[] args) {
        String s = "babad";
        int result=longestPalindromic(s);
        System.out.println(result);
    }
}
