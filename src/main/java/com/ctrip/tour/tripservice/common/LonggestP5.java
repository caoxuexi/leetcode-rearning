package com.ctrip.tour.tripservice.common;

/**
 * @Author Andy Cao
 * @Date 2026/6/9 17:32
 * @Version 1.0
 * @Desc
 */
public class LonggestP5 {
    public static void main(String[] args) {
        LonggestP5 p=new LonggestP5();
        System.out.println(p.longestPalindrome("ccc"));
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) { return ""; }
        int start=0,end=0;
        for(int i=0;i<s.length();i++){
            int len1=expandFromCenter(s,i,i);
            int len2=expandFromCenter(s,i,i+1);
            int len=Math.max(len1,len2);
            if(len>end-start){
                start=i-(len-1)/2;
                end=i+len/2;
            }
        }
        return s.substring(start,end+1);
    }


    public int expandFromCenter(String s,int left,int right){
        while(left>=0 && right<=s.length()-1 && s.charAt(left)==s.charAt(right)){
            --left;
            ++right;
        }
        return right-left-1;
    }
}
