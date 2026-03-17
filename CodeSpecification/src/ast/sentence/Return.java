// Generated with VGen 2.0.0

package ast.sentence;

import ast.expression.*;
import ast.definition.*;
import java.util.Optional;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	Return: Sentence -> expression:Expression?
	Sentence -> 
	
	PHASE Typechecking
	Sentence -> parentFeature:feature
*/
public class Return extends AbstractSentence  {

    // ----------------------------------
    // Instance Variables

	// Return: Sentence -> Expression?
	private Optional<Expression> expression;

    // ----------------------------------
    // Constructors

	public Return(Optional<Expression> expression) {
		super();

		if (expression == null)
			expression = Optional.empty();
		this.expression = expression;

		updatePositions(expression);
	}

	public Return(Object expression) {
		super();

        this.expression = castOptional(expression, Expression.class);
		updatePositions(expression);
	}


    // ----------------------------------
    // Return: Sentence -> Expression?

	// Child 'Expression?' 

	public void setExpression(Optional<Expression> expression) {
		if (expression == null)
			expression = Optional.empty();
		this.expression = expression;

	}

    public Optional<Expression> getExpression() {
        return expression;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Return{" + " expression=" + this.getExpression() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
