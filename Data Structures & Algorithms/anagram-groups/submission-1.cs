public class Solution
{
    public List<List<string>> GroupAnagrams(string[] strs)
    {
        var result = new List<List<string>>();
        var keys = new List<string>();

        foreach (string s in strs)
        {
            char[] a = s.ToCharArray();

            for (int i = 0; i < a.Length - 1; i++)
                for (int j = i + 1; j < a.Length; j++)
                    if (a[i] > a[j])
                        (a[i], a[j]) = (a[j], a[i]);

            string key = new string(a);
            int index = keys.IndexOf(key);

            if (index == -1)
            {
                keys.Add(key);
                result.Add(new List<string> { s });
            }
            else
            {
                result[index].Add(s);
            }
        }

        return result;
    }
}
