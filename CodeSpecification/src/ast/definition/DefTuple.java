// Generated with VGen 2.0.0

package ast.definition;

import ast.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	defTuple: Definition -> tuple:string defFields:defField*
	Definition -> 
	
	PHASE MemoryAllocation
	defTuple -> size:int
*/
public class DefTuple extends AbstractDefinition  {

    // ----------------------------------
    // Instance Variables

	// defTuple: Definition -> tuple:string defField*
	private String tuple;
	private List<DefField> defFields;

    // PHASE MemoryAllocation
	private int size;

    // ----------------------------------
    // Constructors

	public DefTuple(String tuple, List<DefField> defFields) {
		super();

		if (tuple == null)
			throw new IllegalArgumentException("Parameter 'tuple' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tuple = tuple;

		if (defFields == null)
			defFields = new ArrayList<>();
		this.defFields = defFields;

		updatePositions(tuple, defFields);
	}

	public DefTuple(Object tuple, Object defFields) {
		super();

        if (tuple == null)
            throw new IllegalArgumentException("Parameter 'tuple' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tuple = (tuple instanceof Token) ? ((Token) tuple).getText() : (String) tuple;

        this.defFields = castList(defFields, unwrapIfContext.andThen(DefField.class::cast));
		updatePositions(tuple, defFields);
	}


    // ----------------------------------
    // defTuple: Definition -> tuple:string defField*

	// Child 'tuple:string' 

	public void setTuple(String tuple) {
		if (tuple == null)
			throw new IllegalArgumentException("Parameter 'tuple' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.tuple = tuple;

	}

    public String getTuple() {
        return tuple;
    }


	// Child 'defField*' 

	public void setDefFields(List<DefField> defFields) {
		if (defFields == null)
			defFields = new ArrayList<>();
		this.defFields = defFields;

	}

    public List<DefField> getDefFields() {
        return defFields;
    }

    public Stream<DefField> defFields() {
        return defFields.stream();
    }



    // --------------------------------
    // PHASE MemoryAllocation

	// Attribute 'size:int' 

	public void setSize(int size) {
		this.size = size;

	}

    public int getSize() {
        return size;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "DefTuple{" + " tuple=" + this.getTuple() + " defFields=" + this.getDefFields() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
