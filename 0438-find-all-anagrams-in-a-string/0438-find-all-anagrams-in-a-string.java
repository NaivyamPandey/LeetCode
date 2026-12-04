class Solution {

    public boolean allZero(int[] arr){
        for(int e : arr){
            if(e != 0) return false;
        }
        return true;
    }

    public void initializeArray(int[] arr, String p){
        for(int i = 0; i < p.length(); i++){
            int ch = p.charAt(i) - 'a';
            arr[ch]++;
        }
    }

    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ansList = new ArrayList<>();
        int p_size = p.length();
        int s_size = s.length();

        int[] arr = new int[26];

        System.out.println(allZero(arr));

        initializeArray(arr, p);

        System.out.println(allZero(arr));

        int i = 0, j = 0;

        while(j < s_size){

            arr[s.charAt(j) - 'a']--;

            if((j - i + 1) == p_size){
                if(allZero(arr)){
                    ansList.add(i);
                }
                arr[s.charAt(i) - 'a']++;
                i++;
            }
            
            j++;
        }
        return ansList;
    }
}