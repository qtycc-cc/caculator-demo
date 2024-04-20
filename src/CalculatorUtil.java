import java.util.*;
import java.math.*;

public class CalculatorUtil {
	public static String forScientificCal(List<String> expr) {
		operationStack.clear();
		numberStack.clear();
		try {
			calculate(expr);
		} catch(DivisonByZeroException e) {
			return new String(e.getMessage());
		} catch(SqrtByUnderZeroException e) {
			return new String(e.getMessage());
		} catch(TanByRightAngleException e) {
			return new String(e.getMessage());
		} catch(LogByUnderOrEqualZeroException e) {
			return new String(e.getMessage());
		}
		return new BigDecimal(numberStack.peek()).stripTrailingZeros().toPlainString();
	}

	public static String forAngleTransformation(String angle,AngleMod mod) {
		if (mod.equals(AngleMod.A_R)) {
			return new String(String.format("%.7f", Double.valueOf(Math.toRadians(Double.parseDouble(angle)))));
		} else if (mod.equals(AngleMod.R_A)) {
			return new String(String.format("%.7f", Double.valueOf(Math.toDegrees(Double.parseDouble(angle)))));
		} else {
			return angle;
		}
	}

    private static void calculate(List<String> list) throws DivisonByZeroException {
		for (String item:list) {
			if (isNumber(item)) {
				numberStack.push(item);
			} else if (item.equals("(")) {
				operationStack.push(item);
			} else if (item.equals(")")) {
				while(!operationStack.peek().equals("(")) {
					calc(operationStack.pop());
				}
				operationStack.pop();
			} else {
				while (operationStack.size()!=0
				&&getPriority(operationStack.peek())>=getPriority(item)) {
					calc(operationStack.pop());
				}
				operationStack.push(item);
			}
		}

		while (operationStack.size()!=0) {
			calc(operationStack.pop());
		}
	}

	private static void calc(String opt) throws DivisonByZeroException {
		Double res=0.;
		
		if (isDoubleOperation(opt)) {
			Double num2=Double.parseDouble(numberStack.pop());
			Double num1=Double.parseDouble(numberStack.pop());
			if (opt.equals("+")) {
				res=num1+num2;
			} else if (opt.equals("－")) {
				res=num1-num2;
			} else if (opt.equals("×")) {
				res=num1*num2;
			} else if (opt.equals("÷")) {
				if (num2==0) {
					throw new DivisonByZeroException();
				}
				res=num1/num2;
			} else if (opt.equals("%")) {
				if (num2==0) {
					throw new DivisonByZeroException();
				}
				res=num1%num2;
			} else if (opt.equals("^")) {
				res=Math.pow(num1, num2);
			}
		} else {
			Double num=Double.parseDouble(numberStack.pop());
			if (opt.equals("√")) {
				if (num<0) {
					throw new SqrtByUnderZeroException();
				}
				res=Math.sqrt(num);
			} else if (opt.equals("sin")) {
				res=Math.sin(Math.toRadians(num));
			} else if (opt.equals("cos")) {
				res=Math.cos(Math.toRadians(num));
			} else if (opt.equals("tan")) {
				if ((num/90)%2!=0) {
					throw new TanByRightAngleException();
				}
				res=Math.tan(Math.toRadians(num));
			} else if (opt.equals("log")) {
				if (num<=0.) {
					throw new LogByUnderOrEqualZeroException();
				}
				res=Math.log10(num);
			} else if (opt.equals("ln")) {
				if (num<=0.) {
					throw new LogByUnderOrEqualZeroException();
				}
				res=Math.log(num);
			}
		}
		numberStack.push(res.toString());
	}

    public static int getPriority(String operation) {
		int priority=0;
		if (operation.equals("+")||operation.equals("－")) {
			priority=1;
		} else if (operation.equals("×")||operation.equals("÷")) {
			priority=2;
		} else if (operation.equals("^")) {
			priority=3;
		} else if (isSingleOperation(operation)) {
			priority=4;
		}
		return priority;
	}

	public static boolean isNumber(String str) {
		try {
            Double.parseDouble(str);
            return true;
        } catch(Exception e){
            return false;
        }
	}

	public static boolean isDoubleOperation(String operation) {
		return operation.equals("+")
		||operation.equals("－")
		||operation.equals("×")
		||operation.equals("÷")
		||operation.equals("%")
		||operation.equals("^");
	}
	
	public static boolean isSingleOperation(String operation) {
		return operation.equals("√")
		||operation.equals("sin")
		||operation.equals("cos")
		||operation.equals("tan")
		||operation.equals("log")
		||operation.equals("ln");
	}

	private static Stack<String> numberStack=new Stack<>();
	private static Stack<String> operationStack=new Stack<>();
}

enum AngleMod {
	A_R //角度转弧度
	,R_A //弧度转角度
	,SIMILAR
}

class DivisonByZeroException extends ArithmeticException {
	public DivisonByZeroException() {
		super("除数不能为零");
	}
}

class SqrtByUnderZeroException extends ArithmeticException {
	public SqrtByUnderZeroException() {
		super("无效输入");
	}
}

class TanByRightAngleException extends ArithmeticException {
	public TanByRightAngleException() {
		super("无效输入");
	}
}

class LogByUnderOrEqualZeroException extends ArithmeticException {
	public LogByUnderOrEqualZeroException() {
		super("无效输入");
	}
}