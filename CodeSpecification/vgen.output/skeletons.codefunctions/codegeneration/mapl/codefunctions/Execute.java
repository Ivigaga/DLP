// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.sentence.*;
import ast.*;
import codegeneration.mapl.*;


public class Execute extends AbstractCodeFunction {

    public Execute(MaplCodeSpecification specification) {
        super(specification);
    }


	// class Print(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Print print, Object param) {

		// value(print.expressions());
		// address(print.expressions());

		out("<instruction>");

		return null;
	}

	// class Println(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Println println, Object param) {

		// value(println.expressions());
		// address(println.expressions());

		out("<instruction>");

		return null;
	}

	// class Read(List<Expression> expressions)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Read read, Object param) {

		// value(read.expressions());
		// address(read.expressions());

		out("<instruction>");

		return null;
	}

	// class Assignment(Expression left, Expression right)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Assignment assignment, Object param) {

		// value(assignment.getLeft());
		// address(assignment.getLeft());

		// value(assignment.getRight());
		// address(assignment.getRight());

		out("<instruction>");

		return null;
	}

	// class If(Expression expression, List<Sentence> body, List<Sentence> else_body)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(If ifValue, Object param) {

		// value(ifValue.getExpression());
		// address(ifValue.getExpression());

		// execute(ifValue.body());

		// execute(ifValue.else_body());

		out("<instruction>");

		return null;
	}

	// class Until(List<Assignment> assignments, Expression expression, List<Sentence> body)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Until until, Object param) {

		// execute(until.assignments());

		// value(until.getExpression());
		// address(until.getExpression());

		// execute(until.body());

		out("<instruction>");

		return null;
	}

	// class ProcInvocation(String name, List<Expression> arguments)
	// phase Identification { Feature featureDefinition }
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(ProcInvocation procInvocation, Object param) {

		// value(procInvocation.arguments());
		// address(procInvocation.arguments());

		out("<instruction>");

		return null;
	}

	// class Return(Optional<Expression> expression)
	// phase Typechecking { Feature parentFeature }
	@Override
	public Object visit(Return returnValue, Object param) {

		// value(returnValue.getExpression());
		// address(returnValue.getExpression());

		out("<instruction>");

		return null;
	}

	// class Run(String name, List<Expression> expressions)
	// phase Identification { Feature featureDefinition }
	@Override
	public Object visit(Run run, Object param) {

		// value(run.expressions());
		// address(run.expressions());

		out("<instruction>");

		return null;
	}

}
