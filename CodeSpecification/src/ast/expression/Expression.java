// Generated with VGen 2.0.0

package ast.expression;

import ast.*;
import ast.type.*;
import org.antlr.v4.runtime.Token;

// %% User Declarations -------------

    // Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	Expression -> 
	
	PHASE Typechecking
	Expression -> type:Type
	Expression -> lvalue:boolean
*/
public interface Expression extends AST {




    // --------------------------------
    // PHASE Typechecking

	// Attribute 'type:Type' 

	public void setType(Type type);
	public Type getType();

	// Attribute 'lvalue:boolean' 

	public void setLvalue(boolean lvalue);
	public boolean isLvalue();


    // %% User Members -------------------------

        // Methods/attributes in this section will be preserved. Delete if not needed

    // %% --------------------------------------
}
