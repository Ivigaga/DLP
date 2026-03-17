// Generated with VGen 2.0.0

package ast.definition;

import ast.type.*;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	defVariable: Definition -> variable:string Type:Type
	Definition -> 
	
	PHASE MemoryAllocation
	defVariable -> address:int
	defVariable -> scope:string
*/
public class DefVariable extends AbstractDefinition  {

    // ----------------------------------
    // Instance Variables

	// defVariable: Definition -> variable:string Type:Type
	private String variable;
	private Type Type;

    // PHASE MemoryAllocation
	private int address;
	private String scope;

    // ----------------------------------
    // Constructors

	public DefVariable(String variable, Type Type) {
		super();

		if (variable == null)
			throw new IllegalArgumentException("Parameter 'variable' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.variable = variable;

		if (Type == null)
			throw new IllegalArgumentException("Parameter 'Type' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.Type = Type;

		updatePositions(variable, Type);
	}

	public DefVariable(Object variable, Object Type) {
		super();

        if (variable == null)
            throw new IllegalArgumentException("Parameter 'variable' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.variable = (variable instanceof Token) ? ((Token) variable).getText() : (String) variable;

        if (Type == null)
            throw new IllegalArgumentException("Parameter 'Type' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.Type = (Type) Type;

		updatePositions(variable, Type);
	}


    // ----------------------------------
    // defVariable: Definition -> variable:string Type:Type

	// Child 'variable:string' 

	public void setVariable(String variable) {
		if (variable == null)
			throw new IllegalArgumentException("Parameter 'variable' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.variable = variable;

	}

    public String getVariable() {
        return variable;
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
    // PHASE MemoryAllocation

	// Attribute 'address:int' 

	public void setAddress(int address) {
		this.address = address;

	}

    public int getAddress() {
        return address;
    }


	// Attribute 'scope:string' 

	public void setScope(String scope) {
		if (scope == null)
			throw new IllegalArgumentException("Parameter 'scope' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.scope = scope;

	}

    public String getScope() {
        return scope;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "DefVariable{" + " variable=" + this.getVariable() + " Type=" + this.getType() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
