package codegeneration;

import ast.AST;
import ast.Global;
import ast.definition.DefTuple;
import ast.definition.Feature;
import visitor.DefaultVisitor;

public class MemoryAllocation extends DefaultVisitor {

    public void process(AST ast) {
        ast.accept(this, null);
    }

    // Visit Methods --------------------------------------------------------------

    // class Global(List<DefTuple> defTuples, List<DefVariable> defVariables)
    @Override
    public Object visit(Global global, Object param) {

        // global.getDefTuples().forEach(defTuple -> defTuple.accept(this, param));
        // global.getDefVariables().forEach(defVariable -> defVariable.accept(this,
        // param));
        super.visit(global, param);

        int address = 0;
        // for (def in defVariable){def.address = address; address += def .type.size;}
        for (var defVariable : global.getDefVariables()) {
            defVariable.setAddress(address);
            address += defVariable.getType().getSize();
            // defVariable*.scope = “Global”
            defVariable.setScope("Global");
        }

        return null;
    }

    // class DefTuple(String tuple, List<DefField> defFields)
    // phase MemoryAllocation { int size }
    @Override
    public Object visit(DefTuple defTuple, Object param) {

        int address = 0;
        // for (def in defField){def.address = address; address += def .type.size;}
        for (var defField : defTuple.getDefFields()) {
            defField.setAddress(address);
            address += defField.getType().getSize();
        }

        // defTuple.getDefFields().forEach(defField -> defField.accept(this, param));
        super.visit(defTuple, param);

        // defTuple.size = address
        defTuple.setSize(address);
        return null;
    }

    // class Feature(String name, List<DefVariable> parameters, Type returnType,
    // List<DefVariable> locals, List<Sentence> sentences)
    // phase Identification { boolean constructor }
    // phase Typechecking { boolean hasReturn }
    // phase MemoryAllocation { int paramSize, int localSize, int returnSize }
    @Override
    public Object visit(Feature feature, Object param) {

        // for (def in parameters.reversed()){def.address = paramAddress + 4;
        // paramAddress += def .type.size;}
        int paramAddress = 4;
        for (var defVariable : feature.getParameters().reversed()) {

            defVariable.setAddress(paramAddress);
            paramAddress += defVariable.getType().getSize();
            // parameters.scope = “Param”
            defVariable.setScope("Param");
        }

        // for (def in locals){ localAddress += def .type.size; def.address = -
        // localAddress; }
        int localAddress = 0;
        for (var defVariable : feature.getLocals()) {
            localAddress += defVariable.getType().getSize();
            defVariable.setAddress(-localAddress);
            // locals.scope = “Local”
            defVariable.setScope("Local");
        }

        // feature.getParameters().forEach(defVariable -> defVariable.accept(this,
        // param));
        // feature.getReturnType().accept(this, param);
        // feature.getLocals().forEach(defVariable -> defVariable.accept(this, param));
        // feature.getSentences().forEach(sentence -> sentence.accept(this, param));
        super.visit(feature, param);

        // paramSize = paramAddress-4
        feature.setParamSize(paramAddress - 4);
        // localSize = localAddress
        feature.setLocalSize(localAddress);
        // returnSize = returnType.size
        feature.setReturnSize(feature.getReturnType().getSize());
        return null;
    }

}
