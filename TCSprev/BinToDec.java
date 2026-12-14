public class BinToDec{
	public static void convert(int binum){
		int dec=0;
		int pow=0;
		while(binum>0){
			int ld=binum%10;
			dec=dec+(ld*(int)Math.pow(2,pow));
			binum=binum/10;
			pow++;
		}
		System.out.print(dec);
	}
	public static void main(String[] args){
		convert(101);
	}
}