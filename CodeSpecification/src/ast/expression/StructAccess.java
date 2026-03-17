// Generated with VGen 2.0.0

package ast.expression;

import ast.type.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	StructAccess: Expression -> name:Expression field:string
	Expression -> 
	
	PHASE Typechecking
	Expression -> type:Type
	Expression -> lvalue:boolean
*/
public class StructAccess extends AbstractExpression  {

    // ----------------------------------
    // Instance Variables

	// StructAccess: Expression -> name:Expression field:string
	private Expression name;
	private String field;

    // ----------------------------------
    // Constructors

	public StructAccess(Expression name, String field) {
		super();

		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = name;

		if (field == null)
			throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = field;

		updatePositions(name, field);
	}

	public StructAccess(Object name, Object field) {
		super();

        if (name == null)
            throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = (Expression) name;

        if (field == null)
            throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = (field instanceof Token) ? ((Token) field).getText() : (String) field;

		updatePositions(name, field);
	}


    // ----------------------------------
    // StructAccess: Expression -> name:Expression field:string

	// Child 'name:Expression' 

	public void setName(Expression name) {
		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'Expression?' in the abstract grammar");
		this.name = name;

	}

    public Expression getName() {
        return name;
    }


	// Child 'field:string' 

	public void setField(String field) {
		if (field == null)
			throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = field;

	}

    public String getField() {
        return field;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "StructAccess{" + " name=" + this.getName() + " field=" + this.getField() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
