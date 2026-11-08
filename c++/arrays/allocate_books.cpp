#include <bits/stdc++.h>
using namespace std;

class Solution {
public:

    int countStudents(vector<int>& arr, long long pages) {
        int stu = 1;
        long long pagesStudent = 0;

        for (int i = 0; i < arr.size(); i++) {

            if (pagesStudent + arr[i] <= pages) {
                pagesStudent += arr[i];
            }
            else {
                stu++;
                pagesStudent = arr[i];
            }
        }

        return stu;
    }

    int findPages(vector<int>& arr, int k) {

        if (k > arr.size())
            return -1;

        long long low = *max_element(arr.begin(), arr.end());
        long long high = accumulate(arr.begin(), arr.end(), 0LL);

        while (low <= high) {

            long long mid = low + (high - low) / 2;

            int no_of_stu = countStudents(arr, mid);

            if (no_of_stu > k) {
                // Capacity is too small
                low = mid + 1;
            }
            else {
                // Capacity works, try smaller
                high = mid - 1;
            }
        }

        return low;
    }
};

int main() {

    vector<int> arr = {10, 20, 5, 8, 15};

    Solution s;

    cout << s.findPages(arr, 2);

    return 0;
}