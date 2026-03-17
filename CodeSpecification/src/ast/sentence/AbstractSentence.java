// Generated with VGen 2.0.0

package ast.sentence;

import ast.*;
import ast.definition.*;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	Sentence -> 
	
	PHASE Typechecking
	Sentence -> parentFeature:feature
*/
public abstract class AbstractSentence extends AbstractAST implements Sentence {

    // ----------------------------------
    // Instance Variables


    // PHASE Typechecking
	private Feature parentFeature;



    // --------------------------------
    // PHASE Typechecking

	// Attribute 'parentFeature:feature' 

	public void setParentFeature(Feature parentFeature) {
		if (parentFeature == null)
			throw new IllegalArgumentException("Parameter 'parentFeature' can't be null. Pass a non-null value or use 'feature?' in the abstract grammar");
		this.parentFeature = parentFeature;

	}

    public Feature getParentFeature() {
        return parentFeature;
    }



    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
