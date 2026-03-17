// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.expression.*;
import codegeneration.mapl.*;


public class Address extends AbstractCodeFunction {

    public Address(MaplCodeSpecification specification) {
        super(specification);
    }


	// class IntConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(IntConstant intConstant, Object param) {

		out("<instruction>");

		return null;
	}

	// class RealConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(RealConstant realConstant, Object param) {

		out("<instruction>");

		return null;
	}

	// class CharConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(CharConstant charConstant, Object param) {

		out("<instruction>");

		return null;
	}

	// class Variable(String name)
	// phase Identification { DefVariable varDefinition }
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Variable variable, Object param) {

		out("<instruction>");

		return null;
	}

	// class FunctionCall(String name, List<Expression> arguments)
	// phase Identification { Feature featureDefinition }
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(FunctionCall functionCall, Object param) {

		// value(functionCall.arguments());
		// address(functionCall.arguments());

		out("<instruction>");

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

		out("<instruction>");

		return null;
	}

	// class StructAccess(Expression name, String field)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(StructAccess structAccess, Object param) {

		// value(structAccess.getName());
		// address(structAccess.getName());

		out("<instruction>");

		return null;
	}

	// class Negative(Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Negative negative, Object param) {

		// value(negative.getValue());
		// address(negative.getValue());

		out("<instruction>");

		return null;
	}

	// class Negation(Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Negation negation, Object param) {

		// value(negation.getValue());
		// address(negation.getValue());

		out("<instruction>");

		return null;
	}

	// class Cast(Type castType, Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Cast cast, Object param) {

		// value(cast.getValue());
		// address(cast.getValue());

		out("<instruction>");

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

		out("<instruction>");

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

		out("<instruction>");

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

		out("<instruction>");

		return null;
	}

}
