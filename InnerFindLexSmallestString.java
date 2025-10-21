//leetcode question number 1624

import java.util.*;

 class Solution {
    public String findLexSmallestString(String s, int a, int b) {


        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        String smallest = s;
        visited.add(s);
        q.offer(s);

        while (!q.isEmpty()) {

            String curr = q.poll();

            if (curr.compareTo(smallest) < 0) {
                smallest = curr;
            }
 // Apply the operation of rotating the string by 'b' positions
            String rotated = curr.substring(curr.length() - b) + curr.substring(0, curr.length() - b);
            if (!visited.contains(rotated)) {
                visited.add(rotated);
                System.out.println(rotated);
                q.offer(rotated);
            }
            
            // Apply the operation of adding 'a' to the odd indexed characters
            char[] chars = curr.toCharArray();
            for (int i = 1; i < chars.length; i += 2) {
                chars[i] = (char) (((chars[i] - '0' + a) % 10) + '0');
            }
            String next = new String(chars);
            if (!visited.contains(next)) {
                visited.add(next);
                System.out.println(next);
                q.offer(next);
            }

            // Apply the operation of rotating the string by 'b' positions
           
        }

        return smallest;

    }
}



class InnerFindLexSmallestString {
    

  
    public static void main(String[] args) {
        Solution solution = new Solution();
        String result = solution.findLexSmallestString("5525", 9, 2);
        System.out.println("ans is -----: " + result); // Expected output: "2050"

    }
}
