// Generated with VGen 2.0.0

package ast.sentence;

import ast.expression.*;
import ast.definition.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	Until: Sentence -> assignments:Assignment* expression:Expression body:Sentence*
	Sentence -> 
	
	PHASE Typechecking
	Sentence -> parentFeature:feature
*/
public class Until extends AbstractSentence  {

    // ----------------------------------
    // Instance Variables

	// Until: Sentence -> Assignment* Expression body:Sentence*
	private List<Assignment> assignments;
	private Expression expression;
	private List<Sentence> body;

    // ----------------------------------
    // Constructors

	public Until(List<Assignment> assignments, Expression expression, List<Sentence> body) {
		super();

		if (assignments == null)
			assignments = new ArrayList<>();
		this.assignments = assignments;

		if (expression == null)
			throw new IllegalArgumentException("Parameter 'expression' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.expression = expression;

		if (body == null)
			body = new ArrayList<>();
		this.body = body;

		updatePositions(assignments, expression, body);
	}

	public Until(Object assignments, Object expression, Object body) {
		super();

        this.assignments = castList(assignments, unwrapIfContext.andThen(Assignment.class::cast));
        if (expression == null)
            throw new IllegalArgumentException("Parameter 'expression' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.expression = (Expression) expression;

        this.body = castList(body, unwrapIfContext.andThen(Sentence.class::cast));
		updatePositions(assignments, expression, body);
	}


    // ----------------------------------
    // Until: Sentence -> Assignment* Expression body:Sentence*

	// Child 'Assignment*' 

	public void setAssignments(List<Assignment> assignments) {
		if (assignments == null)
			assignments = new ArrayList<>();
		this.assignments = assignments;

	}

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public Stream<Assignment> assignments() {
        return assignments.stream();
    }


	// Child 'Expression' 

	public void setExpression(Expression expression) {
		if (expression == null)
			throw new IllegalArgumentException("Parameter 'expression' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.expression = expression;

	}

    public Expression getExpression() {
        return expression;
    }


	// Child 'body:Sentence*' 

	public void setBody(List<Sentence> body) {
		if (body == null)
			body = new ArrayList<>();
		this.body = body;

	}

    public List<Sentence> getBody() {
        return body;
    }

    public Stream<Sentence> body() {
        return body.stream();
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Until{" + " assignments=" + this.getAssignments() + " expression=" + this.getExpression() + " body=" + this.getBody() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
