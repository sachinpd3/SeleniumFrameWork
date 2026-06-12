package testCases;

public class Interview3 {
    public static void main(String[] args) {
        //  17..
        //   22

        int number = 17;
        boolean flag=true;
        for(int i=2;i<number;i++){
            if(number%i==0){
                flag=false;
                break;
            }
        }
        if(flag){
            System.out.println(" Prime");
        }else{
            System.out.println(" Not Prime");
        }

        while(flag){
            int num=number+1;
            int fnum=num;
            int newnum=0;
            while(num>0){
                int remainder = num%10;
                newnum=newnum*10+remainder;
                num=num/10;
            }
            if(fnum==newnum){
                System.out.println(fnum);
                flag=false;
            }
number=number+1;
        }



    }
}
