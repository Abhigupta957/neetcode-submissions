public class Solution {
    public List<List<string>> GroupAnagrams(string[] strs) {
        
        var res = new Dictionary<string, List<string>>();

        foreach(var s in strs)
        {
            char[] charArray = s.ToCharArray();
            Array.Sort(charArray);

            string newS = new string(charArray);
            if(!res.ContainsKey(newS))
            {
                res[newS] = new List<string>();
            }

            res[newS].Add(s);
        }

        return res.Values.ToList<List<string>>();
    }
}