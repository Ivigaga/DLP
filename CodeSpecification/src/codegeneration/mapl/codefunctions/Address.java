// Generated with VGen 2.0.0

package codegeneration.mapl.codefunctions;

import java.util.List;

import ast.DefField;
import ast.expression.*;
import ast.type.TupleType;
import codegeneration.mapl.AbstractCodeFunction;
import codegeneration.mapl.MaplCodeSpecification;

public class Address extends AbstractCodeFunction {

    public Address(MaplCodeSpecification specification) {
        super(specification);
    }

    // class IntConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(IntConstant intConstant, Object param) {

        System.out.println("ERROR: No se puede obtener la dirección de una constante entera");
        out("error");

        return null;
    }

    // class RealConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(RealConstant realConstant, Object param) {

        System.out.println("ERROR: No se puede obtener la dirección de una constante real");

        return null;
    }

    // class CharConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(CharConstant charConstant, Object param) {

        System.out.println("ERROR: No se puede obtener la dirección de una constante de caracter");

        return null;
    }

    // class Variable(String name)
    // phase Identification { DefVariable varDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Variable variable, Object param) {

        // if(variable.varDefinition.scope == GLOBAL){
        // PUSHA {variable.varDefinition.address}
        if (variable.getVarDefinition().getScope().equals("Global")) {
            out("pusha " + variable.getVarDefinition().getAddress());
        } else {
            // }else{
            // PUSH BP
            out("push BP");
            // PUSHI {variable.varDefinition.address}
            out("push " + variable.getVarDefinition().getAddress());
            // ADD
            out("add");

        }

        return null;
    }

    // class FunctionCall(String name, List<Expression> arguments)
    // phase Identification { Feature featureDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(FunctionCall functionCall, Object param) {

        // value(functionCall.arguments());
        // address(functionCall.arguments());

        System.out.println("ERROR: No se puede obtener la dirección de una función");

        return null;
    }

    // class ArrayAccess(Expression name, Expression index)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(ArrayAccess arrayAccess, Object param) {

        // value(arrayAccess.getName());
        // address(arrayAccess.getName());

        // address(arrayAccess.getIndex());

        // address⟦name⟧
        address(arrayAccess.getName());

        // value⟦index⟧
        value(arrayAccess.getIndex());
        // PUSHI {ArrayAccess.type.size}
        int a = arrayAccess.getType().getSize();
        out("push " + a);
        // MUL
        out("mul");
        // ADD
        out("add");
        return null;
    }

    // class StructAccess(Expression name, String field)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(StructAccess structAccess, Object param) {

        // value(structAccess.getName());
        // address(structAccess.getName());

        // address⟦name⟧
        address(structAccess.getName());
        // PUSHI {name.type.fields.get(field).address}
        List<DefField> fields = ((TupleType) structAccess.getName().getType()).getTupleDefinition().getDefFields();
        DefField field = null;
        for (DefField defField : fields) {
            if (defField.getField().equals(structAccess.getField())) {
                field = defField;
            }
        }
        out("push " + field.getAddress());
        // ADD
        out("add");
        return null;
    }

    // class Negative(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negative negative, Object param) {

        // value(negative.getValue());
        // address(negative.getValue());

        System.out.println("ERROR: No se puede obtener la dirección de un valor negativo");

        return null;
    }

    // class Negation(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negation negation, Object param) {

        // value(negation.getValue());
        // address(negation.getValue());

        System.out.println("ERROR: No se puede obtener la dirección de una negación");

        return null;
    }

    // class Cast(Type castType, Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Cast cast, Object param) {

        // value(cast.getValue());
        // address(cast.getValue());

        System.out.println("ERROR: No se puede obtener la dirección de un cast");

        return null;
    }

    // class Arithmetic(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Arithmetic arithmetic, Object param) {

        // value(arithmetic.getLeft());
        // address(arithmetic.getLeft());

        // value(arithmetic.getRight());
        // address(arithmetic.getRight());

        System.out.println("ERROR: No se puede obtener la dirección de una operación aritmética");

        return null;
    }

    // class Logical(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Logical logical, Object param) {

        // value(logical.getLeft());
        // address(logical.getLeft());

        // value(logical.getRight());
        // address(logical.getRight());

        System.out.println("ERROR: No se puede obtener la dirección de una operación booleana");

        return null;
    }

    // class Relational(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Relational relational, Object param) {

        // value(relational.getLeft());
        // address(relational.getLeft());

        // value(relational.getRight());
        // address(relational.getRight());

        System.out.println("ERROR: No se puede obtener la dirección de una operación booleana");

        return null;
    }

}
