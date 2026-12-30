/*

Stringbuilder is mutable.

*/

import java.util.*;
import java.io.*;

public class StringBuilderDemo
{
    public static void main(String[] args)
    {
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");          // "Hello World"
        System.out.println(sb);

        sb.insert(5, ",");             // "Hello, World"
        System.out.println(sb);

        sb.replace(7, 12, "Java");     // "Hello, Java"
        System.out.println(sb);

        sb.delete(5, 6);               // "Hello Java"
        System.out.println(sb);

        sb.deleteCharAt(5);            // "HelloJava"
        System.out.println(sb);

        sb.reverse();                  // "avaJolleH"
        System.out.println(sb);

        sb.reverse();                  // back to "HelloJava"
        System.out.println(sb);

        sb.setCharAt(0, 'A');          // changes H to A in HelloJava so it makes it "AelloJava"
        System.out.println(sb);

        int len = sb.length();         // size of string
        System.out.println(len);

        int cap = sb.capacity();       // internal buffer size (grows automatically)
        System.out.println(cap);

        char ch = sb.charAt(0); // get charAt(index)
        System.out.println(ch);


        String result = sb.toString(); // convert back to immutable String
        System.out.println(result);

    }
}
