package Classwork;

public class MoveHyphens {
    static String moveHyphensToFront(String s) {
        StringBuilder hyphens = new StringBuilder();
        StringBuilder nonHyphens = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '-') {
                hyphens.append(c);
            } else {
                nonHyphens.append(c);
            }
        }

        return hyphens.append(nonHyphens).toString();
    }

    public static void main(String[] args) {
        String s = "a-b-c-d-e--f";
        System.out.println(s);
        System.out.println(moveHyphensToFront(s));
    }
}