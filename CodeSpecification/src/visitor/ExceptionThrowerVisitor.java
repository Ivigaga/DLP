// Generated with VGen 2.0.0

/**
* Visitor del que derivar cuando se quiera que todo visit no redefinido lance
* una excepción si es invocado.
*
*/

package visitor;

import ast.*;
import ast.definition.*;
import ast.type.*;
import ast.sentence.*;
import ast.expression.*;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------


public class ExceptionThrowerVisitor implements Visitor {
	@Override
	public Object visit(Program program, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Program)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Global global, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Global)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(DefTuple defTuple, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(DefTuple)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(DefVariable defVariable, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(DefVariable)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(DefField defField, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(DefField)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Feature feature, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Feature)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Run run, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Run)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(IntType intType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(IntType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(FloatType floatType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(FloatType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(CharType charType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(CharType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(ArrayType arrayType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(ArrayType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(TupleType tupleType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(TupleType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(VoidType voidType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(VoidType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(ErrorType errorType, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(ErrorType)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Print print, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Print)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Println println, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Println)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Read read, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Read)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Assignment assignment, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Assignment)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(If ifValue, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(If)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Until until, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Until)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(ProcInvocation procInvocation, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(ProcInvocation)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Return returnValue, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Return)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(IntConstant intConstant, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(IntConstant)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(RealConstant realConstant, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(RealConstant)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(CharConstant charConstant, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(CharConstant)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Variable variable, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Variable)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(FunctionCall functionCall, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(FunctionCall)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(ArrayAccess arrayAccess, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(ArrayAccess)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(StructAccess structAccess, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(StructAccess)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Negative negative, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Negative)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Negation negation, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Negation)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Cast cast, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Cast)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Arithmetic arithmetic, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Arithmetic)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Logical logical, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Logical)' has been invoked but it has not been implemented.");
	}

	@Override
	public Object visit(Relational relational, Object param) {

        throw new UnsupportedOperationException("'ExceptionThrowerVisitor.visit(Relational)' has been invoked but it has not been implemented.");
	}

    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
