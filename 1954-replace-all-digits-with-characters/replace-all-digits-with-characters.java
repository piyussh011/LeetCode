class Solution {
    public String replaceDigits(String s) {
        char[] arr= s.toCharArray();
        for(int i=1;i<s.length();i+=2){
           int sft=arr[i]-'0';
           arr[i]=(char)(arr[i-1]+sft);
        }
        return new String(arr);
    }
}