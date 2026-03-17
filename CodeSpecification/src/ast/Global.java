// Generated with VGen 2.0.0

package ast;

import ast.definition.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import visitor.Visitor;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	global -> defTuples:defTuple* defVariables:defVariable*
*/
public class Global extends AbstractAST  {

    // ----------------------------------
    // Instance Variables

	// global -> defTuple* defVariable*
	private List<DefTuple> defTuples;
	private List<DefVariable> defVariables;

    // ----------------------------------
    // Constructors

	public Global(List<DefTuple> defTuples, List<DefVariable> defVariables) {
		super();

		if (defTuples == null)
			defTuples = new ArrayList<>();
		this.defTuples = defTuples;

		if (defVariables == null)
			defVariables = new ArrayList<>();
		this.defVariables = defVariables;

		updatePositions(defTuples, defVariables);
	}

	public Global(Object defTuples, Object defVariables) {
		super();

        this.defTuples = castList(defTuples, unwrapIfContext.andThen(DefTuple.class::cast));
        this.defVariables = castList(defVariables, unwrapIfContext.andThen(DefVariable.class::cast));
		updatePositions(defTuples, defVariables);
	}


    // ----------------------------------
    // global -> defTuple* defVariable*

	// Child 'defTuple*' 

	public void setDefTuples(List<DefTuple> defTuples) {
		if (defTuples == null)
			defTuples = new ArrayList<>();
		this.defTuples = defTuples;

	}

    public List<DefTuple> getDefTuples() {
        return defTuples;
    }

    public Stream<DefTuple> defTuples() {
        return defTuples.stream();
    }


	// Child 'defVariable*' 

	public void setDefVariables(List<DefVariable> defVariables) {
		if (defVariables == null)
			defVariables = new ArrayList<>();
		this.defVariables = defVariables;

	}

    public List<DefVariable> getDefVariables() {
        return defVariables;
    }

    public Stream<DefVariable> defVariables() {
        return defVariables.stream();
    }


    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "Global{" + " defTuples=" + this.getDefTuples() + " defVariables=" + this.getDefVariables() + "}";
    }


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
