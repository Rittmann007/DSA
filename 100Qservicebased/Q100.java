import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

import javax.swing.tree.TreeNode;

import org.w3c.dom.Node;

public class Q100 {

// Arrays    
//1. kth largest element in an array    
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < nums.length; i++) {
            if (pq.size() < k) {
                pq.add(nums[i]);
            } else {
                if (pq.peek() < nums[i]) {
                    pq.remove();
                    pq.add(nums[i]);
                }
            }
        }
        return pq.peek();

    }

//2. remove duplicates from sorted array
    public int removeDuplicates(int[] nums) {
        int x = 0;
        for(int i = 1;i<nums.length;i++){
            if(nums[x]!=nums[i]){
                x++;
                nums[x] = nums[i];
            }
        }
        return x+1;
    }
    
//3. remove duplicates from sorted array II(each unique element appears atmost twice)
    public int removeDuplicates2(int[] nums) {
        int n = nums.length;
        if(n<=2) return n;// check if 2nd idx exists
        int x = 2;
        for(int i = 2;i<n;i++){
            if(nums[x-2]!=nums[i]){
               nums[x] = nums[i];
                x++;
            }
        }
        return x;
    }    

//4. Move zeros to end
    public void moveZeroes(int[] nums) {
        int x = 0;
        for(int i = 0;i<nums.length;i++){
           if(nums[i]!=0){
            int temp = nums[i];//swap i and x
            nums[i] = nums[x];
            nums[x] = temp;
            x++;
           }
        }
    }

//5. missing number
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int total = 0;
        for(int i:nums){
          total += i;
        }
        return ((n*(n+1))/2)-total;
    }
    
//6. single number
    public int singleNumber(int[] nums) {
        int result = 0;
        for(int i:nums){
            result = result ^ i;
        }
        return result;
    }    

//7. maxsum of the subarrays with kadane's algo(whenever in the way our final sum
// is -ve, make the sum 0)(this will take special care for all -ve numbers)
// Patched Reset-to-0 Kadane
    public static void subarraysum3(int arr[]) {
        int curr = 0;
        int max = Integer.MIN_VALUE;
        int mode = 0;
        for (int i = 0; i < arr.length; i++) {  // special care
            if (arr[i] > 0) {
                mode = 1;
                break;
            }
            if (max < arr[i]) {// choose the smallest -ve element
                max = arr[i];
            }
        }
        if (mode == 1) {    // if mode 1 run the normal code
            for (int i = 0; i < arr.length; i++) {
                curr += arr[i];
                if (curr < 0) {
                    curr = 0;
                }
                if (max < curr) {
                    max = curr;
                }
            }
        }
        System.out.println("max sum is" + max);

    }    
// Start a new subarray at the current element (i), or
// Extend the previous subarray (curr + i).
    public int maxSubArray(int[] nums) {// real kadane
        int result = Integer.MIN_VALUE;
        int curr = 0;
        for(int i:nums){
            curr = Math.max(i,curr+i);//curr is greater or curr elm
            result = Math.max(result,curr);
        }
        return result;
    }
// Maximum Sum Circular Subarray(similar but in a circular array)
// if circularly we get maxsum then it is (totalsumOfArray - minSumOfSubArray)
    public int maxSubarraySumCircular(int[] nums) {
        int maxsum = Integer.MIN_VALUE;
        int minsum = Integer.MAX_VALUE;
        int maxcurr = 0;
        int mincurr = 0;
        int total = 0;
        for (int i : nums) {//calculate min and max sum
            maxcurr = Math.max(i, maxcurr + i);
            maxsum = Math.max(maxsum, maxcurr);

            mincurr = Math.min(i, mincurr + i);
            minsum = Math.min(minsum, mincurr);

            total += i;
        }// see which is more, normal maxsum or circular maxsum
        return maxsum < 0 ? maxsum /**(all -ve edge case handle)**/ : Math.max(maxsum, (total - minsum));
    }    

//8. two sum
// leetcode version(return indices)
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int a = nums[i];
            int moreNeeded = target - a;
            if(map.containsKey(moreNeeded)){
                return new int[]{map.get(moreNeeded),i};
            }
            map.put(a,i);
        }
        return new int[]{-1,-1};
    }
// normal version(exists or not)
    public static void PairSmTP(ArrayList<Integer> list,int target) {
        int Lp = 0;
        int Rp = list.size()-1;

        while (Lp < Rp) {
            //case 1
            if (list.get(Rp)+list.get(Lp) == target) {
                System.out.println("exists");
                return;
            }
            //case 2
            if (list.get(Rp)+list.get(Lp) < target) { //move to bigger values
                Lp++;
            }
            //case 3
            else{    //move to smaller values
                Rp--;
            }
        }

        System.out.println("not exists");
    }    
    
//9. Find first and last position of element in sorted array
    public int[] searchRange(int[] nums, int target) {// implemented in func for better view
        if (nums == null || nums.length == 0) {
            return new int[] { -1, -1 };
        }
        int first = findBound(nums, target, true);
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    private int findBound(int[] nums, int target, boolean isFirst) {
        int low = 0, high = nums.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                ans = mid;
                if (isFirst) {// first occurance
                    high = mid - 1; // keep searching left
                } else {// last occurance
                    low = mid + 1;  // keep searching right
                }
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
//10. search in rotated sorted array
    public static void RS(int arr[],int target) {
        int left = 0;
        int right = arr.length-1;
        while (left <= right) {
            int mid = left + ((right-left)/2) ;//optimized
             
            if (arr[mid] == target) {
                System.out.println(mid);
                return;
            }  // now we have to determine which halve is sorted(main motive is to make our search space smalled)
            else if (arr[left] <= arr[mid]) {// if left halve is sorted
                if (target >= arr[left] && target < arr[mid]) {//target is in left halve
                    right = mid-1;
                } else {// target is in right halve
                    left = mid+1;
                }
            } else {  // else right halve is sorted
                if (target <= arr[right] && target > arr[mid]) {// target is in right halve
                    left = mid+1;
                } else {// target is in left halve
                    right = mid-1;
                }
            }
        }
        System.out.println(-1);
    }    

//11. find peak element
    public int findPeakElement(int[] nums) {
        int low = 0,high = nums.length-1,mid = 0;
        while(low<=high){
            mid = low + (high-low)/2;
            // we have to check if mid-1 or mid+1 is going out of bounds
            // and mid can be 1st or last element also
            if((mid==0 || nums[mid-1]<nums[mid]) && (mid==nums.length-1 || nums[mid+1]<nums[mid])){
                return mid;
            }
            else if(mid > 0 && nums[mid-1]>nums[mid]){// if previous elm is greater
                high = mid-1; //search in left
            }else {
                low = mid+1;// search in right
            }
        }
        return -1;
    }    

//12. rotate array
    public void rev(int[] nums,int i,int j){
        while(i <= j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;j--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k%n;// for case k > nums.length
        rev(nums,0,nums.length-1);// rotate whole
        rev(nums,0,k-1);// rotate 1st k
        rev(nums,k,nums.length-1);// rotate rest
        
    }    

//13. merge intervals
     public int[][] merge(int[][] intervals) {
        if(intervals==null || intervals.length <= 1){
            return intervals;
        }
        // sort wrt starting point
        Arrays.sort(intervals,Comparator.comparingInt(o->o[0]));

        ArrayList<int[]> result = new ArrayList<>();
        int newinterval[] = intervals[0];
        result.add(newinterval);

        for(int interval[] : intervals){
            if(interval[0] <= newinterval[1]){
                newinterval[1] = Math.max(newinterval[1],interval[1]);// update interval
            }else {
                newinterval = interval;// move to next interval
                result.add(newinterval);
            }
        }
        return result.toArray(new int[result.size()][]);
    }    

//14. majority element
    public static void majority(int arr[]) {
        int freq = 0, ans = 0;

        for (int i = 0; i < arr.length; i++) {
            if (freq == 0) { // initilizing our ans var
                ans = arr[i];
            }
            if (ans == arr[i]) { // if same element appears
                freq++;
            } else {     // if different
                freq--;
            }
        }
        System.out.println(ans);
    }    

//15. product of array except self
     public int[] productExceptSelf(int[] nums) {
        int left[] = new int[nums.length];// left elms product
        int right[] = new int[nums.length];// right elms product

        left[0] = 1;// first elm has no left
        for(int i = 1;i<nums.length;i++){
            left[i] = left[i-1]*nums[i-1];
        }
        right[nums.length-1] = 1;// last elm has no right
        for(int i = nums.length-2;i>=0;i--){
            right[i] = right[i+1]*nums[i+1];
        }
        // ith elm = product of elms in right of ith*
        //           product of elms in left of ith
        for(int i = 0;i<nums.length;i++){
            nums[i] = right[i]*left[i];
        }
        return nums;
    }
    
//16. sort colors
     public void sortColors(int[] nums) {
        int low = 0,mid = 0,high = nums.length-1;
        while(mid<=high){
            if(nums[mid] == 0){// swap low and mid
               int temp = nums[mid];
               nums[mid] = nums[low];
               nums[low] = temp;
               low++;mid++;
            }else if(nums[mid] == 1){
                mid++;
            }else{// swap high and mid
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }    

//17. minimum size subarray sum
     public int minSubArrayLen(int target, int[] nums) {
        int minLenwindow = Integer.MAX_VALUE;
        int currsum = 0;
        int low = 0,high = 0; 

        while(high < nums.length){
            currsum += nums[high];// increase the window
            high++;

            while(currsum >= target){
                int currminlen = high-low;
                minLenwindow = Math.min(minLenwindow,currminlen);//storeTheCurrentMinimumWindow
                currsum -= nums[low];// decrease the window to get minimum
                low++;
            }
        }
        return minLenwindow==Integer.MAX_VALUE? 0: minLenwindow;
    }    

//18. maximum product subarray
    public int maxProduct(int[] nums) {
        int n = nums.length-1;
        int leftProduct = 1,rightProduct = 1;
        int ans = nums[0];//for single element return that elm(given in ques)

        for(int i=0;i<=n;i++){
            leftProduct = leftProduct==0? 1:leftProduct;// if 0,make it 1
            rightProduct = rightProduct==0? 1:rightProduct;

            leftProduct *= nums[i];// product of elms from left
            rightProduct *= nums[n-i];// product of elms from right

            ans = Math.max(ans,Math.max(leftProduct,rightProduct));
        }

        return ans;
    }    

//19. trapped rainwater(given no of bars of different height and width of 1 we have to calculate how much rainwater can be trapped in those unequal set of bars)
//the approach is we have to calculate water for each bar and then add all
//for a single bar trapped water is min(leftmaxboundary , rightmaxboundary) - heightOfTheBaritself
    public static void TrappedR(int height[]) {
        int h = height.length;
        //first to calculate leftmaxboundary for each bar as an array
        int leftmax[] = new int[h];
        leftmax[0] = height[0];
        for (int i = 1; i <= h-1; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }

        // to calculate rightmaxboundary for each bar as an array
        int rightmax[] = new int[h];
        rightmax[h-1] = height[h-1];
        for (int i = h-2; i >= 0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i+1]);
        }

        //now to calculate the rainwater according to the formula
        int rainwater = 0;
        for (int i = 0; i <= h-1; i++) {
            int max = Math.min(leftmax[i], rightmax[i]);
            rainwater += max - height[i];  //for each bar
        }
        System.out.println("water is: "+ rainwater);
    }    

//Strings
//20. reverse words in a string
    public String reverseWords(String s) {
        //trim removes leading and trailing spaces
        // \\s+ is a regex which tells split by consecutive spaces
        String arr[] = s.trim().split(" +");//store in array
        int i = 0,j = arr.length-1;
        while(i<=j){//reverse array
            String temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;j--;
        }
        StringBuilder sc = new StringBuilder();
        for(String str:arr){// append the words in a stringbuilder
            sc.append(str);
            sc.append(" ");
        }
        sc.setLength(sc.length()-1);// remove the last space
        return sc.toString();
    }    

//21. longest common prefix
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        Arrays.sort(strs);
        char firstword[] = strs[0].toCharArray();
        char lastword[] = strs[strs.length-1].toCharArray();

        for(int i=0;i<firstword.length;i++){//compare 1st and last word
           if(firstword[i]!=lastword[i]){
            break;
           }
           sb.append(firstword[i]);
        }
        return sb.toString();
    }    

//22. valid anagram
    public static void anagram(String str1 , String str2) {
        str1.toLowerCase(); str2.toLowerCase(); // convert to lowercase to avoid overhead
        if (str1.length() == str2.length()) {  // if two are of equal length
            char[] one = str1.toCharArray();
            char[] two = str2.toCharArray();
            Arrays.sort(one);
            Arrays.sort(two);              // sort both alphabetically
            if (Arrays.equals(one, two)) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
        } else {
            System.out.println("false");
        }
    }    

//23. valid palindrome
    public boolean isPalindrome(String s) {
        int left = 0,right = s.length()-1;
        while(left < right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
              left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))){
                return false;
            }
            left++;right--;
        }
        return true;
    }

//24. string compression(different that what ive done)
     public int compress(char[] chars) { 
        int write = 0, read = 0;
        while (read < chars.length) {
            char current = chars[read];
            int count = 0;

            while (read < chars.length && chars[read] == current) {//read and count untill same
                count++;
                read++;
            }
            chars[write++] = current;// write the current
            if (count > 1) {// then the number(double digit may appear)
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }
        return write;// return the updated length of our array
    }

//25. First unique character in a string
     public int firstUniqChar(String s) {
        int freq[] = new int[26];
        for(int i = 0;i<s.length();i++){
           freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1){
                return i;
            }
        }
        return -1;
    }

//26. group anagrams
     public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        // sorted string is key and their anagram's list is value
        HashMap<String, ArrayList<String>> hs = new HashMap<>();
        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if (hs.containsKey(key)) {// add the anagram
                hs.get(key).add(str);
            } else {// if not create the list and add the anagram
                ArrayList<String> ls = new ArrayList<>();
                ls.add(str);
                hs.put(key, ls);
            }
        }
        return new ArrayList<>(hs.values());
    }

