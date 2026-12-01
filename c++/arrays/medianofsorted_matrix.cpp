#include <bits/stdc++.h>
using namespace std;

int countLessEqual(vector<int>& row, int x) {
    return upper_bound(row.begin(), row.end(), x) - row.begin();
}

int matrixMedian(vector<vector<int>>& mat) {
    int n = mat.size();
    int m = mat[0].size();

    
    int low = mat[0][0];
    int high = mat[0][m- 1];

    for (int i = 0; i < n; i++) {
        low = min(low, mat[i][0]);
        high = max(high, mat[i][m- 1]);
    }

    int required = (n * m) / 2;


    while (low < high) {
        int mid = low + (high - low) / 2;

        int count = 0;

        for (int i = 0; i < n; i++) {
            count += countLessEqual(mat[i], mid);
        }

        if (count <= required) {
            low = mid + 1;
        }
        else {
            high = mid;
        }
    }

    return low;
}

int main() {

    int n, m;

    cout << "Enter number of rows and columns: ";
    cin >> n >> m;

    vector<vector<int>> mat(n, vector<int>(m));

    cout << "Enter matrix elements row-wise:\n";

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            cin >> mat[i][j];
        }
    }

    cout << "Median = " << matrixMedian(mat) << endl;

    return 0;
}