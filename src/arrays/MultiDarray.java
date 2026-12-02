package arrays;

public class MultiDarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr=new int[3][2];
		arr[0][0]=10;
		arr[0][1]=25;
		arr[1][0]=20;
		arr[1][1]=30;
		arr[2][0]=30;
		arr[2][1]=35;
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<2;j++)
			{
				System.out.println(arr[i][j]);
			}
		}

	}

}
