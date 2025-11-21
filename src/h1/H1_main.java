package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] myArray = {5,6,7,10,12,7};

int[] newArray = new int [myArray.length];

for (int i=myArray.length-1, j=0; i>=0; i--, j++) { 
	newArray[j] =myArray[i];
	System.out.print(newArray[j]+ " ");

}

}
}