//27. remove all adjacent duplicates in string
    public String removeDuplicates(String s) {
        Stack<Character> sc = new Stack<>();
        for(char c:s.toCharArray()){// for traversing the chars without using charAt() func
            if(!sc.isEmpty() && sc.peek()==c){// if stack top is same
                sc.pop(); 
            }else{
                sc.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch:sc){// for traversing the stack bottom to top
            sb.append(ch);
        }
        return sb.toString();// in this way we dont have to use .reverse()
    }    

//28. find the index of the first occurence in a string
    public int strStr(String haystack, String needle) {
        // because we are finding the substring we need to consider the length of needle
        for (int i = 0; i <= (haystack.length() - needle.length()); i++) {
            if (haystack.charAt(i) == needle.charAt(0)) {// if first char of needle matched
                if (haystack.substring(i, needle.length() + i).equals(needle)) {// check the substring from there
                    return i;
                }
            }
        }
        return -1;
    }    

//29. longest substring without repeating characters
    public int lengthOfLongestSubstring(String s) {
        int left=0,right=0,len=0;
        HashSet<Character> set= new HashSet<>();// const lookup time

        while(right<s.length()){
            char ch=s.charAt(right);
            if(!set.contains(ch)){//add in set if all chars are unique
                set.add(ch);
                len=Math.max(len, right-left+1);//update with new len
                right++;
            } else {// if a duplicate appears remove and left++ untill duplicate is removed from set
                set.remove(s.charAt(left));
                left++; 
            }
        }
        return len;
    }
    
//30. Maximum avarage subarray I
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int sum=0;// temporary sum
        for(int i=0;i<k;i++){// fill up the window first
            
            sum+=nums[i];
        }
        int maxSum=sum;
        int startIndex=0;// set up our pointers
        int endIndex=k;
        while(endIndex<n){// utill entire array is traversed,move the window forward one step at a time
            sum-=nums[startIndex];//delete from start()
            startIndex++;
            sum+=nums[endIndex];//add from end
            endIndex++;
            maxSum=Math.max(maxSum,sum);
        }
        return (double) maxSum/k;
    }    

//31. find all anagrams in a string
     public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> result = new ArrayList<>();
        int sCount[] = new int[26];//freqcount of letters of current window
        int pCount[] = new int[26];//freqcount of letters
        for (char c : p.toCharArray()) {// fill up pCount
            pCount[c - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {// start the operation
            sCount[s.charAt(i) - 'a']++;//add in the window
            if (i >= p.length()) {
                sCount[s.charAt(i - p.length()) - 'a']--;//delete from the window
            }
            if (Arrays.equals(sCount, pCount)) {
                result.add(i - p.length()+1);
            }
        }
        return result;
    }    

//32. sliding window maximum
    public static void window(int arr[] , int k) {
        Deque<Integer> d = new LinkedList<>(); // holds indices not values
        for (int i = 0; i < arr.length; i++) {
            if (!d.isEmpty() && d.getFirst() <= i-k) { 
                d.removeFirst(); // if some idx is not part of the current window
            }
            while (!d.isEmpty() && arr[i] >= arr[d.getLast()]) {
                d.removeLast();  // if the val of curr idx is greater than that of last of deque
            }
            d.addLast(i); // also add the current idx
            if (i >= k-1) { // starting from first window 
                System.out.print(arr[d.getFirst()]+",");
            }
        }
    }

//33. minimum window substring
    public static boolean contains(int freqWinS[], int freqWinT[]) {// utility func
        for (int i = 0; i < freqWinS.length; i++) {
            if (freqWinT[i] > freqWinS[i]) {
                return false;
            }
        }
        return true;
    }

    public String minWindow(String s, String t) {
        int freqWinS[] = new int[52];//total 52 letters, lower+uppercase
        int freqWinT[] = new int[52];
        int left = 0, right = 0, minLength = Integer.MAX_VALUE, minStart = 0;

        for (char ch : t.toCharArray()) {// fill up the t freqArray
            if (Character.isLowerCase(ch)) {
                freqWinT[ch - 'a']++;
            } else {
                freqWinT[ch - 'A' + 26]++; // shift uppercase into 26–51 range
            }
        // if we want to make our sol even faster we have to trade space,
        // instead of calculating idx of every char,we can pass the char itself in the array
        // as an idx,in that case it'll use the unicode value of that char as the idx and will waste
        // huge amt of array space,because in that case we needto make the size of each array 128    
        }

        while (right < s.length()) {// twoptr approach
            char c = s.charAt(right);// increase the freq of the char in s freqarray
            if (Character.isLowerCase(c)) {
                freqWinS[c - 'a']++;
            } else {
                freqWinS[c - 'A' + 26]++;
            }

            while (contains(freqWinS, freqWinT)) {// if s freqarr contains t freqarr in it
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;// update minlength
                    minStart = left;// update min window start idx
                }
                char ch = s.charAt(left);// decrease the freq of char from start
                if (Character.isLowerCase(ch)) {
                    freqWinS[ch - 'a']--;
                } else {
                    freqWinS[ch - 'A' + 26]--;
                }
                left++;
            }

            right++;
        }

        return minLength == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLength);//return substring
    }    

//34. fruits into baskets  or
//    find the length of the longest contiguous subarray with atmost 2 distinct ints
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int left = 0, right = 0, maxCount = Integer.MIN_VALUE;

        while (right < fruits.length) {
            int curr = fruits[right];// start adding from right ptr
            h1.put(curr, h1.getOrDefault(curr, 0) + 1);//increase count or set initial

            while (h1.size() > 2) {// if more than 2 distinct elements
                int leftcurr = fruits[left];// start remove from left ptr
                h1.put(leftcurr, h1.get(leftcurr) - 1);//decrease count
                if (h1.get(leftcurr) == 0) {// if count 0 remove from map
                    h1.remove(leftcurr);
                }
                left++;
            }

            maxCount = Math.max(maxCount, right - left + 1);
            right++;
        }
        return maxCount == Integer.MIN_VALUE ? 0 : maxCount;
    }

//35. container with most water
    public static void CmWTP(ArrayList<Integer> list) {
        int max = 0;
        int Lp = 0;
        int Rp = list.size()-1;
        
        while (Lp < Rp) {
            int height = Math.min(list.get(Lp), list.get(Rp));//min of two boundaries
            int width = Rp-Lp; // formula for calculating width
            max = Math.max(max, (height*width));

            if (list.get(Rp) < list.get(Lp)) {//lower boundary controls area
                Rp--;
            }
            else{ // so lower height pointer will update always
                Lp++;
            }
            
        }
        
        System.out.println(max);
    }        

//36. 3 sum
    public List<List<Integer>> threeSum(int[] nums) {
        if (nums.length < 3)
            return new ArrayList<>();

        int left = 0, right = 0;
        HashSet<List<Integer>> h1 = new HashSet<>();
        Arrays.sort(nums);// sort the given array first

        for (int i = 0; i < nums.length - 2; i++) {
            left = i + 1;// fix the current elemnt and look in the array from i+1
            right = nums.length - 1;

            while (left < right) {// run the same two sum approach
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    h1.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return new ArrayList<>(h1);
    }    

//Linked list
//37. Reverse linked list
    public ListNode reverseList(ListNode head) {
     ListNode prev = null;
     ListNode curr = head;
     ListNode next;
     while(curr != null){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
     }   
     return head = prev;
    }    

//38. Linked List cycle
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }
    
//39. Linked List Cycle II(detect and return the intersection point)
     public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        boolean flag = false;
        while(fast != null && fast.next != null){
          slow = slow.next;
          fast = fast.next.next;
          if(slow == fast){
            flag = true;
            break;
          }
        }
        if(flag == false){
            return null;
        }else{
            slow = head;
            while(slow != fast){
                slow = slow.next;
                fast = fast.next;
            }
            return fast;
        }
    }
    
//40. Middle of the Linked List
     public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    
//41. Intersection of two linked lists
     public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while(a != b){
            if(a == null){
                a = headB;
            }
            else if(b == null){
                b = headA;
            }else{
                a = a.next;
                b = b.next;
            }
        }
        if(a == null){ // if no intersection exists
            return null;
        }else{
            return a;
        }
    }

//42. merge two sorted lists
     public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp = new ListNode(-1);
        ListNode temp1 = temp;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                temp1.next = list1;
                list1 = list1.next;
                temp1 = temp1.next;
            } else {
                temp1.next = list2;
                list2 = list2.next;
                temp1 = temp1.next;
            }
        }
        while (list1 != null) {
            temp1.next = list1;
            list1 = list1.next;
            temp1 = temp1.next;
        }
        while (list2 != null) {
            temp1.next = list2;
            list2 = list2.next;
            temp1 = temp1.next;
        }
        return temp.next;
    }    

//43. remove nth node from end of list(cannot use size of linked list)
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);// for handling edgecases
        dummy.next = head;

        ListNode ptr1 = dummy;// take two ptrs
        ListNode ptr2 = dummy;
        for(int i = 0 ; i<n ; i++){// move 2nd n steps ahead
            ptr2 = ptr2.next;
        }
        while(ptr2 != null && ptr2.next != null){// move both untill ptr2.next = null
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }
        ptr1.next = ptr1.next.next;
        return dummy.next;
    }    

//44. Palindrome linked list
    public ListNode middle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode middle = middle(head);// find middle

        ListNode prev = null;// reverse 2nd half
        ListNode curr = middle;
        ListNode next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        ListNode left = head;
        ListNode right = prev;

        while (right != null) {// then compare
            if (left.val != right.val) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }    

//45. Sort List
    public static Node Mergemiddle(Node heading) {
        Node slow = heading;
        Node fast = heading.next;// for taking 1st half's last node as our middle
        while (fast != null && fast.next != null ) {
            slow = slow.next; // +1
            fast = fast.next.next; // +2
        }
        return slow;
    }    
    public static Node merge(Node left , Node right) {
        Node MergeLL = new Node(-1); // new sorted LL
        Node temp = MergeLL;

        while (left != null && right != null) {
            if (left.data < right.data) {
                temp.next = left;
                left = left.next;
                temp = temp.next;
            }
            else{
                temp.next = right;
                right = right.next;
                temp = temp.next;
            }
        }

        while (left != null) {
            temp.next = left;
            left = left.next;
            temp = temp.next;
        }
        while (right != null) {
            temp.next = right;
            right = right.next;
            temp = temp.next;
        }

        return MergeLL.next;// return the sorted head
    }     
    public static Node mergeSort(Node heading) {
    // after repeated breaking one or zero nodes remain
        if (heading == null || heading.next == null) {
            return heading;
        }
        Node middle = Mergemiddle(heading);
        Node rightHead = middle.next;
        middle.next = null;

        Node newleft  = mergeSort(heading);//for left halve
        Node newright = mergeSort(rightHead);//for right halve

        return merge(newleft,newright);//return the sorted head
    }        

//46. Add two numbers
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(-1);
        ListNode temp = result;
        int carry = 0;

        while (l1 != null || l2 != null) {
            int sum = carry;// add the last carry

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            // extract two digits
            carry = sum / 10;// quotient or 0(if the num is<divisor)
            sum = sum % 10;// remainder or that num(if the num is<divisor)
            temp.next = new ListNode(sum);// add to result
            temp = temp.next;
        }
        if (carry == 1) {// carry can only be 0 or 1
            temp.next = new ListNode(carry);
        }
        return result.next;
    }

//47. flatten a multilevel doubly linked list
    public Node flatten(Node head) {
        if (head == null) {
            return head;
        }
        Node curr = head;
        while (curr != null) {
            if (curr.child != null) {// if a node has a child
            //flatten the child node by attaching them linearly to curr node
                Node next = curr.next;// store curr.next for future
                curr.next = flatten(curr.child);// recursion
                curr.next.prev = curr;
                curr.child = null;// now make its child null after flattening

                while (curr.next != null) {// find the tail
                    curr = curr.next;
                }
                if (next != null) {// then attach the tail to next
                    curr.next = next;
                    next.prev = curr;
                }
            }

            curr = curr.next;
        }
        return head;
    }    

//48. copy list with random pointer
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Node curr = head;
        while (curr != null) {// add duplicates in between the originals
            Node New = new Node(curr.val);
            New.next = curr.next;
            curr.next = New;
            curr = New.next;
        }
        curr = head;
        while (curr != null) {// copy the random ptr seq between duplicates
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }
        curr = head;
        Node newhead = head.next;
        Node newcurr = newhead;
        while (curr != null) {// break the duplicate from original
            curr.next = newcurr.next;
            curr = curr.next;
            if (curr != null) {
                newcurr.next = curr.next;
                newcurr = newcurr.next;
            }
        }
        return newhead;// return the duplicate head
    }  

//49. reverse nodes in k group
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        for (int i = 0; i < k; i++) {// check if k nodes exists
            if (temp == null) {
                return head;
            }
            temp = temp.next;
        }
        // recursively reverse the rest of the LL, and return the new head
        ListNode remainingHead = reverseKGroup(temp, k);

        temp = head;// now attach the the curr k group in reverse to the new head
        for (int i = 0; i < k; i++) {
            ListNode next = temp.next;
            temp.next = remainingHead;
            remainingHead = temp;
            temp = next;
        }
        return remainingHead;// this becomes the new head
    }    

//50. delete node in a linked list
    public void deleteNode(ListNode node) {
        ListNode prev = null;
        while (node != null && node.next != null) {
            node.val = node.next.val;
            prev = node;
            node = node.next;
        }
        prev.next = node.next;// delete the last duplicate node
    }    

//51. odd even linked list
    public ListNode oddEvenList(ListNode head) {
        ListNode oddHead = new ListNode(-1);
        ListNode evenHead = new ListNode(-1);
        ListNode odd = oddHead;
        ListNode even = evenHead;
        ListNode temp = head;
        int i = 1;
        while(temp != null){
            if(i%2 == 0){// for even
                even.next = temp;
                even = temp;
            }else{// for odd
                odd.next = temp;
                odd = temp;
            }
            temp = temp.next;
            i++;
        }
        even.next = null;
        odd.next = evenHead.next;// attach even next to odd
        return oddHead.next;
    }    

