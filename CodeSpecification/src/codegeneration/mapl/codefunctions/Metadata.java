// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.DefField;
import ast.Global;
import ast.Program;
import ast.definition.DefTuple;
import ast.definition.DefVariable;
import ast.definition.Feature;
import codegeneration.mapl.AbstractCodeFunction;
import codegeneration.mapl.MaplCodeSpecification;

public class Metadata extends AbstractCodeFunction {

    public Metadata(MaplCodeSpecification specification) {
        super(specification);
    }

    // class Program(String name, Optional<Global> global, List<String> methods,
    // List<Feature> features, Run run)
    @Override
    public Object visit(Program program, Object param) {

        // metadata(program.getGlobal());

        // metadata(program.features());
        // run(program.features());

        // execute(program.getRun());

        // #SOURCE {source_file}
        out("#source \"" + getSpecification().getSourceFile() + "\"");
        // metadata [global]
        metadata(program.getGlobal());

        return null;
    }

    // class Global(List<DefTuple> defTuples, List<DefVariable> defVariables)
    @Override
    public Object visit(Global global, Object param) {

        // metadata(global.defTuples());
        // run(global.defTuples());

        // metadata(global.defVariables());
        // run(global.defVariables());

        // metadata [defTuple*]
        metadata(global.defTuples());
        // metadata [defVariable*]
        metadata(global.defVariables());
        return null;
    }

    // class DefField(String field, Type Type)
    // phase Identification { DefTuple parentTuple }
    // phase MemoryAllocation { int address }
    @Override
    public Object visit(DefField defField, Object param) {

        // {getMaplTypeName(Type)}:{field}
        out(defField.getField() + ":" + MaplUtilities.getMaplTypeName(defField.getType()));

        return null;
    }

    // class DefTuple(String tuple, List<DefField> defFields)
    // phase MemoryAllocation { int size }
    @Override
    public Object visit(DefTuple defTuple, Object param) {

        // metadata(defTuple.defFields());

        // #type {tuple}: {
        out("#type " + defTuple.getTuple() + ": {");
        // metadata [defField*]
        metadata(defTuple.defFields());
        // }
        out(" }");

        return null;
    }

    // class DefVariable(String variable, Type Type)
    // phase MemoryAllocation { int address, String scope }
    @Override
    public Object visit(DefVariable defVariable, Object param) {

        // #<defVariable.scope> {variable}:{getMaplTypeName(Type)}
        out("#" + defVariable.getScope() + " " + defVariable.getVariable() + ":"
            + MaplUtilities.getMaplTypeName(defVariable.getType()));

        return null;
    }

    // class Feature(String name, List<DefVariable> parameters, Type returnType,
    // List<DefVariable> locals, List<Sentence> sentences)
    // phase Identification { boolean constructor }
    // phase Typechecking { boolean hasReturn }
    // phase MemoryAllocation { int paramSize, int localSize, int returnSize }
    @Override
    public Object visit(Feature feature, Object param) {

        // metadata(feature.parameters());
        // run(feature.parameters());

        // metadata(feature.locals());
        // run(feature.locals());

        // execute(feature.sentences());

        // #FUNC {name}
        out("#func " + feature.getName());
        // metadata [parameters]
        metadata(feature.parameters());

        // #RET {getMaplTypeName(returnType)}
        out("#ret " + MaplUtilities.getMaplTypeName(feature.getReturnType()));

        // metadata [locals]
        metadata(feature.locals());
        return null;
    }

}
