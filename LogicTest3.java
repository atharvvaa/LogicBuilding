import java.util.Scanner;

public class LogicTest3 {

    public static void isPalindrome(String s) {

        char[] ch = s.toCharArray();
        int l = ch.length;
        int h = l;
        int flag=0;

        for (int i = 0; i < h; i++)// 5/22
        {
            if (ch[i] != ch[l - 1 - i]) {
                flag = 1;
                break;
            }
        }
        if (flag == 1)
            System.out.print("not a palindrome");
        else
           System.out.print("palindrome string");
    }

    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word to check palindrome or not :");
        String wordss = sc.nextLine();
        isPalindrome(wordss);
        
        String[] words = {"Car", "Truck"};
    
        System.out.println("\nEnter a paragraph : ");
        String paragraph = sc.nextLine();

        String lowerParagraph = paragraph.toLowerCase();
        int totalcount = 0;

        for (String word : words) {	
            
            String lowerWord = word.toLowerCase();
            int count = 0;
            int index = 0;
            while ((index = lowerParagraph.indexOf(lowerWord, index)) != -1) {
                count++;
                index += lowerWord.length();
            }
            System.out.println(word + " occurred " + count + " time(s)");
        }

        for (String word : words) {	
            
            String lowerWord = word.toLowerCase();
            int count = 0;
            int index = 0;
            while ((index = lowerParagraph.indexOf(lowerWord, index)) != -1) {
                count++;
                index += lowerWord.length();
            }
            System.out.println(" occurred " + count + " words");
        }
    }
}