//52. merge k sorted lists
    public ListNode merge(ListNode head1, ListNode head2) {
        ListNode tempNode = new ListNode(-1);
        ListNode temp = tempNode;
        while (head1 != null && head2 != null) {
            if (head1.val <= head2.val) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return tempNode.next;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        int last = lists.length - 1;
        while (last != 0) {
            int i = 0, j = last;// divide & conqure merge with 2 pointers
            while (i < j) {
                lists[i] = merge(lists[i], lists[j]);
                i++;
                j--;
                if (i >= j)
                    last = j;
            }

        }
        return lists[0];

    }

//stack & queue
//53. valid parenthesis
    public boolean isPair(char a , char b){
        if(a== '(' && b== ')'){
            return true;
        }else if(a=='{' && b== '}'){
            return true;
        }else if(a== '[' && b== ']'){
            return true;
        }else{
            return false;
        }
    }
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){// if opening push
                st.push(ch);
            }else{
            // if closing appears first or its not making pair    
                if(st.isEmpty() || !isPair(st.peek(),ch)){
                    return false;
                }else{
                    st.pop();
                }
            }
        }
        if(st.isEmpty()){
            return true;
        }else{
            return false;
        }
    }    

//54. Implement queue using stacks
    class StackQueue{
    java.util.Stack<Integer> s1 = new java.util.Stack<>();
    java.util.Stack<Integer> s2 = new java.util.Stack<>();

    boolean isEmpty(){
        return s1.isEmpty();
    }

    void enqueue(int data){ // just enqueue takes O(n)
        if (isEmpty()) {
            s1.push(data);
        }
        else{
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            s1.push(data);

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }
    }

    int dequeue(){
        if (isEmpty()) {
            System.out.println("queue is empty");
            return -1;
        }
        return s1.pop();
    }

    int peek(){
        if (isEmpty()) {
            System.out.println("queue is empty");
            return -1;
        }
        return s1.peek();
    }
}

//55. next greater element I
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int result[] = new int[nums1.length];
        HashMap<Integer,Integer> h1 = new HashMap<>();// to store num->next greater mapping
        Stack<Integer> s1 = new Stack<>();

        for(int i=nums2.length-1 ; i>=0 ; i--){
            int num = nums2[i];
            while(!s1.isEmpty() && num>=s1.peek()){
                s1.pop();
            }
            if(s1.isEmpty()){
                h1.put(num,-1);
            }else{
                h1.put(num,s1.peek());
            }
            s1.push(num);
        }
        for(int i = 0 ; i<nums1.length ; i++){// just fill the array according to mapping
            result[i] = h1.get(nums1[i]);
        }
        return result;
    }

//56. Next greater element II
    public int[] nextGreaterElements(int[] nums) {
        int result[] = new int[nums.length];
        int N = nums.length; 
        Stack<Integer> s1 = new Stack<>();
        for(int i=(2*N)-1 ; i>=0 ; i--){
            while(!s1.isEmpty() && nums[i%N]>=s1.peek()){
                s1.pop();
            }
            if(i<N){// calculate result for original elements
                if(s1.isEmpty()){
                    result[i] = -1;
                }else{
                    result[i] = s1.peek();
                }
            }
            s1.push(nums[i%N]);
        }
        return result;
    }    

//57. Largest rectangle in histogram
    public int[] NextSmallerRight(int[] heights) {
        int result[] = new int[heights.length];
        Stack<Integer> s1 = new Stack<>();
        for (int i = heights.length - 1; i >= 0; i--) {
            while (!s1.isEmpty() && heights[i] <= heights[s1.peek()]) {
                s1.pop();
            }
            if (s1.isEmpty()) {
                result[i] = heights.length;
            } else {
                result[i] = s1.peek();
            }
            s1.push(i);
        }
        return result;
    }

    public int[] NextSmallerLeft(int[] heights) {
        int result[] = new int[heights.length];
        Stack<Integer> s1 = new Stack<>();
        for (int i = 0; i < heights.length; i++) {
            while (!s1.isEmpty() && heights[i] <= heights[s1.peek()]) {
                s1.pop();
            }
            if (s1.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = s1.peek();
            }
            s1.push(i);
        }
        return result;
    }

    public int largestRectangleArea(int[] heights) {
        int right[] = NextSmallerRight(heights);// smallest in right
        int left[] = NextSmallerLeft(heights);// smallest in left
        int result = Integer.MIN_VALUE;
        for (int i = 0; i < heights.length; i++) {
            int height = heights[i];
            int width = right[i] - left[i] - 1;
            result = Math.max(result, (height * width));
        }
        return result;
    }    

//58. design circular queue
    class ArrayCircularQueue {
    int size;
    int front = -1;
    int rear = -1;
    int arr[];

ArrayCircularQueue(int n){
    size = n;
    arr = new int[size];
}    

boolean isEmpty(){
    return (front == -1 && rear ==-1);
}

boolean isFull(){
    return (rear+1)%size == front;
}

void enqueue(int val){
    if (isFull()) {
        System.out.println("queue is full");
    }
    if (front == -1) { // for 1st element push
        front = 0;
    }
    rear = (rear+1)%size; // circular increment
    arr[rear] = val;
}

int dequeue(){
    if (isEmpty()) {
        System.out.println("queue is empty");
    }
    int val = arr[front];
    if (front == rear) {// for last element remove
        front = rear = -1;
    } else {
        front = (front+1)%size;
    }
    return val;

}

int peek(){
    if (isEmpty()) {
        System.out.println("queue is empty");
    }
    int val = arr[front];
    return val;
}
}

//59. Simplify Path
    public String simplifyPath(String path) {
        String arr[] = path.split("/");
        Stack<String> s1 = new Stack<>();
        for (String str : arr) {
            if (!str.equals(".") && !str.equals("..") && !str.equals("")) {
                s1.push(str);
            } else if (!s1.isEmpty() && str.equals("..")) {

                s1.pop();
            }
        }
        if (s1.isEmpty()) {
            return "/";
        } else {
            StringBuilder sp = new StringBuilder();
            for (String str : s1) {
                sp.append("/");
                sp.append(str);
            }
            return sp.toString();
        }
    }

//60. Implement stack using queues
    class MyStack {
    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {
        if (!q1.isEmpty()) {
            q1.add(x);
        } else {
            q2.add(x);
        }
    }

    public int pop() {
        if (empty()) {
            return -1;
        } else if (!q1.isEmpty()) {
            int x = 0;
            while (!q1.isEmpty()) {
                int top = q1.remove();
                if (q1.isEmpty()) {
                    x = top;
                    break;
                }
                q2.add(top);
            }
            return x;
        } else {
            int x = 0;
            while (!q2.isEmpty()) {
                int top = q2.remove();
                if (q2.isEmpty()) {
                    x = top;
                    break;
                }
                q1.add(top);
            }
            return x;
        }
    }

    public int top() {
        if (empty()) {
            return -1;
        } else if (!q1.isEmpty()) {
            int top = 0;
            while (!q1.isEmpty()) {
                top = q1.remove();
                q2.add(top);
            }
            return top;
        } else {
            int top = 0;
            while (!q2.isEmpty()) {
                top = q2.remove();
                q1.add(top);
            }
            return top;
        }
    }

    public boolean empty() {
        return q1.isEmpty() && q2.isEmpty();
    }
}    

//61. min stack
    class MinStack {
    Stack<Integer> s1;
    Stack<Integer> min;

    public MinStack() {
        s1 = new Stack<>();//keeps track of all
        min = new Stack<>();//keeps track of min vals
    }

    public void push(int value) {
        s1.push(value);
        if (min.isEmpty() || value <= min.peek()) {
            min.push(value);
        }
    }

    public void pop() {
        if (!s1.isEmpty()) {
            int value = s1.pop();
            if (!min.isEmpty() && value == min.peek()) {
                min.pop();
            }
        }

    }

    public int top() {
        return s1.isEmpty() ? -1 : s1.peek();
    }

    public int getMin() {
        return min.isEmpty() ? -1 : min.peek();
    }
}

//62. daily temperatures
    public int[] dailyTemperatures(int[] temperatures) {
        int result[] = new int[temperatures.length];
        Stack<Integer> s = new Stack<>();// stores indices
        for (int i = temperatures.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && temperatures[i] >= temperatures[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                result[i] = 0;
            } else {
                result[i] = s.peek() - i;
            }
            s.push(i);
        }
        return result;
    }

//63. Evaluate reverse polish notation(postfix notation)
    public int evalRPN(String[] tokens) {
        Stack<Integer> sk = new Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].equals("+")) {
                int a = sk.pop();
                int b = sk.pop();
                sk.push(b + a);
            } else if (tokens[i].equals("-")) {
                int a = sk.pop();
                int b = sk.pop();
                sk.push(b - a);
            } else if (tokens[i].equals("*")) {
                int a = sk.pop();
                int b = sk.pop();
                sk.push(b * a);
            } else if (tokens[i].equals("/")) {
                int a = sk.pop();
                int b = sk.pop();
                sk.push(b / a);
            } else {// if number, parse and push
                sk.push(Integer.parseInt(tokens[i]));
            }
        }
        return sk.peek();
    }    

//64. LRU cache
    class LRUCache {
    public class Node {
        int key, val;
        Node prev, next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.prev = null;
            this.next = null;
        }
    }

    Node head, tail;// using doubly Linked List and HashMap
    int capacity;
    HashMap<Integer, Node> h1 = new HashMap<>();

    public LRUCache(int capacity) {
        this.head = new Node(-1, -1);// most recent elements from head
        this.tail = new Node(-1, -1);// least recent elements from tail
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!h1.containsKey(key)) {
            return -1;
        } else {// get the value and remove and add to first
            Node n1 = h1.get(key);
            remove(n1);
            addFirst(n1);// as this is now most recent
            return n1.val;
        }
    }

    public void put(int key, int value) {
        if (h1.containsKey(key)) {// just update value wrt key
            Node n1 = h1.get(key);
            n1.val = value;
            remove(n1);
            addFirst(n1);

        } else {
            if (h1.size() == capacity) {// if full
                Node n = tail.prev;
                remove(n);// remove least recent from tail
                h1.remove(n.key);
            }
            Node n1 = new Node(key, value);
            h1.put(key, n1);// add new node after head
            addFirst(n1);
        }
    }

    private void remove(Node n1) {// utility funcs
        n1.prev.next = n1.next;
        n1.next.prev = n1.prev;
    }

    private void addFirst(Node n1) {
        Node next = head.next;
        head.next = n1;
        n1.prev = head;
        n1.next = next;
        next.prev = n1;
    }
}    

//65. Minimum Add to Make Parentheses Valid
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                st.push(ch);
            } else {
                if (!st.isEmpty() && st.peek() == '(') {// is opening,closing matches
                    st.pop();
                } else {// else push
                    st.push(ch);
                }

            }
        }
        return st.size();
    }

// ********************* see the queue part completely ********************************    

// Recursion & Backtracking
//66. Subsets
    public void subset(int nums[], List<List<Integer>> arr, List<Integer> al, int i) {
        if (i == nums.length) {
            arr.add(new ArrayList<>(al));
            return;
        }
        al.add(nums[i]);//returns true if success,so not passed directly
        subset(nums, arr, al, i + 1);// add
        al.remove(al.size() - 1);// backtrack because arraylist uses one copy for every recursive call ,not like strings
        subset(nums, arr, al, i + 1);// not add
    }
    //  public void subset(int nums[], List<List<Integer>> arr, List<Integer> al, int start) {
    //     arr.add(new ArrayList<>(al));
    //     for (int i = start; i < nums.length; i++) {
    //         al.add(nums[i]);// for this problem above is enough,but this is more efficient
    //         subset(nums, arr, al, i + 1);
    //         al.remove(al.size() - 1);
    //     }
    // }
    public List<List<Integer>> subsets(int[] nums) {// done all these because of ans in list
        List<List<Integer>> arr = new ArrayList<>();// contains our final ans
        List<Integer> al = new ArrayList<>();// stores intermediate subsets
        subset(nums, arr, al, 0);// auxiliary func
        return arr;
    }    

//67. Subsets II(includes duplicate elements in array)
// can filter redundant elements after sorting with hashsets,but this is more efficient
    public void subset(int nums[], List<List<Integer>> arr, List<Integer> al, int start) {
        arr.add(new ArrayList<>(al));
        for (int i = start; i < nums.length; i++) {// i==nums.length loop wouldn't run and return(implicit base case)
            if (i > start && nums[i] == nums[i - 1])// filtering duplicate elements,loop helps in it
                continue;
            al.add(nums[i]);
            subset(nums, arr, al, i + 1);// add
            al.remove(al.size() - 1);// backtrack
            // explicit dont add branch is not given loop handles that
        }

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> arr = new ArrayList<>();
        List<Integer> al = new ArrayList<>();
        Arrays.sort(nums);// sorting is required to find duplicates
        subset(nums, arr, al, 0);
        return arr;
    }    

//68. permutations/ also permutationsII which follows same modificaton from subsetsII
    public void recursion(List<Integer> listnums, List<List<Integer>> arr, List<Integer> al) {
        if (listnums.size() == 0) {
            arr.add(new ArrayList<>(al));
            return;
        }
        for (int i = 0; i < listnums.size(); i++) {
            List<Integer> newList = new ArrayList<>(listnums);//use newlist for removing element
            int val = newList.remove(i);
            al.add(val);
            recursion(newList, arr, al);// recurse
            al.remove(al.size() - 1);// backtrack
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> arr = new ArrayList<>();
        List<Integer> listnums = new ArrayList<>();
        for (int i : nums) {
            listnums.add(i);
        }
        recursion(listnums, arr, new ArrayList<>());
        return arr;
    }    

//69. N-Queens
    public boolean isSafe(char arr[][], int row, int col) {
        //vertically up
        for (int i = row - 1; i >= 0; i--) {
            if (arr[i][col] == 'Q')
                return false;
        }
        // left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (arr[i][j] == 'Q')
                return false;
        }
        // right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < arr[0].length; i--, j++) {
            if (arr[i][j] == 'Q')
                return false;
        }

        return true;
    }
    public void backtrack(List<List<String>> Listarr, char arr[][], int row, int n) {
        if (row == n) {
            List<String> temp = new ArrayList<>();
            for (int i = 0; i < arr.length; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < arr[0].length; j++) {
                    sb.append(arr[i][j]);
                }
                temp.add(sb.toString());
            }
            Listarr.add(temp);// copy the array chessboard to list chessboard
            return;
        }
        for (int i = 0; i < n; i++) {// traversing each col
            if (isSafe(arr, row, i)) {
                arr[row][i] = 'Q';// add
                backtrack(Listarr, arr, row + 1, n);//recurse to next row
                arr[row][i] = '.';// backtrack
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> Listarr = new ArrayList<>();
        char arr[][] = new char[n][n];// make char array chessboard to easily work on
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = '.';
            }
        }
        backtrack(Listarr, arr, 0, n);
        return Listarr;
    }    

