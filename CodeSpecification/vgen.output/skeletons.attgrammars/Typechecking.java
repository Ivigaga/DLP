// Generated with VGen 2.0.0

/*

Este fichero es un esqueleto para facilitar la implementación de una gramática atribuida
('ATTRIBUTE GRAMMAR' de VGen). Para usarlo hay que realizar dos pasos:
1. Ubicar este código.
2. Completar cada método visit.

## Paso 1. Ubicación de este Código

Este esqueleto será SOBREESCRITO la próxima vez que se ejecuta VGen. Por ello, se debe
copiar su contenido antes de hacer cualquier cambio.

Hay dos opciones:

1) Si ya se tiene hecha una clase para el visitor, basta con copiar a dicha clase los
   métodos visit de este esqueleto (y los import) ignorando el resto.

2) Si no se tiene hecha aún la clase, este esqueleto vale como tal si se mueve a la
   carpeta deseada del proyecto y se le pone el package correspondiente a dicha
   ubicación.

Una vez hecho esto, ya se tendría un visitor que compilaría sin errores y que, al
ejecutarlo, recorrería todo el árbol (aunque sin hacer nada en cada nodo).


## Paso 2 Completar cada Método Visit

El visit generado para cada nodo se limita a recorrer sus hijos. El código de recorrido
se encuentra en la llamada a 'super.visit'. Los 'accept' comentados encima de cada
'super.visit' son sólo un recordatorio de lo que hace dicho método (son una copia de su
implementación, que se hereda de DefaultVisitor).

Por tanto, hay tres opciones a la hora de implementar cada visit:

1. Si en el visit de un nodo SÓLO SE NECESITA RECORRER sus hijos, se puede borrar
   completamente dicho visit de esta clase. Al no estar el método, se heredará de
   DefaultVisitor la misma implementación que se acaba de borrar. Es decir, en esta
   clase sólo será necesario dejar los visit que tengan alguna acción que realizar.

2. Si se necesita hacer alguna tarea adicional ANTES o DESPUÉS de recorrer todos los
   hijos, se debe añadir su código antes o después de la llamada a 'super.visit' (y se
   pueden borrar los 'accept' comentados).

3. Y, finalmente, si se necesita hacer alguna tarea INTERCALADA en el recorrido de los
   hijos (por ejemplo, comprobar su tipo), se debe borrar el 'super.visit' y descomentar
   los 'accept'. Así se tendría ya implementado el recorrido de los hijos, que es la
   estructura donde se intecalará el código de las acciones adicionales.

NOTA 1. En los visit en los que haya que inicializar atributos heredados de los hijos
antes de recorrerlos, se han añadido recordatorios en los puntos en los que es
aconsejable hacerlo.

NOTA 2. En los visit de los nodos que tengan atributos sintetizados, se han añadido
recordatorios de que se deben inicializar dichos atributos.

*/

// TODO: write package name
// package ...;

import visitor.DefaultVisitor;
import ast.*;
import ast.definition.*;
import ast.type.*;
import ast.sentence.*;
import ast.expression.*;


public class Typechecking extends DefaultVisitor {

    public void process(AST ast) {
        ast.accept(this, null);
    }

    // Visit Methods --------------------------------------------------------------

	// class Program(String name, Optional<Global> global, List<String> methods, List<Feature> features, Run run)
	@Override
	public Object visit(Program program, Object param) {

		// program.getGlobal().ifPresent(global -> global.accept(this, param));
		// program.getFeatures().forEach(feature -> feature.accept(this, param));
		// program.getRun().accept(this, param);
		super.visit(program, param);

		return null;
	}

	// class Global(List<DefTuple> defTuples, List<DefVariable> defVariables)
	@Override
	public Object visit(Global global, Object param) {

		// global.getDefTuples().forEach(defTuple -> defTuple.accept(this, param));
		// global.getDefVariables().forEach(defVariable -> defVariable.accept(this, param));
		super.visit(global, param);

		return null;
	}

	// class DefTuple(String tuple, List<DefField> defFields)
	@Override
	public Object visit(DefTuple defTuple, Object param) {

		// defTuple.getDefFields().forEach(defField -> defField.accept(this, param));
		super.visit(defTuple, param);

		return null;
	}

