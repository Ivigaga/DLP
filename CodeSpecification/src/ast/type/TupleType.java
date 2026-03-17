// Generated with VGen 2.0.0

package ast.type;

import ast.definition.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

// Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	tupleType: Type -> tupleName:string
	Type -> 
	
	PHASE Identification
	tupleType -> tupleDefinition:defTuple
*/
public class TupleType extends AbstractType  {

    // ----------------------------------
    // Instance Variables

	// tupleType: Type -> tupleName:string
	private String tupleName;

    // PHASE Identification
	private DefTuple tupleDefinition;

    // ----------------------------------
    // Constructors

	public TupleType(String tupleName) {
		super();

		if (tupleName == null)
			throw new IllegalArgumentException("Parameter 'tupleName' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tupleName = tupleName;

		updatePositions(tupleName);
	}

	public TupleType(Object tupleName) {
		super();

        if (tupleName == null)
            throw new IllegalArgumentException("Parameter 'tupleName' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tupleName = (tupleName instanceof Token) ? ((Token) tupleName).getText() : (String) tupleName;

		updatePositions(tupleName);
	}


    // ----------------------------------
    // tupleType: Type -> tupleName:string

	// Child 'tupleName:string' 

	public void setTupleName(String tupleName) {
		if (tupleName == null)
			throw new IllegalArgumentException("Parameter 'tupleName' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tupleName = tupleName;

	}

    public String getTupleName() {
        return tupleName;
    }



    // --------------------------------
    // PHASE Identification

	// Attribute 'tupleDefinition:defTuple' 

	public void setTupleDefinition(DefTuple tupleDefinition) {
		if (tupleDefinition == null)
			throw new IllegalArgumentException("Parameter 'tupleDefinition' can't be null. Pass a non-null value or use 'defTuple?' in the abstract grammar");
		this.tupleDefinition = tupleDefinition;

	}

    public DefTuple getTupleDefinition() {
        return tupleDefinition;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "TupleType{" + " tupleName=" + this.getTupleName() + "}";
    }


    // %% User Members -------------------------

    // Methods/attributes in this section will be preserved. Delete if not needed
    @Override
    public String getName() {
        return "tuple";
    }

    @Override
    public int getSize() {
        return tupleDefinition.getSize();
    }
    // %% --------------------------------------
}