//70. unique paths (just like grid ways)
    public int backtrack(int i, int j, int m, int n, int grid[][]) {
        if (i == (m - 1) && j == (n - 1)) {
            return 1;
        }
        if ((i >= m || j >= n)) {
            return 0;
        }
        if (grid[i][j] != -1) {//so we wont recompute
            return grid[i][j];
        }
        grid[i][j] = backtrack(i + 1, j, m, n, grid) + backtrack(i, j + 1, m, n, grid);
        return grid[i][j];
    }
    public int uniquePaths(int m, int n) {
        int grid[][] = new int[m][n];// normally exponential time complexity
        for (int i = 0; i < m; i++) {// but here we make grid to store intermediate results
            for (int j = 0; j < n; j++) {
                grid[i][j] = -1;
            }
        }
        return backtrack(0, 0, m, n, grid);
    }    

//71. unique paths II( like rat in a maze )
    public int backtrack(int i, int j, int m, int n, int obstacleGrid[][], int grid[][]) {
        if ((i >= m || j >= n) || (obstacleGrid[i][j] == 1)) {
            return 0;
        }
        if (i == (m - 1) && j == (n - 1)) {
            return 1;
        }
        if (grid[i][j] != -1) {// if we use the same given array, in obstacle 1, cant tell if its a stored val or not
            return grid[i][j];
        }
        grid[i][j] = backtrack(i + 1, j, m, n, obstacleGrid, grid) + backtrack(i, j + 1, m, n, obstacleGrid, grid);
        return grid[i][j];
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int grid[][] = new int[m][n];// normally exponential time complexity
        for (int i = 0; i < m; i++) {// but here we make grid to store intermediate results
            for (int j = 0; j < n; j++) {
                grid[i][j] = -1;
            }
        }
        return backtrack(0, 0, m, n, obstacleGrid, grid);
    }

//72. word search(like rat in a maze)
    public boolean backtrack(char board[][], String word, int i, int j, int index) {
        if (index == word.length())
            return true;
        if ((i < 0 || j < 0) || (i >= board.length || j >= board[0].length)) {
            return false;
        }
        if (board[i][j] != word.charAt(index)) {// this also returns false for visited cells
            return false;
        }
        char temp = board[i][j];
        board[i][j] = '-';
        boolean val = backtrack(board, word, i + 1, j, index + 1) ||
                backtrack(board, word, i, j + 1, index + 1) ||
                backtrack(board, word, i - 1, j, index + 1) ||
                backtrack(board, word, i, j - 1, index + 1);
        board[i][j] = temp;
        return val;

    }
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (backtrack(board, word, i, j, 0)) {// starting from any cell, ans can be found
                    return true;
                }
            }
        }
        return false;
    }    

//73. sudoku solver
    public boolean isSafe(char board[][], int row, int col, int num) {
        //same row
        for (int i = 0; i < board[0].length; i++) {
            if (board[row][i] == (char) (num + '0')) {
                return false;
            }
        }
        //same col
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == (char) (num + '0')) {
                return false;
            }
        }
        //same subgrid
        int srow = (row / 3) * 3;// formula
        int scol = (col / 3) * 3;

        for (int i = srow; i < srow + 3; i++) {
            for (int j = scol; j < scol + 3; j++) {
                if (board[i][j] == (char) (num + '0')) {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean sudoku(char arr[][],int row,int col) {
        //base case
        if (row == 9) {
            return true;
        }

        //work
        int nextrow = row; int nextcol = col+1;// calculating next row & col
        if (nextcol==9) {
           nextrow += 1;
           nextcol = 0; 
        }
        if (arr[row][col]!='.') { // if a digit already placed
            return sudoku(arr, nextrow, nextcol); // move next
        }
        for (int i = 1; i <=9 ; i++) { // try all digits in a particular position
            if (isSafeSudoku(arr,row,col,i)) {
                arr[row][col] = (char) (j + '0');// number to corresponding char
                if (sudoku(arr, nextrow, nextcol)) { // returning success if valid digit found
                    return true;
                }
                arr[row][col]='.'; //backtracking step
            } 
        }

        return false; // for any iteration if no valid digit found for position of this iteration
    }
    public void solveSudoku(char[][] board) {
        sudoku(board, 0, 0);
    }    

//74. letter combinations of a phone number
    public void combination(List<String> l1, String digits, StringBuilder ans, String arr[], int i) {
        if (i == digits.length()) {
            l1.add(ans.toString());
            return;
        }
        String mappedString = arr[((digits.charAt(i) - '0') - 1)];
        for (int j = 0; j < mappedString.length(); j++) {// traverse through each choice
            ans.append(mappedString.charAt(j));
            combination(l1, digits, ans, arr, i + 1);
            ans.deleteCharAt(ans.length() - 1);// taken stringBuilder, so backtracking
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> l1 = new ArrayList<>();
        String arr[] = { "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
        combination(l1, digits, new StringBuilder(""), arr, 0);
        return l1;
    }    

//75. tower of hanoi problem
    public static void ToH(int n,String source,String helper,String destination) {
        if (n == 1) {
            System.out.println("transfer "+n+" from "+source+" to "+destination);
            return;
        }
        ToH(n-1, source, destination, helper);
        System.out.println("transfer "+n+" from "+source+" to "+destination);
        ToH(n-1, helper, source, destination);
    }    

//76. combination sum
    public void backtrack(int candidates[], int target, int i, List<Integer> ans, HashSet<List<Integer>> s1) {
        if (target == 0) {// this sol, is not that efficient, just for core understanding
            s1.add(new ArrayList<>(ans));
            return;
        }
        if (i == candidates.length || target < 0)// target is always > 0
            return;

        ans.add(candidates[i]);// 3 choice for each number
        backtrack(candidates, target - candidates[i], i + 1, ans, s1);//add it in our ans and move to next
        backtrack(candidates, target - candidates[i], i, ans, s1);//add it ,but again do the same
        ans.remove(ans.size() - 1);
        backtrack(candidates, target, i + 1, ans, s1);//ignore it, move next
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> arr = new ArrayList<>();
        HashSet<List<Integer>> s1 = new HashSet<>();// in this,multiple sets of same ans can appear
        backtrack(candidates, target, 0, new ArrayList<>(), s1);// so using hashset
        for(List<Integer> val : s1){
            arr.add(val);
        }
        return arr;
    }
    public void backtrack(int candidates[], int target, int start, List<Integer> ans, List<List<Integer>> arr) {
        if (target == 0) {// this one is a efficient sol
            arr.add(new ArrayList<>(ans));
            return;
        }
        if (target < 0)
            return;

        for (int i = start; i < candidates.length; i++) {// this loop reflects our 3 choices implicitly
            ans.add(candidates[i]);
            backtrack(candidates, target - candidates[i], i, ans, arr);
            ans.remove(ans.size() - 1);

        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> arr = new ArrayList<>();// this one doesn't need a hashset at all
        backtrack(candidates, target, 0, new ArrayList<>(), arr);
        return arr;
    }

//77. combination sum II( no reuse allowed of same numbers )
    public void backtrack(int candidates[], int target, int start, List<Integer> ans, List<List<Integer>> arr) {
        if (target == 0) {
            arr.add(new ArrayList<>(ans));
            return;
        }
        if (target < 0)
            return;

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1])// skip duplicate inputs
                continue;
            ans.add(candidates[i]);
            backtrack(candidates, target - candidates[i], i + 1, ans, arr);// only i+1, no reuse allowed
            ans.remove(ans.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);// duplicate inputs appear, sort the array
        List<List<Integer>> arr = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), arr);
        return arr;
    }    

//78. combination sum III(similar conditions as above + candidates are from 1-9,each ans is of size k)
    public void backtrack(int candidates[], int k, int target, int start, List<Integer> ans, List<List<Integer>> arr) {
        if (target == 0 && ans.size() == k) {// ans is of size k
            arr.add(new ArrayList<>(ans));
            return;
        }
        if (target < 0)
            return;

        for (int i = start; i < candidates.length; i++) {
            ans.add(candidates[i]);
            backtrack(candidates, k, target - candidates[i], i + 1, ans, arr);// only i+1, no reuse allowed
            ans.remove(ans.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        int candidates[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        List<List<Integer>> arr = new ArrayList<>();
        backtrack(candidates, k, n, 0, new ArrayList<>(), arr);
        return arr;
    }    

//79. restore ip addresses
    public boolean isValid(String str) {
        if (str.charAt(0) == '0')// no leading zeros
            return false;
        if (Integer.parseInt(str) > 255)// num between dots should be < 255
            return false;

        return true;
    }//     its a fairly inefficient sol, but others are too complicated
    public void recursion(List<String> result, String s, int parts, String ans, int i) {
         if (parts == 4 && i >= s.length()) {// 4 parts in a ip address and input string should be completely traversed
            result.add(new String(ans.substring(0, ans.length() - 1)));
            return;
        }
        // 3 choices
        if (i + 1 <= s.length())// if its going out of bounds
            recursion(result, s, parts + 1, ans + s.charAt(i) + ".", i + 1);// take 1 digit from i

        if (i + 2 <= s.length() && isValid(s.substring(i, i + 2)))
            recursion(result, s, parts + 1, ans + s.substring(i, i + 2) + ".", i + 2);// take 2

        if (i + 3 <= s.length() && isValid(s.substring(i, i + 3)))
            recursion(result, s, parts + 1, ans + s.substring(i, i + 3) + ".", i + 3);// take 3
    }
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        recursion(result, s, 0, "", 0);
        return result;
    }  

//80. partition equal subset sum(though its a dp question, doing it in recursion)(similar to combination sum)
    public boolean recursion(int nums[], int target, int i) {
        if (target == 0) {
            return true;
        }
        if (i >= nums.length || target < 0)
            return false;

        boolean include = recursion(nums, target - nums[i], i + 1);
        boolean exclude = recursion(nums, target, i + 1);
        return include || exclude;
    }
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i : nums)
            sum += i;
        if ((sum % 2) != 0)// if sum is odd, then we can never break the array in two subsets
            return false;
        int target = sum / 2;
        return recursion(nums, target, 0);// the question reduces to if any subsetsum==target exists in the array
    }    

//81. partiiton to k equal sum subsets(similar to above but, k equal sum subsets)
    public boolean backtrack(int nums[],int k,int bucketnum,int bucketsum,int target,int i,boolean visited[]){
        if(bucketnum == k){// all buckets are filled
            return true;
        }
        if(bucketsum == target){// if a bucket is filled, move to next
          return backtrack(nums,k,bucketnum+1,0,target,0,visited);
        }
        if(bucketsum>target || i>=nums.length){
            return false;
        }
       if(visited[i] == true){// one num can't be part of morethan one bucket
       return backtrack(nums,k,bucketnum,bucketsum,target,i+1,visited);// goto next elemnt
       }else{
        visited[i] = true;
        bucketsum+=nums[i];
        boolean add = backtrack(nums,k,bucketnum,bucketsum,target,i+1,visited);//add elemnt in bucketandMoveNext

        visited[i] = false;// backtrack
        bucketsum-=nums[i];
        boolean dontadd = backtrack(nums,k,bucketnum,bucketsum,target,i+1,visited);//skip and MoveNext

        return add||dontadd;
       }
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int i : nums) sum += i;
        if (sum % k != 0) return false;
        int target = sum / k;// here instead of giving each num a choice to get into diff buckets
        // we are giving each bucket a choice to include each num
        return backtrack(nums, k, 0, 0, target, 0, new boolean[nums.length]);
    }  

//81. flood fill
    public void recursion(int[][] image, int sr, int sc, int color, boolean visited[][], int originalColor) {
        if ((sr < 0 || sc < 0) || (sr >= image.length || sc >= image[0].length)//out of bounds
             || (image[sr][sc]) != originalColor || (visited[sr][sc] == true)) {//already visited or diff color appears
            return;
        }

        visited[sr][sc] = true;// so that we dont visit the same pixel again
        image[sr][sc] = color;

        recursion(image, sr + 1, sc, color, visited, originalColor);
        recursion(image, sr - 1, sc, color, visited, originalColor);
        recursion(image, sr, sc - 1, color, visited, originalColor);
        recursion(image, sr, sc + 1, color, visited, originalColor);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        recursion(image, sr, sc, color, new boolean[image.length][image[0].length], image[sr][sc]);
        return image;
    }

//82. palindrome partitioning
    public boolean isPalindrome(String str) {
        for (int i = 0, j = str.length() - 1; i <= j; i++, j--) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }
        return true;
    }
    public void backtrack(String s, List<List<String>> arr, List<String> ans) {
        if (s.length() == 0) {// if 2nd halve is empty
            arr.add(new ArrayList<>(ans));
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            String sub = s.substring(0, i + 1);
            if (isPalindrome(sub)) {// if the 1st halve is a palindrome
                ans.add(sub);
                backtrack(s.substring(i + 1), arr, ans);// and recurse with the 2nd halve
                ans.remove(ans.size() - 1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> arr = new ArrayList<>();
        backtrack(s, arr, new ArrayList<>());
        return arr;
    }    

// HashMap and sets
//83. continuous subarray sum
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int sum = 0;
        h1.put(0, -1);// if subarray starts at first idx(if we store its idx as 0)
        for (int i = 0; i < nums.length; i++) {
            sum = (sum + nums[i]) % k;
            if (h1.containsKey(sum)) {
                if (i - h1.get(sum) >= 2) {// length > 1
                    return true;
                }
            } else {
                h1.put(sum, i);//(then we have to put i+1 as value)
            }
        }
        return false;
    }    

//84. contiguous array
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int result = 0;
        int sum = 0;
        h1.put(0, -1);
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0)//when 0 comes, behave like it's -1
                sum--;
            else
                sum++;
            if (h1.containsKey(sum)) {
                result = Math.max(result, i - h1.get(sum));
            } else {
                h1.put(sum, i);
            }
        }
        return result;
    }    

