class Solution {
    public int minOperations(int[] nums) {
        HashMap<Integer, Integer> parent = new HashMap<>();
        HashMap<Integer, Integer> rank = new HashMap<>();

        for (int num : nums) {
            parent.put(num, num);
            rank.put(num, 0);
        }

        int start = 0;
        int end = nums.length - 1;
        int cnt = 0;

        while (start < end) {

            int x = find(parent, nums[start]);
            int y = find(parent, nums[end]);

            if (x != y) {

                if (rank.get(x) < rank.get(y)) {
                    parent.put(x, y);
                }
                else if (rank.get(x) > rank.get(y)) {
                    parent.put(y, x);
                }
                else {
                    parent.put(x, y);
                    rank.put(y, rank.get(y) + 1);
                }

                cnt++;
            }

            start++;
            end--;
        }

        return cnt;
    }

    public int find(HashMap<Integer, Integer> parent, int x) {

        if (parent.get(x) != x) {
            parent.put(x, find(parent, parent.get(x)));
        }

        return parent.get(x);
       }
    }
