class Solution {
    public int compress(char[] chars) {
        int n = chars.length;

        if (n == 1)
            return 1;

        int i = 0;
        int j = 0;
        int k = 0;
        while (i < n && j < n) {
            if (chars[i] == chars[j]) {
                j++;
            } else {
                if (j - i == 1) {
                    chars[k] = chars[i];
                    k++;
                } else {
                    chars[k] = chars[i];
                    k++;
                    if (j - i > 9) {
                        int temp = j - i;
                        StringBuilder sb = new StringBuilder();
                        while (temp > 0) {
                            sb.append((char) ((temp % 10) + '0'));
                            temp = temp / 10;
                        }
                        sb.reverse();
                        for (int l = 0; l < sb.length(); l++) {
                            chars[k] = sb.charAt(l);
                            k++;
                        }
                    } else {
                        chars[k] = (char) ((j - i) + '0');
                        k++;
                    }
                }
                i = j;
            }
        }
        if (j - i == 1) {
            chars[k] = chars[i];
            k++;
        } else {
            chars[k] = chars[i];
            k++;
            if (j - i > 9) {
                int temp = j - i;
                StringBuilder sb = new StringBuilder();
                while (temp > 0) {
                    sb.append((char) ((temp % 10) + '0'));
                    temp = temp / 10;
                }
                sb.reverse();
                for (int l = 0; l < sb.length(); l++) {
                    chars[k] = sb.charAt(l);
                    k++;
                }
            } else {
                chars[k] = (char) ((j - i) + '0');
                k++;
            }
        }
        return k;
    }
}