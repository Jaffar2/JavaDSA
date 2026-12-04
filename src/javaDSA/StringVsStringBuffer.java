package javaDSA;

public class StringVsStringBuffer {
    public static void main(String[] args) {

        // String (Immutable)
          // IMMUTABLE (String): Once created, the character sequence inside a String
          // object cannot be changed. Methods like concat() return a NEW String object
          // instead of modifying the existing one. If you do not assign the returned
          // value (e.g., s = s.concat("shaik");), the original object stays unchanged.

        String s = new String("Jaf");
        s.concat("shaik");
        System.out.println(s);

       // StringBuffer (Mutable)
        // MUTABLE (StringBuffer): The internal character buffer can be modified in
        // place without creating a new object on every operation. Methods like
        // append() change the existing StringBuffer object directly, and it is
        // thread-safe (synchronized methods).

        StringBuffer sb = new StringBuffer("Jaf");
        sb.append("shaik");
        System.out.println(sb);

    }
}
