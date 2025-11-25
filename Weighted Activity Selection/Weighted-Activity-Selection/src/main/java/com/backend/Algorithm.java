package com.backend;

import java.util.Arrays;
import java.util.Comparator;

public class Algorithm {

    private int[] s;
    private int[] f;
    private int[] w;
    private int n;

    private Activity[] activities;

    // recurrence relation
    // c[j] = max(w[j] + c[p[j]], c[j-1]) where j goes from 0 to n
    public long solve(int[] s, int[] f, int[] w){
//        this.s = s;
//        this.f = f;
//        this.w = w;
        this.n = s.length;

        this.activities = new Activity[n];
        for (int i = 0; i < n; i++) {
            activities[i] = new Activity(s[i], f[i], w[i]);
        }

        sortByFinishTime();
        int[] p = computePArray();

        long[] c = new long[n+1];
        c[0] = 0;

        for (int j=1; j<=n; j++){
            // j is the j'th activity so its index is j-1, we used the j=0 as no activity
            if (p[j-1] != -1){
                c[j] = Math.max(activities[j-1].weight + c[p[j-1]+1], c[j-1]);
            }
            else { // nothing valid for j
                c[j] = Math.max(activities[j-1].weight, c[j-1]);
            }
        }

        return c[n];
    }

    private void sortByFinishTime(){
        Arrays.sort(this.activities, Comparator.comparingInt(a -> a.finish));
    }
    private int[] computePArray(){
        int[] p = new int[n];

        // For each j, we want the index of the rightmost compatible
        // activity before j, using a helper binary search
        int[] f = new int[n];
        for (int i = 0; i < n; i++)
            f[i] = activities[i].finish;

        for (int j = 0; j < n; j++) {
            p[j] = rightMostNonConflicting(f, activities[j].start);
        }
        return p;
    }

    private int rightMostNonConflicting(int[] f, int start){
        int l = 0;
        int r = f.length - 1;
        int ans = -1;
        while(l <= r){
            int mid = l + (r - l) / 2;
            if (f[mid] <= start){
                ans = mid;
                l = mid + 1;
            }
            else{
                r = mid - 1;
            }
        }

        return ans;
    }
}
