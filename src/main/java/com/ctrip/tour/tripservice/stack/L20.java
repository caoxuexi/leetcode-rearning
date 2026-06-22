package com.ctrip.tour.tripservice.stack;

import java.util.List;
import java.util.Stack;

/**
 * @Author Andy Cao
 * @Date 2026/6/22 15:16
 * @Version 1.0
 * @Desc 有效的括号
 */
public class L20 {
    public boolean isValid2(String s) {
        Stack<Character> stack = new Stack<>();
        if(s.isEmpty() || s.length()==1){
            return false;
        }
        for(Character c : s.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                Character top = stack.pop();
                if(c == ')' && top != '('){
                    return false;
                }else if(c==']' && top != '['){
                    return false;
                }else if (c=='}' && top != '{'){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {

    }
}
