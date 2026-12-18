package placement_training_java;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Big_Decimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Double num = 12.34567;
		BigDecimal n = new BigDecimal(num);
		BigDecimal result = n.setScale(2,RoundingMode.HALF_UP);
        System.out.println(result);
	}

}
