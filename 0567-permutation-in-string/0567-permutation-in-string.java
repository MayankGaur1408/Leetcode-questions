class Solution {
    static boolean comparefreq( int count1[], int count2[]){
         for(int i=0;i<26;i++){
            if(count1[i]!=count2[i]){
                return false;
            }
         }
         return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }

        int count1[]= new int[26];
        for(int i=0;i<s1.length();i++){
            char ch= s1.charAt(i);
            int index= ch-'a';
            count1[index]++;
        }
        int i=0;
        int windowSize=s1.length();
        int count2[]=new int[26];
        for(i=0;i<windowSize;i++){
            char ch= s2.charAt(i);
            int index=ch-'a';
            count2[index]++;
        }
        if(comparefreq(count1,count2)==true){
            return true;
        }
        else{
            while(i<s2.length()){
                //new character window
                char newChar=s2.charAt(i);
                int newCharIndex= newChar-'a';
                count2[newCharIndex]++;
                //old character window remove
                int oldCharIndex=i-windowSize;
                int oldChar=s2.charAt(oldCharIndex);
                int freqTableIndexOfOldChar=oldChar-'a';
                count2[freqTableIndexOfOldChar]--;
                if(comparefreq(count1,count2)== true)
                    return true;
                    i++;
              }
            }
        return false;
    }
}