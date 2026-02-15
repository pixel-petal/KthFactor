import java.util.Scanner;
public class KthFactor {
	public static int kthFactor(int n, int k){
	for (int factor = 1; factor <= n; factor++){
	if(n % factor == 0){
	k--;
	if (k == 0){
	return factor;
	}
	}
	}
	return -1;
	}
	public static void main(String[] args){
	int n1 = 12, k1 = 3;
	System.out.println("The " + k1 + "-th factor of " + n1 + "is: " + kthFactor(n1,k1));
	int n2 = 7, k2 = 2;
	System.out.println("The " + k2 + " -nd factor of" + "is: " + kthFactor(n2 , k2));
	}
}