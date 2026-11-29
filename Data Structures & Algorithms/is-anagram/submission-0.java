class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character, Integer> mps = new HashMap();
        HashMap<Character, Integer> mpt = new HashMap();
        
        for (int i=0;i< s.length();i++){
            Character c = s.charAt(i);
            if(mps.containsKey(c)){
                mps.put(c,mps.get(c)+1);
            }
            else { 
                mps.put(c,1);
            }
            c = t.charAt(i);
            if(mpt.containsKey(c)){
                mpt.put(c,mpt.get(c)+1);
            }
            else {
                mpt.put(c,1);
            }
        }
        if (mps.equals(mpt)){
            return true;
        }
        return false;
    }
}
