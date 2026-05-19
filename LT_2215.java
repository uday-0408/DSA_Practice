
// import java.util.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> list_2D=new ArrayList<>();
        HashSet<Integer> hs1=new HashSet<>();
        HashSet<Integer> hs2=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            hs1.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            hs2.add(nums2[i]);
        }
        List<Integer> list1=new ArrayList<>();
        for(int x:nums1){
            if(!hs2.contains(x)){
                list1.add(x);
            }else{
                hs2.add(x);
            }
        }
        List<Integer> list2=new ArrayList<>();
        for(int x:nums2){
            if(!hs1.contains(x)){
                list2.add(x);
            }else{
                hs1.add(x);
            }
        }
        list_2D.add(list1);
        list_2D.add(list2);
        return list_2D;
    }
}