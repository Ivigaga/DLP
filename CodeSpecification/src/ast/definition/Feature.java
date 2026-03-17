// Generated with VGen 2.0.0

package ast.definition;

import ast.type.*;
import ast.sentence.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	feature: Definition -> name:string parameters:defVariable* returnType:Type locals:defVariable* sentences:Sentence*
	Definition -> 
	
	PHASE Identification
	feature -> constructor:boolean
	
	PHASE Typechecking
	feature -> hasReturn:boolean
	
	PHASE MemoryAllocation
	feature -> paramSize:int
	feature -> localSize:int
	feature -> returnSize:int
*/
public class Feature extends AbstractDefinition  {

    // ----------------------------------
    // Instance Variables

	// feature: Definition -> name:string parameters:defVariable* returnType:Type locals:defVariable* sentences:Sentence*
	private String name;
	private List<DefVariable> parameters;
	private Type returnType;
	private List<DefVariable> locals;
	private List<Sentence> sentences;

    // PHASE Identification
	private boolean constructor;

    // PHASE Typechecking
	private boolean hasReturn;

    // PHASE MemoryAllocation
	private int paramSize;
	private int localSize;
	private int returnSize;

    // ----------------------------------
    // Constructors

	public Feature(String name, List<DefVariable> parameters, Type returnType, List<DefVariable> locals, List<Sentence> sentences) {
		super();

		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

		if (parameters == null)
			parameters = new ArrayList<>();
		this.parameters = parameters;

		if (returnType == null)
			throw new IllegalArgumentException("Parameter 'returnType' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.returnType = returnType;

		if (locals == null)
			locals = new ArrayList<>();
		this.locals = locals;

		if (sentences == null)
			sentences = new ArrayList<>();
		this.sentences = sentences;

		updatePositions(name, parameters, returnType, locals, sentences);
	}

	public Feature(Object name, Object parameters, Object returnType, Object locals, Object sentences) {
		super();

        if (name == null)
            throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = (name instanceof Token) ? ((Token) name).getText() : (String) name;

        this.parameters = castList(parameters, unwrapIfContext.andThen(DefVariable.class::cast));
        if (returnType == null)
            throw new IllegalArgumentException("Parameter 'returnType' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.returnType = (Type) returnType;

        this.locals = castList(locals, unwrapIfContext.andThen(DefVariable.class::cast));
        this.sentences = castList(sentences, unwrapIfContext.andThen(Sentence.class::cast));
		updatePositions(name, parameters, returnType, locals, sentences);
	}


    // ----------------------------------
    // feature: Definition -> name:string parameters:defVariable* returnType:Type locals:defVariable* sentences:Sentence*

	// Child 'name:string' 

	public void setName(String name) {
		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

	}

    public String getName() {
        return name;
    }


	// Child 'parameters:defVariable*' 

	public void setParameters(List<DefVariable> parameters) {
		if (parameters == null)
			parameters = new ArrayList<>();
		this.parameters = parameters;

	}

    public List<DefVariable> getParameters() {
        return parameters;
    }

    public Stream<DefVariable> parameters() {
        return parameters.stream();
    }


	// Child 'returnType:Type' 

	public void setReturnType(Type returnType) {
		if (returnType == null)
			throw new IllegalArgumentException("Parameter 'returnType' can't be null. Pass a non-null value or use 'Type?' in the abstract grammar");
		this.returnType = returnType;

	}

    public Type getReturnType() {
        return returnType;
    }


	// Child 'locals:defVariable*' 

	public void setLocals(List<DefVariable> locals) {
		if (locals == null)
			locals = new ArrayList<>();
		this.locals = locals;

	}

    public List<DefVariable> getLocals() {
        return locals;
    }

    public Stream<DefVariable> locals() {
        return locals.stream();
    }


	// Child 'sentences:Sentence*' 

	public void setSentences(List<Sentence> sentences) {
		if (sentences == null)
			sentences = new ArrayList<>();
		this.sentences = sentences;

	}

    public List<Sentence> getSentences() {
        return sentences;
    }

    public Stream<Sentence> sentences() {
        return sentences.stream();
    }



    // --------------------------------
    // PHASE Identification

	// Attribute 'constructor:boolean' 

	public void setConstructor(boolean constructor) {
		this.constructor = constructor;

	}

    public boolean isConstructor() {
        return constructor;
    }



    // --------------------------------
    // PHASE Typechecking

	// Attribute 'hasReturn:boolean' 

	public void setHasReturn(boolean hasReturn) {
		this.hasReturn = hasReturn;

	}

    public boolean isHasReturn() {
        return hasReturn;
    }



    // --------------------------------
    // PHASE MemoryAllocation

	// Attribute 'paramSize:int' 

	public void setParamSize(int paramSize) {
		this.paramSize = paramSize;

	}

    public int getParamSize() {
        return paramSize;
    }


	// Attribute 'localSize:int' 

	public void setLocalSize(int localSize) {
		this.localSize = localSize;

	}

    public int getLocalSize() {
        return localSize;
    }


	// Attribute 'returnSize:int' 

	public void setReturnSize(int returnSize) {
		this.returnSize = returnSize;

	}

    public int getReturnSize() {
        return returnSize;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Feature{" + " name=" + this.getName() + " parameters=" + this.getParameters() + " returnType=" + this.getReturnType() + " locals=" + this.getLocals() + " sentences=" + this.getSentences() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
