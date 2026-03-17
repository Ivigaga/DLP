// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.Program;
import ast.definition.DefTuple;
import ast.definition.DefVariable;
import ast.definition.Feature;
import codegeneration.mapl.AbstractCodeFunction;
import codegeneration.mapl.MaplCodeSpecification;

public class Run extends AbstractCodeFunction {

    public Run(MaplCodeSpecification specification) {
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

        // metadata [program]
        metadata(program);
        // execute [run]
        execute(program.getRun());
        // HALT
        out("halt");
        // run [feature*]
        run(program.features());

        return null;
    }

    // class DefTuple(String tuple, List<DefField> defFields)
    // phase MemoryAllocation { int size }
    @Override
    public Object visit(DefTuple defTuple, Object param) {

        // metadata(defTuple.defFields());

        System.out.println("ERROR: No se puede correr una definición de tupla");

        return null;
    }

    // class DefVariable(String variable, Type Type)
    // phase MemoryAllocation { int address, String scope }
    @Override
    public Object visit(DefVariable defVariable, Object param) {

        System.out.println("ERROR: No se puede correr una definición de variable");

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

        // metadata[feature]
        metadata(feature);
        // {name}:
        out(feature.getName() + ":");
        // ENTER {feature.localSize}
        out("enter " + feature.getLocalSize());
        // execute[Sentece*]
        execute(feature.sentences());
        // if (!feature.hasReturn) {
        if (!feature.isHasReturn()) {
            // RET { feature.returnSize},{ feature.localSize },{ feature.paramSize }
            out("ret " + feature.getReturnSize() + "," + feature.getLocalSize() + "," + feature.getParamSize());

        }
        return null;
    }

}
