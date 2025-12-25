package Arrays.Medium;

import java.util.*;

public class ThreeSum {
    public static Set<List<Integer>> BF(List<Integer> arr){
        Set<List<Integer>> resultSet = new HashSet<>();
        for(int i = 0 ; i<arr.size();i++){
            for(int j = i+1; j<arr.size();j++){
                for(int k=j+1 ; k<arr.size();k++){
                    if(arr.get(i)+arr.get(j)+arr.get(k)==0){
                        List<Integer> temp = Arrays.asList(arr.get(i),arr.get(j),arr.get(k));
                        Collections.sort(temp);
                        resultSet.add(temp);
                    }
                }
            }
        }
        return resultSet;
    }
    public static Set<List<Integer>> Better(List<Integer> arr){
        Set<List<Integer>> resultSet = new HashSet<>();
        for(int i=0;i<arr.size();i++){
            Set<Integer> temp  = new HashSet<>();
            for(int j=i+1;j<arr.size();j++){
                int k = -(arr.get(i)+arr.get(j));
                if(temp.contains(k)){
                    List<Integer> templ = Arrays.asList(arr.get(i),arr.get(j),k);
                    Collections.sort(templ);
                    resultSet.add(templ);
                }
                temp.add(arr.get(j));
            }
        }
        return resultSet;
    }

    public static List<List<Integer>> Optimal(List<Integer> arr){
        List<List<Integer>> resultList = new ArrayList<>();

        Collections.sort(arr);

        for(int i =0;i<arr.size();i++){
            if(i>0 && arr.get(i).equals(arr.get(i-1)))continue;
            int left = i+1; int right = arr.size()-1;
            while (left<right){
                int sum = arr.get(i)+arr.get(left)+arr.get(right);
                if(sum<0){
                    left++;
                }else if(sum>0){
                    right--;
                }else {
                    resultList.add(Arrays.asList(arr.get(i),arr.get(left),arr.get(right)));
                    right--;
                    left++;
                    while(left<right && arr.get(left).equals(arr.get(left-1)))left++;
                    while(left<right && arr.get(right).equals(arr.get(right+1)))right--;
                }
            }
        }
        return resultList;
    }
    public static void main(String args []){
        List<Integer> arr = Arrays.asList(-1, -1, 2, 0, 1);
//        System.out.println(BF(arr));
//        System.out.println(Better(arr));
        System.out.println(Optimal(arr));

    }
}
