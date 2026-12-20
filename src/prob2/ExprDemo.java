package prob2;

sealed interface Expr permits Constant, Add, Multiply {
    int eval();
}


record Constant(int value) implements Expr {
    @Override
    public int eval() {
        return value;
    }
}


record Add(Expr left, Expr right) implements Expr {
    @Override
    public int eval() {
        return left.eval() + right.eval();
    }
}


record Multiply(Expr left, Expr right) implements Expr {
    @Override
    public int eval() {
        return left.eval() * right.eval();
    }
}


public class ExprDemo {
    public static void main(String[] args) {

        Expr expression = new Multiply(
                new Add(new Constant(2), new Constant(3)),
                new Constant(4)
        );

        System.out.println("Expression: (2 + 3) * 4");
        System.out.println("Result: " + expression.eval());
    }
}