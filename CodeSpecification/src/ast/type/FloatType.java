// Generated with VGen 2.0.0

package ast.type;

import visitor.Visitor;

// %% User Declarations -------------

// Declarations (e.g. imports) in this section will be preserved. Delete if not needed

// %% -------------------------------

/*
	floatType: Type -> 
	Type -> 
*/
public class FloatType extends AbstractType  {



    // ----------------------------------
    // Helper methods

    @Override
    public Object accept(Visitor v, Object param) {
        return v.visit(this, param);
    }

    @Override
    public String toString() {
        return "FloatType{" + "}";
    }


    // %% User Members -------------------------

    // Methods/attributes in this section will be preserved. Delete if not needed
    @Override
    public String getName() {
        return "float";
    }

    @Override
    public int getSize() {
        return 4;
    }

    // %% --------------------------------------
}
