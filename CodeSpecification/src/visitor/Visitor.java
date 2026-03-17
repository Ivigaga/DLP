// Generated with VGen 2.0.0

/**
* Este interfaz es el resultado de la aplicación del patrón Visitor a los nodos del AST.
*/

package visitor;

import ast.*;
import ast.definition.*;
import ast.type.*;
import ast.sentence.*;
import ast.expression.*;




public interface Visitor {
	public Object visit(Program program, Object param);

	public Object visit(Global global, Object param);

	public Object visit(DefTuple defTuple, Object param);

	public Object visit(DefVariable defVariable, Object param);

	public Object visit(DefField defField, Object param);

	public Object visit(Feature feature, Object param);

	public Object visit(Run run, Object param);

	public Object visit(IntType intType, Object param);

	public Object visit(FloatType floatType, Object param);

	public Object visit(CharType charType, Object param);

	public Object visit(ArrayType arrayType, Object param);

	public Object visit(TupleType tupleType, Object param);

	public Object visit(VoidType voidType, Object param);

	public Object visit(ErrorType errorType, Object param);

	public Object visit(Print print, Object param);

	public Object visit(Println println, Object param);

	public Object visit(Read read, Object param);

	public Object visit(Assignment assignment, Object param);

	public Object visit(If ifValue, Object param);

	public Object visit(Until until, Object param);

	public Object visit(ProcInvocation procInvocation, Object param);

	public Object visit(Return returnValue, Object param);

	public Object visit(IntConstant intConstant, Object param);

	public Object visit(RealConstant realConstant, Object param);

	public Object visit(CharConstant charConstant, Object param);

	public Object visit(Variable variable, Object param);

	public Object visit(FunctionCall functionCall, Object param);

	public Object visit(ArrayAccess arrayAccess, Object param);

	public Object visit(StructAccess structAccess, Object param);

	public Object visit(Negative negative, Object param);

	public Object visit(Negation negation, Object param);

	public Object visit(Cast cast, Object param);

	public Object visit(Arithmetic arithmetic, Object param);

	public Object visit(Logical logical, Object param);

	public Object visit(Relational relational, Object param);


}
