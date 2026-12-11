class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1 || numRows > s.length()){
            return s;
        }
        StringBuilder rows[] = new StringBuilder[numRows];
        for(int i = 0;i < numRows;i++){
            rows[i] = new StringBuilder();
        }
        int current = 0;
        int dir = 1;
        for(int i = 0;i < s.length();i++){
            rows[current].append(s.charAt(i));
            if(current == 0){
                dir = 1;
            }
            else if(current == numRows - 1){
                dir = -1;
            }
            current += dir;
        }
        StringBuilder res = new StringBuilder();
        for(int i = 0;i < numRows;i++){
            res.append(rows[i]);
        }
        return res.toString();
    }
}