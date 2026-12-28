class Solution {
    public String makeFancyString(String s) {
        return s.replaceAll("(.)\\1{2,}", "$1$1");
    }
}