import java.util.*;
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length())return false;
        String ns=s+s;
        if(ns.contains(goal))return true;
        return false;
    }
}