//85. longest consecutive sequence
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)// for empty array
            return 0;
        HashSet<Integer> h1 = new HashSet<>();
        int length = 1;// if array is not empty, 1 element will always remain
        for (int i = 0; i < nums.length; i++) {
            h1.add(nums[i]);
        }
        for (int i : h1) {// iterate through the set, not the original array
            if (!h1.contains(i - 1)) {// if prev elm not in the set(it's the start of a seq)
                int templength = 1;// start counting length including the curr one
                int num = i;
                while (h1.contains(num + 1)) {// count the seq
                    templength++;
                    num++;
                }
                length = Math.max(length, templength);// update the length
            }
        }
        return length;
    }    

//86. Top k frequent words
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> h1 = new HashMap<>();
        for (String str : words) {// map the words to their frequency
            h1.put(str, h1.getOrDefault(str, 0) + 1);
        }
        PriorityQueue<String> pq = new PriorityQueue<>((s1, s2) -> {// custom comparator func, min heap
            int s1Count = h1.get(s1);
            int s2Count = h1.get(s2);
            if (s1Count == s2Count)// if count same, sort the words in lexicographic order
                return s2.compareTo(s1);// means reverse lexicographic order (so "zebra" comes before "apple")(its not the same as of comparable interface)
            return s1Count - s2Count;// else based on count
        });

        for (String i : h1.keySet()) {
            pq.add(i);
            if (pq.size() > k)// k words needed
                pq.poll();// in pq we can only delete from head, thats why we kept it reversely sorted
        }
        List<String> result = new ArrayList<>();
        while (!pq.isEmpty())
            result.add(pq.poll());
        Collections.reverse(result);// in pq the order was reverse to what needed
        return result;

    }    

//87. Top k frequent Elements (can also be done by above method)(but its more efficient O(n))
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        List<Integer> arr[] = new List[nums.length + 1];// array of buckets(lists)
        for (int i : nums) {
            h1.put(i, h1.getOrDefault(i, 0) + 1);
        }
        for (int i : h1.keySet()) {
            int freq = h1.get(i);
            if (arr[freq] == null) {
                arr[freq] = new ArrayList<>();
            }
            arr[freq].add(i);// elemnts with common freq, add in the same bucket
        }

        int result[] = new int[k];
        int count = 0;
        for (int i = arr.length - 1; i >= 0 && count < k; i--) {// traverse the bucket array from reverse and fill
            if (arr[i] != null) {
                for (Integer num : arr[i]) {
                    result[count++] = num;
                }
            }
        }

        return result;

    }    

//88. Subarrays with K Different Integers (see sliding window portion for better understanding of this problem)
    public int utility(int[] nums, int n) {// gives no of subarrays <= n
        HashMap<Integer, Integer> h1 = new HashMap<>();
        int right = 0;
        int left = 0;
        int count = 0;

        while (right < nums.length) {
            int num = nums[right];
            h1.put(num, h1.getOrDefault(num, 0) + 1);

            while (h1.size() > n) {
                int leftnum = nums[left];
                h1.put(leftnum, h1.get(leftnum) - 1);
                if (h1.get(leftnum) == 0) {
                    h1.remove(leftnum);
                }
                left++;
            }
            count = count + (right-left+1);// add all the possible subarrays generated by adding this elm
            right++;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return utility(nums,k)-utility(nums,k-1); // this gives num of subarrays == k
    }

//89. Contains Duplicate II
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> h1 = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (h1.contains(nums[i]))// if a duplicate arrives
                return true;
            h1.add(nums[i]);
            if (h1.size() > k) {// keep the size == k
                h1.remove(nums[i - k]);// so remove the oldest elemnt from set
            }
        }
        return false;
    }

//90. Contains Duplicate
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> h1 = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (h1.contains(nums[i]))
                return true;
            h1.add(nums[i]);
        }
        return false;
    }
    
//91. Ransom Note
    public boolean canConstruct(String ransomNote, String magazine) {
        int Ransomarr[] = new int[26];
        int Magazinearr[] = new int[26];
        for (int i = 0; i < ransomNote.length(); i++) {
            Ransomarr[ransomNote.charAt(i) - 'a']++;
        }
        for (int i = 0; i < magazine.length(); i++) {
            Magazinearr[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < Magazinearr.length; i++) {// see if ransomnote contains in magazine
            if (Ransomarr[i] > Magazinearr[i]) {// if any frequency is higher than that of magazine
                return false;
            }
        }
        return true;
    }    

//92. Isomorphic Strings
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length())
            return false;
        HashMap<Character, Character> sTot = new HashMap<>();
        HashMap<Character, Character> tTos = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char sc = s.charAt(i);
            char tc = t.charAt(i);
            if (sTot.containsKey(sc) && sTot.get(sc) != tc) {// check forward mapping uniqueness(s to t)
                return false;
            }
            if (tTos.containsKey(tc) && tTos.get(tc) != sc) {// check reverse mapping uniqueness(t to s)
                return false;
            }
            sTot.put(sc, tc);// store the mappings
            tTos.put(tc, sc);
        }
        return true;
    }    

// Greedy Algorithm
//93. Non-overlapping Intervals (modified activity selection)
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));// Comparator.comparingInt(o -> o[1]) is slow, also safer than (a,b) -> a[1] - b[1]
        int len = intervals.length;
        int maxActivites = 1;
        int lastend = intervals[0][1];
        for (int i = 1; i < len; i++) {
            if (lastend <= intervals[i][0]) {
                maxActivites++;
                lastend = intervals[i][1];
            }
        }

        return len - maxActivites;
        // this returns minimum number of intervals you need to remove, to make the rest of the intervals non-overlapping.
    }

//94. Fractional knapsack
    public static void knapsack(int value[],int weight[],int knapsack){
        // 1st col-idx , 2nd col-ratio
        double arr[][] = new double[value.length][2];
        for(int i=0 ; i<arr.length ; i++){
            arr[i][0] = i;
            arr[i][1] = (double)value[i]/weight[i];
        }
        // sorting in ascending order
        Arrays.sort(arr,(a,b)->Double.compare(a[1],b[1]));

        double RecievedVal = 0;
        // reversing the loop to get the large ratios first
        for(int i=arr.length-1 ; i>=0 ; i--){
            int idx = (int)arr[i][0];

            if(knapsack>=weight[idx]){
                RecievedVal+=value[idx];
                knapsack-=weight[idx];

            }else if(knapsack>0){
                RecievedVal+=arr[i][1]*knapsack;
                knapsack=0;
            }
        }
        System.out.println(RecievedVal);
    }

//95. Maximum Ice Cream Bars
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int tempcoin = coins;
        int count = 0;

        for (int i = 0; i < costs.length; i++) {
            if (tempcoin >= costs[i]) {// if remaining coin is greater than or equal to current cost
                count++;// then only take that ice cream
                tempcoin -= costs[i];
            }
        }
        return count;
    }    

//96. Indian coins
    public static void Indian(int amount) {
        Integer coins[] = {1,2,5,10,20,50,100,500,2000};
        // to use reverseorder() we must use type 'Integer'
        Arrays.sort(coins,Comparator.reverseOrder());
        
        int count = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < coins.length; i++) {
            if(amount>=coins[i]){
                count++;
                arr.add(coins[i]);
                amount-=coins[i];
            }
        }
        System.out.println(count);
    }    

//97. Job Sequencing Problem
// We have an array of jobs where every job has a deadline and associated profit if the job is
// finished before the deadline. It is also given that every job takes a single unit of time, so the
// minimum possible deadline for any job is 1. Maximize the total profit if only one job can be
// scheduled at a time. 
    static class job {
    char id;
    int deadline; int profit;
    job(char id,int deadline,int profit){
       this.id = id;
       this.deadline = deadline;
       this.profit = profit;
    }    }

    public static void main(job jobs[]) {
        Arrays.sort(jobs,(a,b)->b.profit-a.profit);
        
        int maxdeadline = Integer.MIN_VALUE;
        for (int i = 0; i < jobs.length; i++) {
            if (maxdeadline<jobs[i].deadline) {
                maxdeadline = jobs[i].deadline;
            }
        }

        char jobschedule[] = new char[maxdeadline];
        for (int i = 0; i < jobschedule.length; i++) {
         jobschedule[i] = '-';
        }
        
        int profit = 0;
        for (int i = 0; i < jobs.length; i++) {
            job currjob = jobs[i];
            for(int j=currjob.deadline ; j>=0 ; j--){//from curr deadline to 0

                if (jobschedule[j]=='-') {// if we find a place in between
                    jobschedule[i] = currjob.id;// occupy that place
                    profit+= currjob.profit;// collect the profit
                    break;// avoid further iteration
                }
            }
        }

        System.out.println(profit);
    }

//98. Minimum Number of Arrows to Burst Balloons
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));//use compare, its more safe
        int count = 1;// count the 1st overlapping set
        int lastend = points[0][1];// start a overlapping set with first balloon
        for (int i = 1; i < points.length; i++) {
            if (lastend < points[i][0]) {// if we find a non overlapping balloon
                count++;// count an arrow
                lastend = points[i][1];// start a new overlapping set
            }
        }
        return count;
    }    

//99. Meeting Rooms II
    public int minMeetingRooms(int[] start, int[] end) {
		int arr[][] = new int[start.length + end.length][2];
		for (int i = 0 ; i<start.length ; i++) {
			arr[i][0] = start[i];// store start times with +1
			arr[i][1] = 1;
		}
		for (int i = 0 ; i<end.length ; i++) {
			int idx = i + start.length;
			arr[idx][0] = end[i];// and end times with -1
			arr[idx][1] = -1;
		}
		
		Arrays.sort(arr, (a, b)-> {
			if (a[0] == b[0]) {// if start and end times are same then, put -1 first, then +1
				return Integer.compare(a[1], b[1]);
			}
			return Integer.compare(a[0], b[0]);
		});
		
		int count = 0;
		int tempcount = 0;
		for (int i = 0 ; i<arr.length ; i++) {
			tempcount += arr[i][1];
			count = Math.max(count, tempcount);// count max overlap
		}
		return count;
	} 

//100. Best Time to Buy and Sell Stock
    public int maxProfit(int[] prices) {
        int maxprofit = 0;
        int buyprice = Integer.MAX_VALUE;
        for (int i = 0; i < prices.length; i++) {
            if (buyprice < prices[i]) { //condition for profit
                int temprofit = prices[i] - buyprice;
                maxprofit = Math.max(maxprofit, temprofit); //calculating the max profit among all
            } else {
                buyprice = prices[i]; // if not then buy at that price
            }
        }
        return maxprofit;
    }    

//101. Best Time to Buy and Sell Stock II
    public int maxProfit(int[] prices) {
        int maxprofit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {// just see two days at a time
                maxprofit += prices[i] - prices[i - 1];// if there is profit, book it
            }
        }
        return maxprofit;
    }    

//102. Jump Game
    public boolean canJump(int[] nums) {
        int lastIdx = nums.length - 1;
        for (int i = nums.length - 2; i >= 0; i--) {// start from 2nd last idx
            if (i + nums[i] >= lastIdx) {// if we can reach last idx
                lastIdx = i;// update it with that idx
            }
        }
        return lastIdx == 0;// if it reaches 0 idx, return true
    }

//103. Jump Game ii
    public int jump(int[] nums) {
        if (nums.length == 1)
            return 0;

        int end = nums.length - 1;
        int lastidx = 0;
        int coverage = 0;
        int jump = 0;

        for (int i = 0; i < nums.length; i++) {
            coverage = Math.max(coverage, i + nums[i]);// extending the max coverage from each window

            if (i == lastidx) {// if we traversed the window
                lastidx = coverage;// extend the window
                jump++;
            }

            if (lastidx >= end) {// if we can reach end, in our new window
                return jump;
            }
        }
        return jump;
    }

//104. Assign Cookies
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);// sort both in ascending order
        Arrays.sort(s);
        int maxchild = 0;// acts as an idx and count, both
        for (int i = 0; i < s.length; i++) {// traverse both arrays together
            if (s[i] >= g[maxchild]) {// if can assign
                maxchild++;// increase the count
            }
            if (maxchild > g.length - 1)// if childrens are finished
                break;
        }
        return maxchild;
    }    

//105. Gas Station
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalgas = 0;
        int totalcost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalgas += gas[i];
            totalcost += cost[i];
        }
        if (totalgas < totalcost)// it means that sol does not exists
            return -1;

        int startidx = 0;
        int tank = 0;

        for (int i = 0; i < gas.length; i++) {
            tank += gas[i] - cost[i];

            if (tank < 0) {// if a station does not have enough gas
                tank = 0;// reset the tank
                startidx = i + 1;// make the next idx as the startidx
            }
        }
        return startidx;
    }    

//106. Largest Number
    public String largestNumber(int[] nums) {
        String arr[] = new String[nums.length];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }
        
        // comparator works only on objects, not primitives, so cant directly sort
        // in 2d array, it is array of array objects, so its right
        Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));// decending order// it sorts by lexicographical order

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
        }
        return sb.charAt(0) == '0' ? "0" : sb.toString();// if first char is 0 then its 0 only(not 00 or 000)
    }

//107. Candy (there is a sol with o(1) space complexity-> but its a little tuff🥲)
    public int candy(int[] ratings) {
        int arr[] = new int[ratings.length];
        arr[0] = 1;
        for (int i = 1; i < arr.length; i++) {// left pass
            if (ratings[i - 1] < ratings[i]) {
                arr[i] = arr[i - 1] + 1;
            } else {
                arr[i] = 1;
            }
        }
        for (int i = arr.length - 2; i >= 0; i--) {// right pass
            if (ratings[i] > ratings[i + 1]) {// but here we're updating it in the same array
                arr[i] = Math.max(arr[i], arr[i + 1] + 1);
            }
        }
        int candies = 0;
        for (int i = 0; i < ratings.length; i++) {// total
            candies += arr[i];
        }
        return candies;
    }    

