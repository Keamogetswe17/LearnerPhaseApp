import java.util.Scanner;
import java.util.Random;

public class BubbleSort2
{
public static void main(String [] args)
{

Scanner sc = new Scanner(System.in);

int nums[] = {40,80,90,30,60};
int index=-1;
int temp=0;
for(int i=0; i<nums.length;i++)
{
	System.out.println(nums[i]);
}
	
	for(int i=0; i<nums.length;i++)
	{
		for(int j=0; j<nums.length-1;j++)
		{
			if(nums[j]<nums[j+1])
			{
				temp = nums[j];
				nums[j] = nums[j+1];
				nums[j+1] = temp;
				
			}
			
		}
		//nums.length-1;
	}
	
	for(int i=0; i<nums.length;i++)
	{
		System.out.println(nums[i]);
		
		}
}//end of class
}//end of main 