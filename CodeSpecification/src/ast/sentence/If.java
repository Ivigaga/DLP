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
	If: Sentence -> expression:Expression body:Sentence* else_body:Sentence*
	Sentence -> 
	
	PHASE Typechecking
	Sentence -> parentFeature:feature
*/
public class If extends AbstractSentence  {

    // ----------------------------------
    // Instance Variables

	// If: Sentence -> Expression body:Sentence* else_body:Sentence*
	private Expression expression;
	private List<Sentence> body;
	private List<Sentence> else_body;

    // ----------------------------------
    // Constructors

	public If(Expression expression, List<Sentence> body, List<Sentence> else_body) {
		super();

		if (expression == null)
			throw new IllegalArgumentException("Parameter 'expression' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.expression = expression;

		if (body == null)
			body = new ArrayList<>();
		this.body = body;

		if (else_body == null)
			else_body = new ArrayList<>();
		this.else_body = else_body;

		updatePositions(expression, body, else_body);
	}

	public If(Object expression, Object body, Object else_body) {
		super();

        if (expression == null)
            throw new IllegalArgumentException("Parameter 'expression' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.expression = (Expression) expression;

        this.body = castList(body, unwrapIfContext.andThen(Sentence.class::cast));
        this.else_body = castList(else_body, unwrapIfContext.andThen(Sentence.class::cast));
		updatePositions(expression, body, else_body);
	}


    // ----------------------------------
    // If: Sentence -> Expression body:Sentence* else_body:Sentence*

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


	// Child 'else_body:Sentence*' 

	public void setElse_body(List<Sentence> else_body) {
		if (else_body == null)
			else_body = new ArrayList<>();
		this.else_body = else_body;

	}

    public List<Sentence> getElse_body() {
        return else_body;
    }

    public Stream<Sentence> else_body() {
        return else_body.stream();
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "If{" + " expression=" + this.getExpression() + " body=" + this.getBody() + " else_body=" + this.getElse_body() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