	// class DefVariable(String variable, Type Type)
	@Override
	public Object visit(DefVariable defVariable, Object param) {

		// defVariable.getType().accept(this, param);
		super.visit(defVariable, param);

		return null;
	}

	// class DefField(String field, Type Type)
	// phase Identification { DefTuple parentTuple }
	@Override
	public Object visit(DefField defField, Object param) {

		// defField.getType().accept(this, param);
		super.visit(defField, param);

		return null;
	}

	// class Feature(String name, List<DefVariable> parameters, Type returnType, List<DefVariable> locals, List<Sentence> sentences)
	// phase Identification { boolean constructor }
	// phase Typechecking { boolean hasReturn }
	@Override
	public Object visit(Feature feature, Object param) {

		for (var sentence : feature.getSentences()) {
			// TODO: Remember to initialize INHERITED attributes <----
			// sentence.setParentFeature(?);
		}

		// feature.getParameters().forEach(defVariable -> defVariable.accept(this, param));
		// feature.getReturnType().accept(this, param);
		// feature.getLocals().forEach(defVariable -> defVariable.accept(this, param));
		// feature.getSentences().forEach(sentence -> sentence.accept(this, param));
		super.visit(feature, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// feature.setHasReturn(?);
		return null;
	}

	// class Run(String name, List<Expression> expressions)
	// phase Identification { Feature featureDefinition }
	@Override
	public Object visit(Run run, Object param) {

		// run.getExpressions().forEach(expression -> expression.accept(this, param));
		super.visit(run, param);

		return null;
	}

	// class IntType()
	@Override
	public Object visit(IntType intType, Object param) {

		return null;
	}

	// class FloatType()
	@Override
	public Object visit(FloatType floatType, Object param) {

		return null;
	}

	// class CharType()
	@Override
	public Object visit(CharType charType, Object param) {

		return null;
	}

	// class ArrayType(int intValue, Type type)
	@Override
	public Object visit(ArrayType arrayType, Object param) {

		// arrayType.getType().accept(this, param);
		super.visit(arrayType, param);

		return null;
	}

	// class TupleType(String tupleName)
	// phase Identification { DefTuple tupleDefinition }
	@Override
	public Object visit(TupleType tupleType, Object param) {

		return null;
	}

	// class VoidType()
	@Override
	public Object visit(VoidType voidType, Object param) {

		return null;
	}

	// class ErrorType()
	@Override
	public Object visit(ErrorType errorType, Object param) {

		return null;
	}

	// class Print(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Print print, Object param) {

		// print.getExpressions().forEach(expression -> expression.accept(this, param));
		super.visit(print, param);

		return null;
	}

	// class Println(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Println println, Object param) {

		// println.getExpressions().forEach(expression -> expression.accept(this, param));
		super.visit(println, param);

