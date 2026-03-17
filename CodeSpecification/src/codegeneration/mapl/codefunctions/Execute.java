// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import ast.Position;
import ast.Run;
import ast.expression.Expression;
import ast.sentence.*;
import codegeneration.mapl.AbstractCodeFunction;
import codegeneration.mapl.MaplCodeSpecification;

public class Execute extends AbstractCodeFunction {

    public Execute(MaplCodeSpecification specification) {
        super(specification);
    }

    // class Print(List<Expression> expressions)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Print print, Object param) {

        // value(print.expressions());
        // address(print.expressions());
        // line(Print.start)
        line(print.start());
        // for(Expression:exp in Expression*){
        for (Expression exp : print.getExpressions()) {
            // value[exp]
            value(exp);
            // OUT<getMaplSuffix(exp.type)>
            out("out" + MaplUtilities.getMaplSuffix(exp.getType()));
        }
        return null;
    }

    // class Println(List<Expression> expressions)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Println println, Object param) {

        // value(println.expressions());
        // address(println.expressions());

        // line(Println.start)
        line(println.start());
        // for(Expression:exp in Expression*){
        for (Expression exp : println.getExpressions()) {
            // value[exp]
            value(exp);
            // OUT<getMaplSuffix(exp.type)>
            out("out" + MaplUtilities.getMaplSuffix(exp.getType()));
        }
        // PUSHB 10
        out("pushb 10");
        // OUTB
        out("outb");

        return null;
    }

    // class Read(List<Expression> expressions)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Read read, Object param) {

        // value(read.expressions());
        // address(read.expressions());
        // line(Read.start)
        line(read.start());
        // for(Expression exp : Expression*){
        for (Expression exp : read.getExpressions()) {
            // address[exp]
            address(exp);
            // IN<getMaplSuffix(exp.type)>
            out("in" + MaplUtilities.getMaplSuffix(exp.getType()));
            // STORE<getMaplSuffix(exp.type)>
            out("store" + MaplUtilities.getMaplSuffix(exp.getType()));
        }
        return null;
    }

    // class Assignment(Expression left, Expression right)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Assignment assignment, Object param) {

        // value(assignment.getLeft());
        // address(assignment.getLeft());

        // value(assignment.getRight());
        // address(assignment.getRight());
        // line(Assignment.start)
        line(assignment.start());
        // address [left]
        address(assignment.getLeft());
        // value [right]
        value(assignment.getRight());
        // STORE<getMaplSuffix(left.type)>
        out("store" + MaplUtilities.getMaplSuffix(assignment.getLeft().getType()));

        return null;
    }

    // class If(Expression expression, List<Sentence> body, List<Sentence>
    // else_body)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(If ifValue, Object param) {

        // value(ifValue.getExpression());
        // address(ifValue.getExpression());

        // execute(ifValue.body());

        // execute(ifValue.else_body());
        // line(If.start)
        line(ifValue.start());
        // n=getLabelNumber();
        String n = MaplUtilities.getLabelNumber();
        // value[expression]
        value(ifValue.getExpression());
        // JZ Else _{n}
        out("jz Else_" + n);
        // execute[body]
        execute(ifValue.body());
        // JMP IfEnd_{n}
        out("jmp IfEnd_" + n);
        // Else_{n}:
        out("Else_" + n + ":");
        // execute[else_body]
        execute(ifValue.else_body());
        // IfEnd_{n}:
        out("IfEnd_" + n + ":");

        return null;
    }

    // class Until(List<Assignment> assignments, Expression expression,
    // List<Sentence> body)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Until until, Object param) {

        // execute(until.assignments());

        // value(until.getExpression());
        // address(until.getExpression());

        // execute(until.body());
        // line(Until.start)
        line(until.start());
        // n=getLabelNumber();
        String n = MaplUtilities.getLabelNumber();
        // execute[Assigment*]
        execute(until.assignments());
        // Until_{n}:
        out("Until_" + n + ":");
        // value[expression]
        value(until.getExpression());
        // JNZ UntilEnd _{n}
        out("jnz UntilEnd_" + n);
        // execute[body]
        execute(until.body());
        // JMP Until_{n}
        out("jmp Until_" + n);
        // UntilEnd_{n}:
        out("UntilEnd_" + n + ":");

        return null;
    }

    // class ProcInvocation(String name, List<Expression> arguments)
    // phase Identification { Feature featureDefinition }
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(ProcInvocation procInvocation, Object param) {

        // value(procInvocation.arguments());
        // address(procInvocation.arguments());
        // line(ProcInvocation.start)
        line(procInvocation.start());
        // value [arguments]
        value(procInvocation.arguments());
        // CALL {name}
        out("call " + procInvocation.getName());
        // if(ProcInvocation.featureDefinition.hasReturn)
        if (procInvocation.getFeatureDefinition().isHasReturn()) {
            // POP< getMaplSuffix(ProcInvocation.featureDefinition.returnType)>
            out("pop" + MaplUtilities.getMaplSuffix(procInvocation.getFeatureDefinition().getReturnType()));
        }
        return null;
    }

    // class Return(Optional<Expression> expression)
    // phase Typechecking { Feature parentFeature }
    @Override
    public Object visit(Return returnValue, Object param) {

        // value(returnValue.getExpression());
        // address(returnValue.getExpression());
        // line(Return.start)
        line(returnValue.start());
        // if(expression.isPresent()){
        if (returnValue.getExpression().isPresent()) {
            // value[Expression]
            value(returnValue.getExpression());
        }
        // }
        // RET {Return.parentFeature.returnSize},{Return.parentFeature.localSize},{
        // Return.parentFeature.paramSize}
        out("ret " + returnValue.getParentFeature().getReturnSize() + ","
            + returnValue.getParentFeature().getLocalSize() + "," + returnValue.getParentFeature().getParamSize());

        return null;
    }

    // class Run(String name, List<Expression> expressions)
    // phase Identification { Feature featureDefinition }
    @Override
    public Object visit(Run run, Object param) {

        // value(run.expressions());
        // address(run.expressions());

        // value [Expression*]
        value(run.expressions());

        // call {name}
        out("call " + run.getName());
        return null;
    }

    public void line(Position pos) {
        if (pos != null) {
            out("#line " + pos.getLine());
        } else {
            System.out.println("#line no generado.");
        }
    }

}
