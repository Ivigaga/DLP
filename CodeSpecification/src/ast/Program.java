// Generated with VGen 2.0.0

package ast;

import ast.definition.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import java.util.Optional;
import org.antlr.v4.runtime.Token;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	program -> name:string global:global? methods:string* features:feature* run:run
*/
public class Program extends AbstractAST  {

    // ----------------------------------
    // Instance Variables

	// program -> name:string global? methods:string* feature* run
	private String name;
	private Optional<Global> global;
	private List<String> methods;
	private List<Feature> features;
	private Run run;

    // ----------------------------------
    // Constructors

	public Program(String name, Optional<Global> global, List<String> methods, List<Feature> features, Run run) {
		super();

		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

		if (global == null)
			global = Optional.empty();
		this.global = global;

		if (methods == null)
			methods = new ArrayList<>();
		this.methods = methods;

		if (features == null)
			features = new ArrayList<>();
		this.features = features;

		if (run == null)
			throw new IllegalArgumentException("Parameter 'run' can't be null. Pass a non-null value or use 'run?' in the abstract grammar");
		this.run = run;

		updatePositions(name, global, methods, features, run);
	}

	public Program(Object name, Object global, Object methods, Object features, Object run) {
		super();

        if (name == null)
            throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = (name instanceof Token) ? ((Token) name).getText() : (String) name;

        this.global = castOptional(global, Global.class);
        this.methods = castList(methods,
            unwrapIfContext
            .andThen(unwrapIfToken)
            .andThen(String.class::cast));

        this.features = castList(features, unwrapIfContext.andThen(Feature.class::cast));
        if (run == null)
            throw new IllegalArgumentException("Parameter 'run' can't be null. Pass a non-null value or use 'run?' in the abstract grammar");
		this.run = (Run) run;

		updatePositions(name, global, methods, features, run);
	}


    // ----------------------------------
    // program -> name:string global? methods:string* feature* run

	// Child 'name:string' 

	public void setName(String name) {
		if (name == null)
			throw new IllegalArgumentException("Parameter 'name' can't be null. Pass a non-null value or use 'string?' in the abstract grammar");
		this.name = name;

	}

    public String getName() {
        return name;
    }


	// Child 'global?' 

	public void setGlobal(Optional<Global> global) {
		if (global == null)
			global = Optional.empty();
		this.global = global;

	}

    public Optional<Global> getGlobal() {
        return global;
    }


	// Child 'methods:string*' 

	public void setMethods(List<String> methods) {
		if (methods == null)
			methods = new ArrayList<>();
		this.methods = methods;

	}

    public List<String> getMethods() {
        return methods;
    }

    public Stream<String> methods() {
        return methods.stream();
    }


	// Child 'feature*' 

	public void setFeatures(List<Feature> features) {
		if (features == null)
			features = new ArrayList<>();
		this.features = features;

	}

    public List<Feature> getFeatures() {
        return features;
    }

    public Stream<Feature> features() {
        return features.stream();
    }


	// Child 'run' 

	public void setRun(Run run) {
		if (run == null)
			throw new IllegalArgumentException("Parameter 'run' can't be null. Pass a non-null value or use 'run?' in the abstract grammar");
		this.run = run;

	}

    public Run getRun() {
        return run;
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Program{" + " name=" + this.getName() + " global=" + this.getGlobal() + " methods=" + this.getMethods() + " features=" + this.getFeatures() + " run=" + this.getRun() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
