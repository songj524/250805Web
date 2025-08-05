package dp.decorator;

public class RecCalculator implements Calculator{

	@Override
	public long factotial(long num) {
		if(num ==0) {
			return 1;
		} else {
			return num * factotial(num -1); //재귀 호출
		}
	}
}