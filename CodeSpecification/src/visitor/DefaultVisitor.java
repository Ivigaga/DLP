// Generated with VGen 2.0.0

/**
* El objetivo de esta clase DefaultVisitor es ser la implementación base de la que
* deriven todos los demás visitor.
*
* Sus métodos visit recorren los hijos del nodo que se está visitando. Por tanto,
* todo visitor que derive de este ya tendrá implementado todo el código de
* recorrido del AST.
*
* Para crear nuevos visitor, en vez de modificar esta clase, se recomienda copiar
* 'SkeletonForNewVisitors.java' o, mejor aún, definir una nueva PHASE en la gramática
* y usar el visitor generado para la misma.
*/

package visitor;

import ast.*;
import ast.definition.*;
import ast.type.*;
import ast.sentence.*;
import ast.expression.*;




public class DefaultVisitor implements Visitor {
	@Override
	public Object visit(Program program, Object param) {

		program.getGlobal().ifPresent(global -> global.accept(this, param));
		program.getFeatures().forEach(feature -> feature.accept(this, param));
		program.getRun().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Global global, Object param) {

		global.getDefTuples().forEach(defTuple -> defTuple.accept(this, param));
		global.getDefVariables().forEach(defVariable -> defVariable.accept(this, param));
		return null;
	}

	@Override
	public Object visit(DefTuple defTuple, Object param) {

		defTuple.getDefFields().forEach(defField -> defField.accept(this, param));
		return null;
	}

	@Override
	public Object visit(DefVariable defVariable, Object param) {

		defVariable.getType().accept(this, param);
		return null;
	}

	@Override
	public Object visit(DefField defField, Object param) {

		defField.getType().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Feature feature, Object param) {

		feature.getParameters().forEach(defVariable -> defVariable.accept(this, param));
		feature.getReturnType().accept(this, param);
		feature.getLocals().forEach(defVariable -> defVariable.accept(this, param));
		feature.getSentences().forEach(sentence -> sentence.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Run run, Object param) {

		run.getExpressions().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(IntType intType, Object param) {

		return null;
	}

	@Override
	public Object visit(FloatType floatType, Object param) {

		return null;
	}

	@Override
	public Object visit(CharType charType, Object param) {

		return null;
	}

	@Override
	public Object visit(ArrayType arrayType, Object param) {

		arrayType.getType().accept(this, param);
		return null;
	}

	@Override
	public Object visit(TupleType tupleType, Object param) {

		return null;
	}

	@Override
	public Object visit(VoidType voidType, Object param) {

		return null;
	}

	@Override
	public Object visit(ErrorType errorType, Object param) {

		return null;
	}

	@Override
	public Object visit(Print print, Object param) {

		print.getExpressions().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Println println, Object param) {

		println.getExpressions().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Read read, Object param) {

		read.getExpressions().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Assignment assignment, Object param) {

		assignment.getLeft().accept(this, param);
		assignment.getRight().accept(this, param);
		return null;
	}

	@Override
	public Object visit(If ifValue, Object param) {

		ifValue.getExpression().accept(this, param);
		ifValue.getBody().forEach(sentence -> sentence.accept(this, param));
		ifValue.getElse_body().forEach(sentence -> sentence.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Until until, Object param) {

		until.getAssignments().forEach(assignment -> assignment.accept(this, param));
		until.getExpression().accept(this, param);
		until.getBody().forEach(sentence -> sentence.accept(this, param));
		return null;
	}

	@Override
	public Object visit(ProcInvocation procInvocation, Object param) {

		procInvocation.getArguments().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Return returnValue, Object param) {

		returnValue.getExpression().ifPresent(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(IntConstant intConstant, Object param) {

		return null;
	}

	@Override
	public Object visit(RealConstant realConstant, Object param) {

		return null;
	}

	@Override
	public Object visit(CharConstant charConstant, Object param) {

		return null;
	}

	@Override
	public Object visit(Variable variable, Object param) {

		return null;
	}

	@Override
	public Object visit(FunctionCall functionCall, Object param) {

		functionCall.getArguments().forEach(expression -> expression.accept(this, param));
		return null;
	}

	@Override
	public Object visit(ArrayAccess arrayAccess, Object param) {

		arrayAccess.getName().accept(this, param);
		arrayAccess.getIndex().accept(this, param);
		return null;
	}

	@Override
	public Object visit(StructAccess structAccess, Object param) {

		structAccess.getName().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Negative negative, Object param) {

		negative.getValue().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Negation negation, Object param) {

		negation.getValue().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Cast cast, Object param) {

		cast.getCastType().accept(this, param);
		cast.getValue().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Arithmetic arithmetic, Object param) {

		arithmetic.getLeft().accept(this, param);
		arithmetic.getRight().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Logical logical, Object param) {

		logical.getLeft().accept(this, param);
		logical.getRight().accept(this, param);
		return null;
	}

	@Override
	public Object visit(Relational relational, Object param) {

		relational.getLeft().accept(this, param);
		relational.getRight().accept(this, param);
		return null;
	}


}
