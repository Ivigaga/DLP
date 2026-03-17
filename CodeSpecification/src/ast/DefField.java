// Generated with VGen 2.0.0

package ast;

import ast.type.*;
import ast.definition.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	defField -> field:string Type:Type
	
	PHASE Identification
	defField -> parentTuple:defTuple
	
	PHASE MemoryAllocation
	defField -> address:int
*/
public class DefField extends AbstractAST  {

    // ----------------------------------
    // Instance Variables

	// defField -> field:string Type:Type
	private String field;
	private Type Type;

    // PHASE Identification
	private DefTuple parentTuple;

    // PHASE MemoryAllocation
	private int address;

    // ----------------------------------
    // Constructors

	public DefField(String field, Type Type) {
		super();

		if (field == null)
			throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = field;

		if (Type == null)
			throw new IllegalArgumentException("Parameter 'Type' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.Type = Type;

		updatePositions(field, Type);
	}

	public DefField(Object field, Object Type) {
		super();

        if (field == null)
            throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = (field instanceof Token) ? ((Token) field).getText() : (String) field;

        if (Type == null)
            throw new IllegalArgumentException("Parameter 'Type' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.Type = (Type) Type;

		updatePositions(field, Type);
	}


    // ----------------------------------
    // defField -> field:string Type:Type

	// Child 'field:string' 

	public void setField(String field) {
		if (field == null)
			throw new IllegalArgumentException("Parameter 'field' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.field = field;

	}

    public String getField() {
        return field;
    }


	// Child 'Type:Type' 

	public void setType(Type Type) {
		if (Type == null)
			throw new IllegalArgumentException("Parameter 'Type' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.Type = Type;

	}

    public Type getType() {
        return Type;
    }



    // --------------------------------
    // PHASE Identification

	// Attribute 'parentTuple:defTuple' 

	public void setParentTuple(DefTuple parentTuple) {
		if (parentTuple == null)
			throw new IllegalArgumentException("Parameter 'parentTuple' can't be null. Pass a non-null value or use 'defTuple?' in the abstract grammar");
		this.parentTuple = parentTuple;

	}

    public DefTuple getParentTuple() {
        return parentTuple;
    }



    // --------------------------------
    // PHASE MemoryAllocation

	// Attribute 'address:int' 

	public void setAddress(int address) {
		this.address = address;

	}

    public int getAddress() {
        return address;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "DefField{" + " field=" + this.getField() + " Type=" + this.getType() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
