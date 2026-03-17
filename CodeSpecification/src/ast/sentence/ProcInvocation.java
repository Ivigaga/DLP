// Generated with VGen 2.0.0

package ast.sentence;

import ast.expression.*;
import ast.definition.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	ProcInvocation: Sentence -> name:string arguments:Expression*
	Sentence -> 
	
	PHASE Identification
	ProcInvocation -> featureDefinition:feature
	
	PHASE Typechecking
	Sentence -> parentFeature:feature
*/
public class ProcInvocation extends AbstractSentence  {

    // ----------------------------------
    // Instance Variables

	// ProcInvocation: Sentence -> string arguments:Expression*
	private String name;
	private List<Expression> arguments;

    // PHASE Identification
	private Feature featureDefinition;

    // ----------------------------------
    // Constructors

	public ProcInvocation(String name, List<Expression> arguments) {
		super();

		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

		if (arguments == null)
			arguments = new ArrayList<>();
		this.arguments = arguments;

		updatePositions(name, arguments);
	}

	public ProcInvocation(Object name, Object arguments) {
		super();

        if (name == null)
            throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = (name instanceof Token) ? ((Token) name).getText() : (String) name;

        this.arguments = castList(arguments, unwrapIfContext.andThen(Expression.class::cast));
		updatePositions(name, arguments);
	}


    // ----------------------------------
    // ProcInvocation: Sentence -> string arguments:Expression*

	// Child 'string' 

	public void setName(String name) {
		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

	}

    public String getName() {
        return name;
    }


	// Child 'arguments:Expression*' 

	public void setArguments(List<Expression> arguments) {
		if (arguments == null)
			arguments = new ArrayList<>();
		this.arguments = arguments;

	}

    public List<Expression> getArguments() {
        return arguments;
    }

    public Stream<Expression> arguments() {
        return arguments.stream();
    }



    // --------------------------------
    // PHASE Identification

	// Attribute 'featureDefinition:feature' 

	public void setFeatureDefinition(Feature featureDefinition) {
		if (featureDefinition == null)
			throw new IllegalArgumentException("Parameter 'featureDefinition' can't be null. Pass a non-null value or use 'feature?' in the abstract grammar");
		this.featureDefinition = featureDefinition;

	}

    public Feature getFeatureDefinition() {
        return featureDefinition;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "ProcInvocation{" + " name=" + this.getName() + " arguments=" + this.getArguments() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
