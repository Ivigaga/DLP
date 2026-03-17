// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.expression.*;
import codegeneration.mapl.AbstractCodeFunction;
import codegeneration.mapl.MaplCodeSpecification;

public class Value extends AbstractCodeFunction {

    public Value(MaplCodeSpecification specification) {
        super(specification);
    }

    // class IntConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(IntConstant intConstant, Object param) {

        // PUSHI {Integer.parse(name)}
        out("push " + Integer.parseInt(intConstant.getName()));
        return null;
    }

    // class RealConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(RealConstant realConstant, Object param) {

        // PUSHF {Float.parse(name)}
        out("pushf " + Float.parseFloat(realConstant.getName()));

        return null;
    }

    // class CharConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(CharConstant charConstant, Object param) {

        // PUSHB {name.charAt(1)}
        out("pushb " + (int) (charConstant.getName().charAt(1)));

        return null;
    }

    // class Variable(String name)
    // phase Identification { DefVariable varDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Variable variable, Object param) {

        // address ⟦Variable⟧
        address(variable);
        // LOAD<getMaplSuffix(Variable.type)>
        out("load" + MaplUtilities.getMaplSuffix(variable.getType()));

        return null;
    }

    // class FunctionCall(String name, List<Expression> arguments)
    // phase Identification { Feature featureDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(FunctionCall functionCall, Object param) {

        // value(functionCall.arguments());
        // address(functionCall.arguments());

        // value [arguments]
        value(functionCall.arguments());
        // CALL {name}
        out("call " + functionCall.getName());

        return null;
    }

    // class ArrayAccess(Expression name, Expression index)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(ArrayAccess arrayAccess, Object param) {

        // value(arrayAccess.getName());
        // address(arrayAccess.getName());

        // value(arrayAccess.getIndex());
        // address(arrayAccess.getIndex());

        // address [ArrayAccess]
        address(arrayAccess);
        // LOAD<getMaplSuffix(ArrayAccess.type)>
        out("load" + MaplUtilities.getMaplSuffix(arrayAccess.getType()));

        return null;
    }

    // class StructAccess(Expression name, String field)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(StructAccess structAccess, Object param) {

        // value(structAccess.getName());
        // address(structAccess.getName());

        // address [StructAccess]
        address(structAccess);
        // LOAD<getMaplSuffix(StructAccess.type)>
        out("load" + MaplUtilities.getMaplSuffix(structAccess.getType()));

        return null;
    }

    // class Negative(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negative negative, Object param) {

        // value(negative.getValue());
        // address(negative.getValue());

        // value [value]
        value(negative.getValue());
        // PUSHI -1
        out("push -1");
        // MUL
        out("mul");

        return null;
    }

    // class Negation(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negation negation, Object param) {

        // value(negation.getValue());
        // address(negation.getValue());

        // value [value]
        value(negation.getValue());
        // NOT
        out("NOT");

        return null;
    }

    // class Cast(Type castType, Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Cast cast, Object param) {

        // value(cast.getValue());
        // address(cast.getValue());

        // value [value]
        value(cast.getValue());
        // <getMaplSuffix(value.type)>2<getMaplSuffix(castType)>
        out(MaplUtilities.getMaplSuffix(cast.getValue().getType()) + "2"
            + MaplUtilities.getMaplSuffix(cast.getCastType()));

        return null;
    }

    // class Arithmetic(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Arithmetic arithmetic, Object param) {

        // value(arithmetic.getLeft());
        // address(arithmetic.getLeft());

        // value(arithmetic.getRight());
        // address(arithmetic.getRight());

        // value [left]
        value(arithmetic.getLeft());
        // value[right]
        value(arithmetic.getRight());
        // {getMaplOperator(operator)}{getMaplSuffix(left.type)}
        out(MaplUtilities.getMaplOperator(arithmetic.getOperator())
            + MaplUtilities.getMaplSuffix(arithmetic.getLeft().getType()));

        return null;
    }

    // class Logical(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Logical logical, Object param) {

        // value(logical.getLeft());
        // address(logical.getLeft());

        // value(logical.getRight());
        // address(logical.getRight());

        // value [left]
        value(logical.getLeft());
        // value[right]
        value(logical.getRight());
        // getMaplOperator(operator)
        out(MaplUtilities.getMaplOperator(logical.getOperator()));

        return null;
    }

    // class Relational(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Relational relational, Object param) {

        // value(relational.getLeft());
        // address(relational.getLeft());

        // value(relational.getRight());
        // address(relational.getRight());

        // value [left]
        value(relational.getLeft());
        // value[right]
        value(relational.getRight());
        // {getMaplOperator(operator)}{getMaplSuffix(left.type)}
        out(MaplUtilities.getMaplOperator(relational.getOperator())
            + MaplUtilities.getMaplSuffix(relational.getLeft().getType()));

        return null;
    }

}
