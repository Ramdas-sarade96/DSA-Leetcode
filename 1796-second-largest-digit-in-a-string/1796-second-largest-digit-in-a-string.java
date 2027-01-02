class Solution 
{
    public int secondHighest(String s) 
    {
       int n = s.length();
       HashSet<Integer>set = new HashSet<>();
        ArrayList<Integer>temp = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            if(Character.isDigit(s.charAt(i)) && !set.contains(s.charAt(i)-'0'))
            {
                
               int a = s.charAt(i)-'0';
               temp.add(a);
               set.add(a);
            }
        }
        if(set.size()<2)
        {
            return -1;
        }
        Collections.sort(temp);
        return temp.get(temp.size()-2);
    }
}