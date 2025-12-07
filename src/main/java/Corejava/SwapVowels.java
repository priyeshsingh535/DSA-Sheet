package Corejava;

public class SwapVowels {
        public static boolean isVowel(char ch)
        {
            if(ch=='A' || ch=='E'|| ch=='O'|| ch=='U'||ch=='I' || ch=='a'|| ch=='e'|| ch=='o'||ch=='u' ||ch=='i')
            {
                return true;
            }
            return false;
        }
//        public static String swap(String s1, int i, int j)
//        {
//            char[] ch=s1.toCharArray();
//            char temp=ch[i];
//            ch[i]=ch[j];
//            ch[j]=temp;
//            return new String(ch);
//        }
        public static String reverseVowels(String s) {
            char[] ch=s.toCharArray();
            int low=0,high=ch.length-1;
            while(low<high)
            {
                if(isVowel(ch[low]) && isVowel(ch[high]))
                {
                    char temp=ch[low];
                    ch[low]=ch[high];
                    ch[high]=temp;
                    low++;
                    high--;
                }
                else if(isVowel(s.charAt(low)))
                {
                    high--;
                }
                else if(isVowel(s.charAt(high)))
                {
                    low++;
                }
                else
                {
                    low++;
                    high--;
                }
            }
            return new String (ch);
        }

    public static void main(String[] args) {
        String str="priyesh";
        String result=reverseVowels(str);
        System.out.println(result);
    }
}
