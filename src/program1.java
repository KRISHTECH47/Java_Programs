import java.util.Scanner;
public class program1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = Integer.toString(n);
        char ch;
        int count = 0;

        for (int i = 0; i < str.length(); i++)
        {
            ch = str.charAt(i);

            if (ch == '7')
            {
                count++;
            }

        }
        System.out.println(count);
    }
}

