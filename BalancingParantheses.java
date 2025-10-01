package recall;
import java.util.Stack;
public class BalancingParantheses {
	public static boolean isBalanced(String str) {
		Stack<Character> stack = new Stack<>();
		for( char ch:str.toCharArray()) {
			if(ch =='('|| ch == '{'|| ch =='[') {
				stack.push(ch);
			}
			else if(ch == ')' || ch =='}' || ch ==']') {
				if(stack.isEmpty()) {
					return false;
				}
				char top = stack.pop();
				if((ch ==')' && top != '(')|| (ch=='}' && top != '{') || ( ch ==']' && top != '[')){
					return false;
			}
			}
		}
		return stack.isEmpty();
	}
	public static void main(String args[]) {
		String str1 ="{([])}";
		String str2 = "{}()[]";
		String str3 = "{([)]}";
		String str4="{";
		System.out.println(isBalanced(str1));
		System.out.println(isBalanced(str2));
		System.out.println(isBalanced(str3));
		System.out.println(isBalanced(str4));
	}

}
