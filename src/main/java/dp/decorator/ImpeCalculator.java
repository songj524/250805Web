package dp.decorator;

public class ImpeCalculator implements Calculator{

	@Override
	public long factotial(long num) {
		long res = 1;
		for (long i = 1;  i <= num; i++) {
			res *= i;
		}
		return res;
	}
}