//108. Split Array into Consecutive Subsequences
    public boolean isPossible(int[] nums) {
        HashMap<Integer, Integer> availability = new HashMap<>();
        HashMap<Integer, Integer> vacancy = new HashMap<>();

        for (int i : nums) {// fill the main map
            availability.put(i, availability.getOrDefault(i, 0) + 1);
        }

        for (int i = 0; i < nums.length; i++) {
            int curr = nums[i];
            if (availability.get(curr) <= 0) {// if not available, move to the next
                continue;
            }
            if (vacancy.getOrDefault(curr, 0) > 0) {// if any existing group wants it
                availability.put(curr, availability.getOrDefault(curr, 0) - 1);
                vacancy.put(curr, vacancy.getOrDefault(curr, 0) - 1);

                vacancy.put(curr + 1, vacancy.getOrDefault(curr + 1, 0) + 1);// put its next elm in the vacancy
            } else if (availability.getOrDefault(curr + 1, 0) > 0 && availability.getOrDefault(curr + 2, 0) > 0) {// if i,i+1,i+2 is available and any group doesn't wants i
                availability.put(curr, availability.getOrDefault(curr, 0) - 1);
                availability.put(curr + 1, availability.getOrDefault(curr + 1, 0) - 1);
                availability.put(curr + 2, availability.getOrDefault(curr + 2, 0) - 1);

                vacancy.put(curr + 3, vacancy.getOrDefault(curr + 3, 0) + 1);// put its next elm after the 3, in the vacancy
            } else {
                return false;
            }
        }
        return true;
    }    

// TREE
// see preorder,postorder,inorder traversal
//109. Binary Tree Level Order Traversal
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        List<List<Integer>> arr = new ArrayList<>();
        Queue<TreeNode> q1 = new LinkedList<>();
        q1.add(root);
        q1.add(null);// to mark the end of each level
        List<Integer> temp = new ArrayList<>();
        while (!q1.isEmpty()) {
            TreeNode i = q1.remove();
            if (i == null) {
                arr.add(temp);// add each level
                if (q1.isEmpty()) {// if all nodes traversed
                    return arr;
                } else {
                    temp = new ArrayList<>();// after each level, reset this
                    q1.add(null);
                }
            } else {
                temp.add(i.val);// add curr node to ans
                if (i.left != null) {// and its left,right
                    q1.add(i.left);
                }
                if (i.right != null) {
                    q1.add(i.right);
                }
            }
        }
        return arr;
    }    

//110. Maximum Depth of Binary Tree
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return Math.max(left, right) + 1;
    }    

//111. Diameter of Binary Tree
    public static class info {
        int dia; int height;
        info(int dia, int height) {
            this.dia = dia;
            this.height = height;
        }
    }
    public static info helper(TreeNode root) {
        if (root == null) {
            return new info(0, 0);
        }
        info left = helper(root.left);
        info right = helper(root.right);

        int height = Math.max(left.height, right.height) + 1;// calculate the height
        int selfdia = left.height + right.height + 1;// formula for diameter for each node
        int diameter = Math.max(selfdia, Math.max(left.dia, right.dia));// select the max
        return new info(diameter, height);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        return helper(root).dia - 1;// in leetcode, it was defined as no of edges, so....
    }    

//112. Same Tree
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {// base case
            return true;
        }
        if ((p == null && q != null) || (p != null && q == null)) {// 4 conditions
            return false;
        }
        if (!isSameTree(p.left, q.left)) {
            return false;
        }
        if (!isSameTree(p.right, q.right)) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return true;
    }    

//113. Lowest Common Ancestor of a Binary Search Tree
    public static Node Lca2(int n1,int n2,Node root) {// here we find the first ancestor/Node whose subtree has both n1,n2
        if (root == null || root.data == n1 || root.data == n2) {
            return root;
        }
        Node left = Lca2(n1,n2,root.left);//find target nodes in leftsubtree
        Node right = Lca2(n1, n2, root.right);//find right subtree
        if (left == null) {//anyone null, means the two are on other subtree
            return right;
        }
        if(right == null){
            return left;
        }
            return root;//if left and right both are not null
    }    

//114. Validate Binary Search Tree
    public static boolean helper(TreeNode root, TreeNode max, TreeNode min) {
        if (root == null) {// null node is also a bst
            return true;
        }
        if (min != null && root.val <= min.val) {// min < root < max
            return false;
        }
        if (max != null && root.val >= max.val) {// also duplicate vals are not allowed
            return false;
        }
        return helper(root.left, root, min) && helper(root.right, max, root);//if both left and right return true
    }
    public boolean isValidBST(TreeNode root) {
        return helper(root, null, null);
    }    

//115. Serialize and Deserialize Binary Tree
    // Encodes a tree to a single string.
    public static void helper1(TreeNode root, StringBuilder str) {
        if (root == null) {// storing preorder with "," as a delimeter-> "1,-2,3,*,*,42,5" so that multiple digit and -ve values can be stored also
            str.append("*,");// "*" denotes a null node
            return;
        }
        str.append(String.valueOf(root.val)).append(",");
        helper1(root.left, str);
        helper1(root.right, str);
    }

    public String serialize(TreeNode root) {
        StringBuilder str = new StringBuilder();
        helper1(root, str);
        return str.toString();
    }

    // Decodes your encoded data to tree.
    public static TreeNode helper2(String arr[], int idx[]) {// preorder to binary tree
        idx[0]++;
        if (arr[idx[0]].equals("*")) {
            return null;
        }
        TreeNode n1 = new TreeNode(Integer.parseInt(arr[idx[0]]));
        n1.left = helper2(arr, idx);
        n1.right = helper2(arr, idx);
        return n1;
    }
    public TreeNode deserialize(String data) {
        // idx as a static var can't be used in that problem due to restrictions
        // so we used a array with size 1
        // this is passed by reference, not by value. so the state would persist across recursive calls
        int idx[] = new int[] { -1 };
        String arr[] = data.split(",");// seperate the values between commas
        return helper2(arr, idx);
    }    

//116. Path Sum
    public boolean hasPathSum(TreeNode root, int targetSum) {// this targetsum val would not persist across rec calls, if it would we must do backtracking then
        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null) {//in leaf node if target==its val
            return targetSum == root.val ? true : false;
        }

        return hasPathSum(root.left, targetSum - root.val) || hasPathSum(root.right, targetSum - root.val);
    }    

//117. Path Sum II
    public static void helper(TreeNode root, int target, List<List<Integer>> arr, List<Integer> temp) {
        if (root == null) {
            return;
        }
        temp.add(root.val);
        if (root.left == null && root.right == null) {//in left node if target==its val
            if (target == root.val) {
                arr.add(new ArrayList<>(temp));// gotta create a new list, unless it will modify by the remaining recursion
            }
            temp.remove(temp.size() - 1);// for leaf node we have to add a backtracking step before returning
            return;
        }
        helper(root.left, target - root.val, arr, temp);
        helper(root.right, target - root.val, arr, temp);
        temp.remove(temp.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> arr = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(root, targetSum, arr, temp);
        return arr;
    }    

//118. Path Sum III
    public static void helper(TreeNode root, int target, HashMap<Long, Integer> h1, int count[], Long sum) {
        if (root == null) {
            return;
        }
        sum += root.val;
        if (h1.containsKey(sum - target)) {// if that subarray found
            count[0] += h1.get(sum - target);
        }
        h1.put(sum, h1.getOrDefault(sum, 0) + 1);// update the map
        helper(root.left, target, h1, count, sum);
        helper(root.right, target, h1, count, sum);
        if (h1.get(sum) == 0) {// also backtrack
            h1.remove(sum);
        } else {
            h1.put(sum, h1.get(sum) - 1);
        }
    }
    public int pathSum(TreeNode root, int targetSum) {
        int arr[] = new int[] { 0 };
        HashMap<Long, Integer> h1 = new HashMap<>();
        h1.put((long) 0, 1);// due to leetcode constraint, we're dealing the sum in long
        helper(root, targetSum, h1, arr, (long) 0);
        return arr[0];
    }    

//119. Sum Root to Leaf Numbers
    public static void helper(TreeNode root, int sum[], int num) {
        if (root == null) {
            return;
        }
        num = (num * 10) + root.val;// make the number along the way
        if (root.left == null && root.right == null) {// at the leaf node
            sum[0] += num;
        }
        helper(root.left, sum, num);
        helper(root.right, sum, num);
    }
    public int sumNumbers(TreeNode root) {
        int arr[] = new int[] { 0 };
        helper(root, arr, 0);
        return arr[0];
    }    

//120. Search in a Binary Search Tree
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null) {
            return null;
        }
        if (root.val == val) {
            return root;
        } else if (root.val > val) {// search in left
            return searchBST(root.left, val);
        } else {
            return searchBST(root.right, val);// search in right
        }
    }    

//121. Insert into a Binary Search Tree
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);// if root null, return the new node
        }
        if (root.val > val) {
            root.left = insertIntoBST(root.left, val);// add in left
        }
        if (root.val < val) {
            root.right = insertIntoBST(root.right, val);// add in right
        }
        return root;
    }    

//122. Delete Node in a BST
    public static TreeNode successor(TreeNode rightroot) {
        while (rightroot.left != null) {// find leftmost node
            rightroot = rightroot.left;
        }
        return rightroot;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return root;
        }
        if (root.val > key) {
            root.left = deleteNode(root.left, key);
        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null && root.right == null) {// no child
                return null;
            }
            if (root.left == null) {// one child
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {// both child
                TreeNode inorderSuccessor = successor(root.right);// left most node of right subtree
                root.val = inorderSuccessor.val;// update the val with it
                root.right = deleteNode(root.right, inorderSuccessor.val);// then delete the inorder successor from right subtree
            }
        }
        return root;
    }    

//123. Invert Binary Tree
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return root;
        }
        TreeNode left = invertTree(root.left);// make each subtree a mirror
        TreeNode right = invertTree(root.right);
        root.left = right;// swap subtrees
        root.right = left;
        return root;
    }    

//124. top view of a tree
    class TopviewInfo {
        Node n1;
        int HorizontalDistance;
    
        TopviewInfo(Node n1, int HorizontalDistance) {
            this.n1 = n1;
            this.HorizontalDistance = HorizontalDistance;
        }
    }
    public static void Topview(Node root) {
        if (root == null) {
            return;
        }
        java.util.Queue<TopviewInfo> q1 = new LinkedList<>();// for traversal
        java.util.HashMap<Integer, Integer> h1 = new HashMap<>();// for top view calculation
        q1.add(new TopviewInfo(root, 0));// root has 0 hd
        int min = 0;
        int max = 0;
        // same code as levelorder traversal, all calculations are happening simultaneously
        while (!q1.isEmpty()) {
            TopviewInfo t1 = q1.remove();
            if (t1 == null) {
                if (q1.isEmpty()) {
                    break;
                } else {
                    q1.add(null);
                }
            } else {
    
                if (!h1.containsKey(t1.HorizontalDistance)) {// if hd appears first time
    
                    h1.put(t1.HorizontalDistance, t1.n1.data);
                }
                if (t1.n1.left != null) {// add left and right tree in the queue
    
                    q1.add(new TopviewInfo(t1.n1.left, t1.HorizontalDistance - 1));// calculate the hd also
                    min = Math.min(min, t1.HorizontalDistance - 1);// max cannot be affected by left child
                }
                if (t1.n1.right != null) {
    
                    q1.add(new TopviewInfo(t1.n1.right, t1.HorizontalDistance + 1));
                    max = Math.max(max, t1.HorizontalDistance + 1);// same for min
                }
            }
    
        }
        for (int i = min; i <= max; i++) {// so that we can traverse the map in right order
            System.out.print(h1.get(i));
        }
    
    }    

//125. Convert Sorted Array to Binary Search Tree
    public static TreeNode helper(int nums[], int start, int end) {
        if (start > end) {
            return null;
        }
        int mid = start + (end - start) / 2;
        TreeNode root = new TreeNode(nums[mid]);// mid as root
        root.left = helper(nums, start, mid - 1);// left subtree = left of mid
        root.right = helper(nums, mid + 1, end);// right subtree = right of mid
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        return helper(nums, 0, nums.length - 1);
    }    

//126. Binary Tree Paths
    public static void helper(TreeNode root, List<String> arr, StringBuilder sb) {
        if (root == null) {
            return;
        }
        int length = sb.length();
        sb.append(String.valueOf(root.val));
        if (root.left == null && root.right == null) {// leaf node
            arr.add(sb.toString());// add to the list
        } else {
            sb.append("->");// ans was to be printed in ["1->2->5","1->3"] format
            helper(root.left, arr, sb);
            helper(root.right, arr, sb);
        }
        sb.setLength(length);// backtrack
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> arr = new ArrayList<>();
        helper(root, arr, new StringBuilder());
        return arr;
    }    

//127. Balanced Binary Tree
    public static int helper(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = helper(root.left);
        if (left == -1)// if any one subtree is height imbalanced
            return -1;
        int right = helper(root.right);
        if (right == -1)
            return -1;

        if (Math.abs(left - right) > 1)// else if currnode is imbalanced
            return -1;
        else {
            return Math.max(left, right) + 1;// else return height
        }
    }
    public boolean isBalanced(TreeNode root) {
        return helper(root) != -1;
    }    

//128. Kth Smallest Element in a BST
    static int ans = -1;
    public static void helper(TreeNode root, int k, int count[]) {
        if (root == null) {
            return;
        }
        helper(root.left, k, count);
        count[0]++;
        if (count[0] == k) {// return kth smallest
            ans = root.val;
            return;
        }
        helper(root.right, k, count);
    }
    public int kthSmallest(TreeNode root, int k) {
        int arr[] = new int[] { 0 };
        helper(root, k, arr);
        return ans;
    }   
    
