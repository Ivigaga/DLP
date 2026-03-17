// Generated with VGen 2.0.0

package ast.expression;

import ast.type.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	Negative: Expression -> value:Expression
	Expression -> 
	
	PHASE Typechecking
	Expression -> type:Type
	Expression -> lvalue:boolean
*/
public class Negative extends AbstractExpression  {

    // ----------------------------------
    // Instance Variables

	// Negative: Expression -> value:Expression
	private Expression value;

    // ----------------------------------
    // Constructors

	public Negative(Expression value) {
		super();

		if (value == null)
			throw new IllegalArgumentException("Parameter 'value' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.value = value;

		updatePositions(value);
	}

	public Negative(Object value) {
		super();

        if (value == null)
            throw new IllegalArgumentException("Parameter 'value' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.value = (Expression) value;

		updatePositions(value);
	}


    // ----------------------------------
    // Negative: Expression -> value:Expression

	// Child 'value:Expression' 

	public void setValue(Expression value) {
		if (value == null)
			throw new IllegalArgumentException("Parameter 'value' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.value = value;

	}

    public Expression getValue() {
        return value;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Negative{" + " value=" + this.getValue() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
