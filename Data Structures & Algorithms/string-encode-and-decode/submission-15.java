class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        
        int i = 0;
        int sepIndex = 0;
        int len = 0;
        while (i < str.length()) {
            sepIndex = str.indexOf('#', i);
            len = Integer.parseInt(str.substring(i, sepIndex));

            i = sepIndex + len + 1;
            res.add(str.substring(sepIndex + 1, i));
        }

        return res;
    }
}
