class Solution {
    public int calPoints(String[] operations) {
    Deque<Integer> st=new ArrayDeque<Integer>();
    for(int i=0;i<operations.length;i++){
       switch(operations[i]){
        case "+":
        int v1=st.pop();
        int v2=st.peek();
        st.push(v1);
        st.push(v1+v2);
        break;
        case "C":
        st.pop();
        break;
        case "D":
        st.push(st.peek()*2);
        break;
        default:
        st.push(Integer.valueOf(operations[i]));
       }
    }
    int sum=0;
    while(!st.isEmpty()) sum+=st.pop();
    return sum;
    }
}