//129. Symmetric Tree
    public static boolean helper(TreeNode n1, TreeNode n2) {
        if (n1 == null && n2 == null) {
            return true;
        }
        if ((n1 != null && n2 == null) || (n1 == null && n2 != null)) {
            return false;
        }
        if (n1.val != n2.val) {
            return false;
        }
        if (!helper(n1.left, n2.right)) {// left subtree is equal to right of other
            return false;
        }
        if (!helper(n1.right, n2.left)) {// right subtree is equal to left of other
            return false;
        }
        return true;
    }
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return helper(root.left, root.right);
    }

//130. Binary Tree Right Side View
    public List<Integer> rightSideView(TreeNode root) {// here we used a more easy implementation of levelorder traversal
        if (root == null)
            return new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        Queue<TreeNode> q1 = new LinkedList<>();
        q1.add(root);
        while (!q1.isEmpty()) {
            int size = q1.size();
            for (int i = 0; i < size; i++) {// traverses each level
                TreeNode n1 = q1.remove();
                if (i == size - 1) {// adds last element of each level(for left side view i==0)
                    arr.add(n1.val);
                }

                if (n1.left != null) {
                    q1.add(n1.left);
                }
                if (n1.right != null) {
                    q1.add(n1.right);
                }
            }
        }
        return arr;
    }    

//131. Bottom View of Binary Tree
    public static class BottomViewNode {
    Node n1;
    int hd;
    BottomViewNode(Node n1, int hd) {
      this.n1 = n1;
      this.hd = hd;
    }
  }
  public ArrayList<Integer> bottomView(Node root) {
    if (root == null)
      return new ArrayList<>();

    ArrayList<Integer> arr = new ArrayList<>();
    Queue<BottomViewNode> q1 = new LinkedList<>();
    HashMap<Integer, Integer> h1 = new HashMap<>();
    int max = 0;
    int min = 0;
    q1.add(new BottomViewNode(root, 0));
    while (!q1.isEmpty()) {
      BottomViewNode n = q1.remove();
      h1.put(n.hd, n.n1.data);// overwrite with the latest node with same hd

      if (n.n1.left != null) {
        q1.add(new BottomViewNode(n.n1.left, n.hd - 1));
        min = Math.min(min, n.hd - 1);
      }
      if (n.n1.right != null) {
        q1.add(new BottomViewNode(n.n1.right, n.hd + 1));
        max = Math.max(max, n.hd + 1);
      }
    }

    for (int i = min; i <= max; i++) {
      arr.add(h1.get(i));
    }
    return arr;
  }    

//132. Vertical traversal (without the same level sorting condition)
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        if (root == null)
            return new ArrayList<>();

        List<List<Integer>> arr = new ArrayList<>();
        Queue<VerticalNode> q1 = new LinkedList<>();
        HashMap<Integer, ArrayList<Integer>> h1 = new HashMap<>();
        int max = 0;
        int min = 0;
        q1.add(new VerticalNode(root, 0));
        while (!q1.isEmpty()) {
            VerticalNode n = q1.remove();
            if (h1.containsKey(n.hd)) {// if hd exists, then add in the existing list
                h1.get(n.hd).add(n.n1.val);
            } else {
                ArrayList<Integer> temp = new ArrayList<>();// else make new
                temp.add(n.n1.val);// then add
                h1.put(n.hd, temp);
            }

            if (n.n1.left != null) {
                q1.add(new VerticalNode(n.n1.left, n.hd - 1));
                min = Math.min(min, n.hd - 1);
            }
            if (n.n1.right != null) {
                q1.add(new VerticalNode(n.n1.right, n.hd + 1));
                max = Math.max(max, n.hd + 1);
            }
        }

        for (int i = min; i <= max; i++) {
            arr.add(h1.get(i));
        }
        return arr;
    }

//133. Binary Tree Zigzag Level Order Traversal
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        List<List<Integer>> arr = new ArrayList<>();
        Queue<TreeNode> q1 = new LinkedList<>();
        q1.add(root);
        boolean flag = false;
        while (!q1.isEmpty()) {
            int size = q1.size();
            List<Integer> temp = new ArrayList<>();
            Stack<Integer> s1 = new Stack<>();
            for (int i = 0; i < size; i++) {
                TreeNode n1 = q1.remove();

                if (flag == true) {// for reverse traversal first push all in that level in stack
                    s1.add(n1.val);
                } else {
                    temp.add(n1.val);
                }

                if (n1.left != null) {
                    q1.add(n1.left);
                }
                if (n1.right != null) {
                    q1.add(n1.right);
                }
            }
            flag = !flag;
            while (!s1.isEmpty()) {// then pop and add in the list
                temp.add(s1.pop());
            }
            arr.add(temp);
        }
        return arr;
    }    

//134. Construct Binary Tree from Preorder and Inorder Traversal
    public static TreeNode helper(int[] preorder, int inorder[], int index[], int left, int right, HashMap<Integer, Integer> h1) {
        if (left > right)// condition for null nodes
            return null;

        index[0]++;
        TreeNode root = new TreeNode(preorder[index[0]]);
        int currPos = h1.get(root.val);// find the idx of root in inorder
        root.left = helper(preorder, inorder, index, left, currPos - 1, h1);// left vals of root in inorder, would be in left subtree
        root.right = helper(preorder, inorder, index, currPos + 1, right, h1);// same for right
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int arr[] = new int[] { -1 };
        HashMap<Integer, Integer> h1 = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            h1.put(inorder[i], i);
        }
        return helper(preorder, inorder, arr, 0, inorder.length - 1, h1);
    }    

// heaps
//135. connect N ropes with minimum cost
    public static void Nropes(int ropes[]) {
        PriorityQueue<Integer> p = new PriorityQueue<>();
        for (int i = 0; i < ropes.length; i++) {
            p.add(ropes[i]);
        }
        int cost = 0;
        while (p.size() > 1) {
            int min1 = p.remove();
            int min2 = p.remove();
            cost += min1+min2;
            p.add(min1+min2);
        }
        System.out.println("Cost is:"+cost);
    }        

//136. Nearly Sorted (sort a k sorted array) (geeks for geeks)
    public void nearlySorted(int[] arr, int k) {
    // code here
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int index = 0;
    for (int i = 0; i < arr.length; i++) {
      if (pq.size() <= k) {
        pq.add(arr[i]); //then just add in the pq
      } else { // if > k
        arr[index++] = pq.remove(); // then first remove it and place it in its pos in  the array
        pq.add(arr[i]);// then add the curr elm in the pq
      }
    }

    while (!pq.isEmpty()) {// place the remaining pq elms in the array
      arr[index++] = pq.remove();
    }
  }    

//137. Find Median from Data Stream
    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;

    public MedianFinder() {
        min = new PriorityQueue<>();
        max = new PriorityQueue<>(Comparator.reverseOrder());
    }
    public void addNum(int num) {
        max.add(num);

        if (min.size() > 0 && max.peek() > min.peek()) {// first check max<=min cond
            min.add(max.remove());
        }
        if (max.size() - min.size() > 1) {// then check size cond
            min.add(max.remove());
        } else if (min.size() - max.size() > 1) {
            max.add(min.remove());
        }
    }
    public double findMedian() {
        if (max.size() == min.size()) {// then return the mean of two
            return (double) (max.peek() + min.peek()) / 2;
        } else if (max.size() > min.size()) {
            return max.peek();
        } else {
            return min.peek();
        }
    }  

//138. Reorganize String
    public String reorganizeString(String s) {
        int hash[] = new int[26];
        // store the freq mapping
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
        }

        // find the max freq letter and its freq
        int max = 0, letter = 0;
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] > max) {
                max = hash[i];
                letter = i;
            }
        }
        if (max > (s.length() + 1) / 2)// then we can't have an ans
            return "";
        char res[] = new char[s.length()];
      
        // put the max freq letter in alternate even pos
        int idx = 0;
        while (hash[letter] != 0) {
            res[idx] = (char) (letter + 'a');
            hash[letter]--;
            idx += 2;
        }
 
        // then put the remaining one by one in alternate odd pos
        for (int i = 0; i < hash.length; i++) {// for each letter
            while (hash[i] != 0) {// untill it can be used
                if (idx > res.length - 1)// max freq letter may not fill all even pos
                    idx = 1;
                res[idx] = (char) (i + 'a');
                hash[i]--;
                idx += 2;
            }
        }
        return String.valueOf(res);
    }    

//139. Task Scheduler
    static class pair {
        int freq;
        int nextStrTime;
        pair(int freq, int nextStrTime) {
            this.freq = freq;
            this.nextStrTime = nextStrTime;
        }
    }
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> h1 = new HashMap<>();
        for (int i = 0; i < tasks.length; i++) {
            h1.put(tasks[i], h1.getOrDefault(tasks[i], 0) + 1);
        }
        // sort wrt dereasing order of freq
        PriorityQueue<pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.freq, a.freq));
        for (char k : h1.keySet()) {
            pq.add(new pair(h1.get(k), 0));
        }
        Queue<pair> q1 = new LinkedList<>();
        int ans = 0;
        while (!pq.isEmpty() || !q1.isEmpty()) {
            ans++;
            if (!pq.isEmpty()) {
                pair temp = pq.remove();
                temp.freq--;
                temp.nextStrTime = ans + n;// can use it next, in this time
                if (temp.freq > 0) {// if the task is finished,dont add
                    q1.add(temp);
                }
            }
            if (!q1.isEmpty()) {
                pair temp = q1.peek();
                if (temp.nextStrTime <= ans) {// if its time has come for use
                    pq.add(q1.remove());// add back in the queue
                }
            }
        }
        return ans;
    }    

//140. Merge k Sorted Lists (already done in linkedlist section)
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        // first add all the first nodes of each list int the queue
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                pq.add(lists[i]);
            }
        }
        if (pq.isEmpty())
            return null;

        ListNode head = new ListNode(-1);
        ListNode temp = head;
        while (!pq.isEmpty()) {// get the smallest one
            ListNode smallest = pq.remove();
            temp.next = smallest;// add to our ans list
            temp = smallest;
            if (smallest.next != null) {// then add its next in our queue
                pq.add(smallest.next);
            }
        }
        return head.next;
    }

//141. Check if Array is Max Heap(geeks for geeks)
    public boolean isMaxHeap(int[] arr) {
    for (int i = 0; i < arr.length / 2; i++) {// check only non leaf nodes
      if ((2 * i + 1) < arr.length && arr[i] < arr[(2 * i + 1)]) {//left child
        return false;
      }
      if ((2 * i + 2) < arr.length && arr[i] < arr[(2 * i + 2)]) {//right child
        return false;
      }
    }
    return true;
  }    

