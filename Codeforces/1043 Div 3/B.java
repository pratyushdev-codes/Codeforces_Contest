// Vadim has thought of a number 𝑥
// . To ensure that no one can guess it, he appended a positive number of zeros to the right of it, thus obtaining a new number 𝑦
// . However, as a precaution, Vadim decided to spread the number 𝑛=𝑥+𝑦
// . Find all suitable 𝑥
//  that Vadim could have thought of for the given 𝑛
// .

// Input
// Each test consists of several test cases. The first line contains a single integer 𝑡
//  (1≤𝑡≤104)
//  — the number of test cases. The following lines describe the test cases.

// In a single line of each test case, there is an integer 𝑛
//  — the number spread by Vadim (11≤𝑛≤1018)
// .

// Output
// For each number 𝑛
// , output 0
//  if there are no suitable 𝑥
// . Otherwise, output the number of suitable 𝑥
// , followed by all suitable 𝑥
//  in ascending order.

// https://codeforces.com/contest/2132/problem/B

import java.util.Scanner;

import java.util.*;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            List<Long> ans = new ArrayList<>();
            long cur = 10;

            while (cur - 1 <= n) {
                if (n % (cur - 1) == 0) {
                    ans.add(n / (cur - 1));
                }
                cur *= 10;
            }

            Collections.sort(ans);
            System.out.println(ans.size());
            for (int i = 0; i < ans.size(); i++) {
                System.out.print(ans.get(i) + " ");
            }
            if (!ans.isEmpty()) System.out.println();
        }
        sc.close();
    }
}