		return null;
	}

	// class Read(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Read read, Object param) {

		// read.getExpressions().forEach(expression -> expression.accept(this, param));
		super.visit(read, param);

		return null;
	}

	// class Assignment(Expression left, Expression right)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Assignment assignment, Object param) {

		// assignment.getLeft().accept(this, param);
		// assignment.getRight().accept(this, param);
		super.visit(assignment, param);

		return null;
	}

	// class If(Expression expression, List<Sentence> body, List<Sentence> else_body)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(If ifValue, Object param) {

		for (var sentence : ifValue.getBody()) {
			// TODO: Remember to initialize INHERITED attributes <----
			// sentence.setParentFeature(ifValue.getParentFeature());
		}

		for (var sentence : ifValue.getElse_body()) {
			// TODO: Remember to initialize INHERITED attributes <----
			// sentence.setParentFeature(ifValue.getParentFeature());
		}

		// ifValue.getExpression().accept(this, param);
		// ifValue.getBody().forEach(sentence -> sentence.accept(this, param));
		// ifValue.getElse_body().forEach(sentence -> sentence.accept(this, param));
		super.visit(ifValue, param);

		return null;
	}

	// class Until(List<Assignment> assignments, Expression expression, List<Sentence> body)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Until until, Object param) {

		for (var assignment : until.getAssignments()) {
			// TODO: Remember to initialize INHERITED attributes <----
			// assignment.setParentFeature(until.getParentFeature());
		}

		for (var sentence : until.getBody()) {
			// TODO: Remember to initialize INHERITED attributes <----
			// sentence.setParentFeature(until.getParentFeature());
		}

		// until.getAssignments().forEach(assignment -> assignment.accept(this, param));
		// until.getExpression().accept(this, param);
		// until.getBody().forEach(sentence -> sentence.accept(this, param));
		super.visit(until, param);

		return null;
	}

	// class ProcInvocation(String name, List<Expression> arguments)
	// phase Identification { Feature featureDefinition }
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(ProcInvocation procInvocation, Object param) {

		// procInvocation.getArguments().forEach(expression -> expression.accept(this, param));
		super.visit(procInvocation, param);

		return null;
	}

	// class Return(Optional<Expression> expression)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Return returnValue, Object param) {

		// returnValue.getExpression().ifPresent(expression -> expression.accept(this, param));
		super.visit(returnValue, param);

		return null;
	}

	// class IntConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(IntConstant intConstant, Object param) {

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// intConstant.setType(?);
		// intConstant.setLvalue(?);
		return null;
	}

	// class RealConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(RealConstant realConstant, Object param) {

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// realConstant.setType(?);
		// realConstant.setLvalue(?);
		return null;
	}

	// class CharConstant(String name)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(CharConstant charConstant, Object param) {

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// charConstant.setType(?);
		// charConstant.setLvalue(?);
		return null;
	}

	// class Variable(String name)
	// phase Identification { DefVariable varDefinition }
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Variable variable, Object param) {

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// variable.setType(?);
		// variable.setLvalue(?);
		return null;
	}

	// class FunctionCall(String name, List<Expression> arguments)
	// phase Identification { Feature featureDefinition }
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(FunctionCall functionCall, Object param) {

		// functionCall.getArguments().forEach(expression -> expression.accept(this, param));
		super.visit(functionCall, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// functionCall.setType(?);
		// functionCall.setLvalue(?);
		return null;
	}

	// class ArrayAccess(Expression name, Expression index)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(ArrayAccess arrayAccess, Object param) {

		// arrayAccess.getName().accept(this, param);
		// arrayAccess.getIndex().accept(this, param);
		super.visit(arrayAccess, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// arrayAccess.setType(?);
		// arrayAccess.setLvalue(?);
		return null;
	}

	// class StructAccess(Expression name, String field)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(StructAccess structAccess, Object param) {

		// structAccess.getName().accept(this, param);
		super.visit(structAccess, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// structAccess.setType(?);
		// structAccess.setLvalue(?);
		return null;
	}

	// class Negative(Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Negative negative, Object param) {

		// negative.getValue().accept(this, param);
		super.visit(negative, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// negative.setType(?);
		// negative.setLvalue(?);
		return null;
	}

	// class Negation(Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Negation negation, Object param) {

		// negation.getValue().accept(this, param);
		super.visit(negation, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// negation.setType(?);
		// negation.setLvalue(?);
		return null;
	}

	// class Cast(Type castType, Expression value)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Cast cast, Object param) {

		// cast.getCastType().accept(this, param);
		// cast.getValue().accept(this, param);
		super.visit(cast, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// cast.setType(?);
		// cast.setLvalue(?);
		return null;
	}

	// class Arithmetic(Expression left, String operator, Expression right)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Arithmetic arithmetic, Object param) {

		// arithmetic.getLeft().accept(this, param);
		// arithmetic.getRight().accept(this, param);
		super.visit(arithmetic, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// arithmetic.setType(?);
		// arithmetic.setLvalue(?);
		return null;
	}

	// class Logical(Expression left, String operator, Expression right)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Logical logical, Object param) {

		// logical.getLeft().accept(this, param);
		// logical.getRight().accept(this, param);
		super.visit(logical, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// logical.setType(?);
		// logical.setLvalue(?);
		return null;
	}

	// class Relational(Expression left, String operator, Expression right)
	// phase Typechecking { Type type, boolean lvalue }
	@Override
	public Object visit(Relational relational, Object param) {

		// relational.getLeft().accept(this, param);
		// relational.getRight().accept(this, param);
		super.visit(relational, param);

		// TODO: Remember to initialize SYNTHESIZED attributes <-----
		// relational.setType(?);
		// relational.setLvalue(?);
		return null;
	}

}
