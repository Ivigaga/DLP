// Generated with VGen 2.0.0

package ast.expression;

import ast.type.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	ArrayAccess: Expression -> name:Expression index:Expression
	Expression -> 
	
	PHASE Typechecking
	Expression -> type:Type
	Expression -> lvalue:boolean
*/
public class ArrayAccess extends AbstractExpression  {

    // ----------------------------------
    // Instance Variables

	// ArrayAccess: Expression -> name:Expression index:Expression
	private Expression name;
	private Expression index;

    // ----------------------------------
    // Constructors

	public ArrayAccess(Expression name, Expression index) {
		super();

		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = name;

		if (index == null)
			throw new IllegalArgumentException("Parameter 'index' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.index = index;

		updatePositions(name, index);
	}

	public ArrayAccess(Object name, Object index) {
		super();

        if (name == null)
            throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = (Expression) name;

        if (index == null)
            throw new IllegalArgumentException("Parameter 'index' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.index = (Expression) index;

		updatePositions(name, index);
	}


    // ----------------------------------
    // ArrayAccess: Expression -> name:Expression index:Expression

	// Child 'name:Expression' 

	public void setName(Expression name) {
		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = name;

	}

    public Expression getName() {
        return name;
    }


	// Child 'index:Expression' 

	public void setIndex(Expression index) {
		if (index == null)
			throw new IllegalArgumentException("Parameter 'index' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.index = index;

	}

    public Expression getIndex() {
        return index;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "ArrayAccess{" + " name=" + this.getName() + " index=" + this.getIndex() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
