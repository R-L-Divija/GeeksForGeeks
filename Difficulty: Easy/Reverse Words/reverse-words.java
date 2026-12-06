
class Solution {
    public String reverseWords(String s) {

        String s1[] = s.split("\\.+");

        StringBuilder s2 = new StringBuilder();

        for(int i = s1.length-1; i >= 0; i--) {

            if(!s1[i].isEmpty()) {

                if(s2.length() > 0) {
                    s2.append(".");
                }

                s2.append(s1[i]);
            }
        }

        return s2.toString();
    }
}
