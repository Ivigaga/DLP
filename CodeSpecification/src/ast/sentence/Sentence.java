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
public interface Sentence extends AST {




    // --------------------------------
    // PHASE Typechecking

	// Attribute 'parentFeature:feature' 

	public void setParentFeature(Feature parentFeature);
	public Feature getParentFeature();


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
