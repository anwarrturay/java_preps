public class StringBufferLesson {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Sadat");
        sb.append(" Turay");
        System.out.println(sb.capacity());
        System.out.println(sb);
    }
}