//142. Sort Array by Increasing Frequency
    public int[] frequencySort(int[] nums) {
        HashMap<Integer, Integer> h1 = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {// obtain freq mapping
            h1.put(nums[i], h1.getOrDefault(nums[i], 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {// set the sorting condition wrt requirement
            int count1 = h1.get(a);
            int count2 = h1.get(b);
            if (count1 == count2) {
                return Integer.compare(b, a);
            }
            return Integer.compare(count1, count2);
        });
        for (int i : h1.keySet()) {// addthe elms in the heap
            pq.add(i);
        }
        int i = 0;
        while (i < nums.length) {// and add all the elms in the ans
            int temp = pq.remove();
            int freq = h1.get(temp);
            while (freq > 0) {
                nums[i] = temp;
                freq--;
                i++;
            }
        }
        return nums;
    }

//143. Kth Smallest Element in a Sorted Matrix
    public static int LessThanEqualCount(int matrix[][], int k, int target) {
        int startingRow = matrix.length - 1;
        int startingCol = 0;
        int count = 0;
        while (startingRow >= 0 && startingCol <= matrix[0].length - 1) {
            if (matrix[startingRow][startingCol] <= target) {// elm found
                count += startingRow + 1;// increase count
                startingCol++;// after getting count in startingCol, move to further cols to search
            } else {
                startingRow--;
            }
        }
        return count;
    }
    public int kthSmallest(int[][] matrix, int k) {
        int low = matrix[0][0];
        int high = matrix[matrix.length - 1][matrix[0].length - 1];
        while (low <= high) {// lower bound binary search
            int mid = low + (high - low) / 2;
            int count = LessThanEqualCount(matrix, k, mid);
            if (count < k) {
                low = mid + 1;
            } else {// we are finding the smallest val such that LessThanEqualCount >= k, because mid itself may or may not be the smallest
                high = mid - 1; // try to find a smaller valid answer
            }
        }
        return low;// in this approach, low always have our ans
    }    

// Graphs
// see DFS,BFS
//144. All Paths From Source to Target
    public static void helper(int[][] graph, int src, List<List<Integer>> ans, List<Integer> temp) {
        temp.add(src);
        if (src == graph.length - 1) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < graph[src].length; i++) {
            int neighbour = graph[src][i];
            helper(graph, neighbour, ans, temp);
            temp.remove(temp.size() - 1);// backtrack for each call
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(graph, 0, ans, new ArrayList<>());
        return ans;
    }    

//145. Number of Islands (similar as flood fill)
    public static void helper(char grid[][], int stRow, int stCol) {
        if (stRow < 0 || stCol < 0 || stRow >= grid.length || stCol >= grid[0].length || grid[stRow][stCol] == '0') {
            return;
        }
        grid[stRow][stCol] = '0';// instead of carrying a visited array, we're filling visited cells with 0
        helper(grid, stRow, stCol - 1);// left
        helper(grid, stRow, stCol + 1);// right
        helper(grid, stRow - 1, stCol);// up
        helper(grid, stRow + 1, stCol);// down
    }
    public int numIslands(char[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {// if a starting point found
                    ans++;
                    helper(grid, i, j);
                }
            }
        }
        return ans;
    }    

//146. Keys and Rooms
    public static void helper(List<List<Integer>> rooms, boolean visited[], int src) {// dfs
        visited[src] = true;
        for (int i = 0; i < rooms.get(src).size(); i++) {
            if (!visited[rooms.get(src).get(i)]) {
                helper(rooms, visited, rooms.get(src).get(i));
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean visited[] = new boolean[rooms.size()];
        helper(rooms, visited, 0);
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {//if a not visited room found
                return false;
            }
        }
        return true;
    }    

//147. Cycle detection(undirected graph)
    public static boolean cycledec(ArrayList<Edge> graph[]) {// for components
        boolean visited[] = new boolean[graph.length];
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                if (cycleutil(graph, i, -1, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean cycleutil(ArrayList<Edge> graph[], int curr, int parent, boolean visited[]) {
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            //case 1
            if (visited[e.dest] && e.dest != parent) {
                return true;
            }
            //case 3
            if (!visited[e.dest]) {
                if (cycleutil(graph, e.dest, curr, visited)) {
                    return true;
                }
            }
        }
        return false;
    }    

//148. Redundant Connection
    static class DisjointSet {
        int n;
        int parent[];
        int rank[];

        DisjointSet(int n) {
            this.n = n;
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int Find(int x) {
            if (parent[x] == x) {
                return x;
            }
            return parent[x] = Find(parent[x]);// path compression
        }

        void union(int a, int b) {
            int parA = Find(a);
            int parB = Find(b);

            if (rank[parA] == rank[parB]) {
                parent[parB] = parA;
                rank[parA]++;
            } else if (rank[parA] > rank[parB]) {
                parent[parB] = parA;
            } else {
                parent[parA] = parB;
            }
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        DisjointSet ds = new DisjointSet(edges.length + 1);
        int ans[] = new int[edges[0].length];
        for (int i = 0; i < edges.length; i++) {
            int temp[] = edges[i];
            int parA = ds.Find(temp[0]);
            int parB = ds.Find(temp[1]);
            if (parA == parB) {// cycle condition
                ans = temp;// store the edge
            } else {
                ds.union(parA, parB);
            }
        }
        return ans;
    }    

//149. cycle detection (directed graph)
    public static boolean directedCycle(ArrayList<Edge> graph[]) {
        boolean visited[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                if (directedCycleutil(graph,visited,stack,i)) {
                    return true;
                }
            }
        }
        return false;
    }    
    public static boolean directedCycleutil(ArrayList<Edge> graph[],boolean visited[],boolean stack[],int curr) {
        visited[curr] = true;
        stack[curr] = true;// not an actual stack
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            // if my next neighbour already exists in stack
            if (stack[e.dest] == true) {// condt of cycle
                return true;
            }
            else if (!visited[e.dest] && directedCycleutil(graph, visited, stack, e.dest)) {
                return true;
            }
        }
        stack[curr] = false;// backtrack
        return false;
    }    

//150. Course Schedule
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int indeg[] = new int[numCourses];
        for (int arr[] : prerequisites) {// make the graph and indeg array
            graph.get(arr[1]).add(arr[0]);
            indeg[arr[0]]++;
        }

        Queue<Integer> q1 = new LinkedList<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {// add all nodes with no prerequisites
                q1.add(i);
            }
        }
        int ans = 0;
        while (!q1.isEmpty()) {// run the bfs as kahn's algo
            int node = q1.remove();
            ans++;
            for (int i = 0; i < graph.get(node).size(); i++) {
                int neighbour = graph.get(node).get(i);
                indeg[neighbour]--;
                if (indeg[neighbour] == 0) {
                    q1.add(neighbour);
                }
            }
        }
        return ans == numCourses ? true : false;
    }    

//151. Course Schedule II / Topological sort
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int indeg[] = new int[numCourses];
        for (int arr[] : prerequisites) {// make the graph and indeg array
            graph.get(arr[1]).add(arr[0]);
            indeg[arr[0]]++;
        }

        Queue<Integer> q1 = new LinkedList<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {// add all nodes with no prerequisites
                q1.add(i);
            }
        }
        int ans[] = new int[numCourses];
        int idx = 0;
        while (!q1.isEmpty()) {// run the bfs as kahn's algo
            int node = q1.remove();
            ans[idx++] = node;// store the traversal
            for (int i = 0; i < graph.get(node).size(); i++) {
                int neighbour = graph.get(node).get(i);
                indeg[neighbour]--;
                if (indeg[neighbour] == 0) {
                    q1.add(neighbour);
                }
            }

        }
        return idx == numCourses ? ans : new int[0];
    }

//152. Network Delay Time/ Dijkstra Algo
    static class Pair {
        int node;
        int dSrc;// distance from src

        Pair(int node, int dSrc) {
            this.node = node;
            this.dSrc = dSrc;
        }
    }
    static class Edge {
        int dest;
        int wt;// distance from immediate parent

        Edge(int dest, int wt) {
            this.dest = dest;
            this.wt = wt;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        int distances[] = new int[n + 1];
        boolean visited[] = new boolean[n + 1];
        // build the graph first
        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < times.length; i++) {
            int edge[] = times[i];
            graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
        }
        // then start the main algo
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dSrc, b.dSrc));
        for (int i = 0; i < distances.length; i++) {
            if (k != i) {
                distances[i] = Integer.MAX_VALUE;
            }
        }
        pq.add(new Pair(k, 0));// add src first
        while (!pq.isEmpty()) {
            Pair p = pq.remove();
            if (!visited[p.node]) {
                visited[p.node] = true;
                for (int i = 0; i < graph.get(p.node).size(); i++) {// for each neighbour
                    Edge e = graph.get(p.node).get(i);
                    int neighbour = e.dest;
                    int weight = e.wt;
                    if (distances[p.node] + weight < distances[neighbour]) {// relaxation
                        distances[neighbour] = distances[p.node] + weight;
                        pq.add(new Pair(neighbour, distances[neighbour]));
                    }
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {// ans is maximum of distances
            ans = Math.max(ans, distances[i]);
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;// if any node is not reachable, return -1
    }    

//153. Cheapest Flights Within K Stops
    static class Pair {
        int node;
        int dSrc;// distance from src
        int stops;

        Pair(int node, int dSrc, int stops) {
            this.node = node;
            this.dSrc = dSrc;
            this.stops = stops;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int distances[] = new int[n];
        // build the graph first
        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < flights.length; i++) {
            int edge[] = flights[i];
            graph.get(edge[0]).add(new int[] { edge[1], edge[2] });
        }
        // then start the main algo
        Queue<Pair> pq = new LinkedList<>();
        for (int i = 0; i < distances.length; i++) {
            if (src != i) {
                distances[i] = Integer.MAX_VALUE;
            }
        }
        pq.add(new Pair(src, 0, 0));// add src first
        while (!pq.isEmpty()) {
            Pair p = pq.remove();
            if (p.stops > k)// stops should be <= k
                break;
            for (int i = 0; i < graph.get(p.node).size(); i++) {// for each neighbour
                int e[] = graph.get(p.node).get(i);
                int neighbour = e[0];
                int weight = e[1];
                //not distance[u] because here we are not relying on overall shortest path
                if (p.dSrc + weight < distances[neighbour]) {// relaxation
                    distances[neighbour] = p.dSrc + weight;
                    pq.add(new Pair(neighbour, distances[neighbour], p.stops + 1));
                }
            }

        }

        return distances[dst] == Integer.MAX_VALUE ? -1 : distances[dst];
    }    

//154. Number of Provinces
    public static void dfs(int graph[][], boolean visited[], int node) {
        visited[node] = true;
        for (int i = 0; i < graph.length; i++) {
            if (graph[node][i] == 1 && visited[i] != true) {// if its my connected neighbour and also not visited
                dfs(graph, visited, i);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        boolean visited[] = new boolean[isConnected.length];
        int ans = 0;
        for (int i = 0; i < isConnected.length; i++) {
            if (!visited[i]) {
                ans++;
                dfs(isConnected, visited, i);
            }
        }
        return ans;
    }    

//155. Is Graph Bipartite?
    public static boolean bfs(int graph[][], int str, int color[]) {
        Queue<Integer> q1 = new LinkedList<>();
        color[str] = 1;
        q1.add(str);
        while (!q1.isEmpty()) {
            int node = q1.remove();
            for (int i = 0; i < graph[node].length; i++) {
                int neighbour = graph[node][i];
                if (color[node] == color[neighbour]) {// case 1
                    return false;
                } else if (color[neighbour] == 0) {// case 2
                    color[neighbour] = color[node] == 1 ? 2 : 1;
                    q1.add(neighbour);
                }
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int color[] = new int[graph.length];// 1 and 2 main colors
        for (int i = 0; i < graph.length; i++) {// graph can have components
            if (color[i] == 0 && !bfs(graph, i, color)) {
                return false;
            }
        }
        return true;
    }

//156. Min Cost to Connect All Points
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean visited[] = new boolean[n];
        int[] minDist = new int[n];//stores the cheapest edge found so far that connects node neighbour to the tree you've already built.
        Arrays.fill(minDist, Integer.MAX_VALUE);
        // pair class added obj allocation overhead, so we chose array
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.add(new int[] { 0, 0 });
        int mincost = 0;
        while (!pq.isEmpty()) {
            int node[] = pq.remove();
            if (!visited[node[0]]) {
                visited[node[0]] = true;
                mincost += node[1];
                for (int i = 0; i < n; i++) {
                    if (!visited[i]) {// add in queue, if not alrady visited
                        int neighbour[] = points[i];
                        int distance = Math.abs(points[node[0]][0] - neighbour[0])
                                + Math.abs(points[node[0]][1] - neighbour[1]);
                        if (distance < minDist[i]) {//is this edge cheaper than the best one I've already seen for neighbour ?
                            minDist[i] = distance;// update
                            pq.add(new int[] { i, distance });
                        }
                    }
                }
            }
        }
        return mincost;
    }    

//157. Rotting Oranges
    public int orangesRotting(int[][] grid) {
        int minute = 0;
        Queue<int[]> q1 = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {// add the initial rotten ones
                if (grid[i][j] == 2) {
                    q1.add(new int[] { i, j });
                }
            }
        }
        q1.add(new int[] { -1, -1 });// and the end marker

        while (!q1.isEmpty()) {
            int orange[] = q1.remove();
            if (orange[0] == -1) {// if we hit end marker
                minute++;
                if (!q1.isEmpty()) {
                    q1.add(new int[] { -1, -1 });
                }
                continue;
            }
            //else
            if ((orange[0] - 1 >= 0) && (grid[orange[0] - 1][orange[1]] == 1)) {//up
                grid[orange[0] - 1][orange[1]] = 2;//make it rotten
                q1.add(new int[] { orange[0] - 1, orange[1] });//and add it in queue
            }
            if ((orange[0] + 1 < grid.length) && (grid[orange[0] + 1][orange[1]] == 1)) {//down
                grid[orange[0] + 1][orange[1]] = 2;
                q1.add(new int[] { orange[0] + 1, orange[1] });
            }
            if ((orange[1] - 1 >= 0) && (grid[orange[0]][orange[1] - 1] == 1)) {//left
                grid[orange[0]][orange[1] - 1] = 2;
                q1.add(new int[] { orange[0], orange[1] - 1 });
            }
            if ((orange[1] + 1 < grid[0].length) && (grid[orange[0]][orange[1] + 1] == 1)) {//right
                grid[orange[0]][orange[1] + 1] = 2;
                q1.add(new int[] { orange[0], orange[1] + 1 });
            }

        }

        for (int i = 0; i < grid.length; i++) {// if still there is a fresh one
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }
        return minute == 0 ? minute : minute - 1;
    }    

//158. Shortest Path in Binary Matrix
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
            return -1;
        }
        int dist[][] = new int[n][n];
        //up,down,left,right,up left,up right,down left,down right
        int directions[][] = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 }, { -1, -1 }, { -1, 1 }, { 1, -1 }, { 1, 1 } };
        Queue<int[]> q1 = new LinkedList<>();
        q1.add(new int[] { 0, 0 });
        dist[0][0] = 1;
        while (!q1.isEmpty()) {
            int temp[] = q1.remove();
            for (int dir[] : directions) {
                int newRow = temp[0] + dir[0];
                int newCol = temp[1] + dir[1];
                if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < n     //if neighbour is valid
                        && grid[newRow][newCol] == 0 && dist[newRow][newCol] == 0) {
                    q1.add(new int[] { newRow, newCol });
                    dist[newRow][newCol] = dist[temp[0]][temp[1]] + 1;
                }
            }
        }
        return dist[n - 1][n - 1] > 0 ? dist[n - 1][n - 1] : -1;// return only if we can reach destination
    }    

//159. Find if Path Exists in Graph
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<Integer> graph[] = new ArrayList[n];
        boolean visited[] = new boolean[n];
        for (int i = 0; i < graph.length; i++) {// make the graph
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < edges.length; i++) {
            graph[edges[i][0]].add(edges[i][1]);
            graph[edges[i][1]].add(edges[i][0]);
        }
        //start the bfs
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            if (node == destination) {// if we reached destination
                return true;
            }
            for (int next : graph[node]) {
                if (!visited[next]) {
                    q.add(next);
                    visited[next] = true;
                }
            }
        }

        return false;
    }    

//160. Find the City With the Smallest Number of Neighbors at a Threshold Distance
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int dist[][] = new int[n][n];

        for (int i = 0; i < n; i++) {// initialize the matrix
            for (int j = 0; j < n; j++) {
                dist[i][j] = (i == j) ? 0 : Integer.MAX_VALUE;
            }
        }
        for (int temp[] : edges) {
            dist[temp[0]][temp[1]] = temp[2];
            dist[temp[1]][temp[0]] = temp[2];
        }

        for (int k = 0; k < n; k++) {// do floyd warshall
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);// adding then can cause intOverflow
                    }

                }
            }
        }

        int arr[] = new int[n];
        int ans = 0;
        int connection = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {// calculate node with min connection
            for (int j = 0; j < n; j++) {
                if (dist[i][j] > 0 && dist[i][j] <= distanceThreshold) {
                    arr[i]++;
                }
            }
            if (arr[i] <= connection) {
                ans = i;
                connection = arr[i];
            }
        }

        return ans;
    }    
        
    
    public static void main(String[] args) {
        // Your code goes here
        System.out.println("Hello, world!");
        String arr[] = {"rito","m","roro"};
        System.out.println(Arrays.toString(arr));
    }
}
