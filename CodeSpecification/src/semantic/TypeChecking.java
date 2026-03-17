/**
 * MLang. Programming Language Design Tutorial
 * @author Raúl Izquierdo (raul@uniovi.es)
 */

package semantic;

import java.util.List;

import ast.*;
import ast.definition.DefTuple;
import ast.definition.DefVariable;
import ast.definition.Feature;
import ast.expression.*;
import ast.sentence.*;
import ast.type.*;
import main.ErrorManager;
import visitor.DefaultVisitor;

// This class will be implemented in type checking phase

public class TypeChecking extends DefaultVisitor {

    private ErrorManager errorManager;

    public TypeChecking(ErrorManager errorManager) {
        this.errorManager = errorManager;
    }

    public void process(AST ast) {
        ast.accept(this, null);
    }

    // # ----------------------------------------------------------
    /*
     * Implement visit methods here.
     */

    // class Program(String name, Optional<Global> global, List<String> methods,
    // List<Feature> features, Run run)
    @Override
    public Object visit(Program program, Object param) {

        // program.getGlobal().ifPresent(global -> global.accept(this, param));
        // program.getFeatures().forEach(feature -> feature.accept(this, param));
        // program.getRun().accept(this, param);
        super.visit(program, param);

        return null;
    }

    // class Global(List<DefTuple> defTuples, List<DefVariable> defVariables)
    @Override
    public Object visit(Global global, Object param) {

        // global.getDefTuples().forEach(defTuple -> defTuple.accept(this, param));
        // global.getDefVariables().forEach(defVariable -> defVariable.accept(this,
        // param));
        super.visit(global, param);

        return null;
    }

    // class DefTuple(String tuple, List<DefField> defFields)
    @Override
    public Object visit(DefTuple defTuple, Object param) {

        // defTuple.getDefFields().forEach(defField -> defField.accept(this, param));
        super.visit(defTuple, param);

        return null;
    }

    // class DefVariable(String variable, Type Type)
    @Override
    public Object visit(DefVariable defVariable, Object param) {

        // defVariable.getType().accept(this, param);
        super.visit(defVariable, param);

        return null;
    }

    // class DefField(String field, Type Type)
    // phase Identification { DefTuple parentTuple }
    @Override
    public Object visit(DefField defField, Object param) {

        // defField.getType().accept(this, param);
        super.visit(defField, param);

        return null;
    }

    // class Feature(String name, List<DefVariable> parameters, Type returnType,
    // List<DefVariable> locals, List<Sentence> sentences)
    // phase Identification { boolean constructor }
    // phase Typechecking { boolean hasReturn }
    @Override
    public Object visit(Feature feature, Object param) {
        // sentences.parentFeature = feature
        for (var sentence : feature.getSentences()) {

            sentence.setParentFeature(feature);
        }
        feature.getParameters().forEach(defVariable -> defVariable.accept(this, param));
        feature.getReturnType().accept(this, param);
        feature.getLocals().forEach(defVariable -> defVariable.accept(this, param));
        feature.getSentences().forEach(sentence -> sentence.accept(this, feature));
        // super.visit(feature, param);

        // parameters.type = INTEGER OR parameters.type = FLOAT OR parameters.type =
        // CHAR
        for (DefVariable p : feature.getParameters()) {
            predicate(
                p.getType() instanceof IntType || p.getType() instanceof FloatType || p.getType() instanceof CharType,
                "El tipo \"" + p.getType().getName() + "\" no es válido para un parámetro", feature);
        }
        // returnType = INTEGER OR returnType = FLOAT OR returnType = CHAR OR returnType
        // = VOID
        predicate(
            feature.getReturnType() instanceof IntType || feature.getReturnType() instanceof FloatType
                || feature.getReturnType() instanceof CharType || feature.getReturnType() instanceof VoidType,
            "Una función no puede devolver el tipo \"" + feature.getReturnType().getName() + "\"", feature);

        // if(returnType != VOID) feature.hasReturn = TRUE
        if (!(feature.getReturnType() instanceof VoidType)) {
            predicate(feature.isHasReturn(),
                "Las funciones de tipo \"" + feature.getReturnType().getName() + "\" deben tener al menos un return",
                feature.end());
        }
        return null;
    }

    // class Run(String name, List<Expression> expressions)
    // phase Identification { Feature featureDefinition }
    @Override
    public Object visit(Run run, Object param) {

        // run.getExpressions().forEach(expression -> expression.accept(this, param));
        super.visit(run, param);

        // run.featureDefinition.parameters.size = arguments.size
        List<Expression> arguments = run.getExpressions();
        if (predicate(arguments.size() == run.getFeatureDefinition().getParameters().size(),
            "La llamada al procedimiento \"" + run.getName() + "\" tiene \"" + arguments.size()
                + "\" argumentos. Se esperaban " + run.getFeatureDefinition().getParameters().size() + "\"",
            run.end())) {

            for (int i = 0; i < arguments.size(); i++) {
                // expression*.type = INTEGER OR expression*.type = FLOAT OR expression*.type =
                // CHAR
                predicate(
                    arguments.get(i).getType() instanceof IntType || arguments.get(i).getType() instanceof FloatType
                        || arguments.get(i).getType() instanceof CharType,
                    arguments.get(i).getType().getName() + "\" no es un tipo válido para un argumento", run.end());

                // Los tipos de los argumentos son del mismo tipo que los paramaetros de la
                // feature
                predicate(
                    sameType(arguments.get(i).getType(), run.getFeatureDefinition().getParameters().get(i).getType()),
                    "El argumento número \"" + i + "\" es de tipo \"" + arguments.get(i).getType().getName()
                        + "\" debería de ser de tipo "
                        + run.getFeatureDefinition().getParameters().get(i).getType().getName() + "\"",
                    run.end());
            }
        }
        return null;
    }

    // class IntType()
    @Override
    public Object visit(IntType intType, Object param) {

        return null;
    }

    // class FloatType()
    @Override
    public Object visit(FloatType floatType, Object param) {

        return null;
    }

    // class CharType()
    @Override
    public Object visit(CharType charType, Object param) {

        return null;
    }

    // class ArrayType(int intValue, Type type)
    @Override
    public Object visit(ArrayType arrayType, Object param) {

        // arrayType.getType().accept(this, param);
        super.visit(arrayType, param);

        return null;
    }

    // class TupleType(String name)
    // phase Identification { DefTuple tupleDefinition }
    @Override
    public Object visit(TupleType tupleType, Object param) {

        return null;
    }

    // class VoidType()
    @Override
    public Object visit(VoidType voidType, Object param) {

        return null;
    }

    // class Print(List<Expression> expressions)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Print print, Object param) {

        // print.getExpressions().forEach(expression -> expression.accept(this, param));
        super.visit(print, param);
        // expression*.type = INTEGER OR expression*.type = FLOAT OR expression*.type
        // = CHAR
        for (Expression arg : print.getExpressions()) {
            predicate(
                arg.getType() instanceof IntType || arg.getType() instanceof FloatType
                    || arg.getType() instanceof CharType,
                "El tipo \"" + arg.getType().getName() + "\" no es imprimible", print);
        }

        return null;
    }

    // class Println(List<Expression> expressions)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Println println, Object param) {

        // println.getExpressions().forEach(expression -> expression.accept(this,
        // param));
        super.visit(println, param);
        // expression*.type = INTEGER OR expression*.type = FLOAT OR expression*.type =
        // CHAR
        for (Expression arg : println.getExpressions()) {
            predicate(
                arg.getType() instanceof IntType || arg.getType() instanceof FloatType
                    || arg.getType() instanceof CharType,
                "El tipo \"" + arg.getType().getName() + "\" no es imprimible", println);
        }

        return null;
    }

    // class Read(List<Expression> expressions)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Read read, Object param) {

        // read.getExpressions().forEach(expression -> expression.accept(this, param));
        super.visit(read, param);
        int i = 0;
        for (Expression arg : read.getExpressions()) {
            // expression*.type = INTEGER OR expression*.type = FLOAT OR expression*.type =
            // CHAR
            predicate(
                arg.getType() instanceof IntType || arg.getType() instanceof FloatType
                    || arg.getType() instanceof CharType,
                "No se pueden hacer lecturas sobre un tipo \"" + arg.getType().getName() + "\"", read);
            // expression*.lvalue = true
            predicate(arg.isLvalue(), "La expresión \"" + i + "\" no es modificable", read);
            i++;
        }

        return null;
    }

    // class Assignment(Expression left, Expression right)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Assignment assignment, Object param) {

        // assignment.getLeft().accept(this, param);
        // assignment.getRight().accept(this, param);
        super.visit(assignment, param);

        // left.type = INTEGER OR left.type = FLOAT OR left.type = CHAR
        predicate(
            assignment.getLeft().getType() instanceof IntType || assignment.getLeft().getType() instanceof FloatType
                || assignment.getLeft().getType() instanceof CharType,
            "El tipo \"" + assignment.getLeft().getType().getName() + "\" no es válido para una asignación",
            assignment);
        // sameType(left.type,rightType)
        predicate(sameType(assignment.getLeft().getType(), assignment.getRight().getType()),
            "El tipo \"" + assignment.getLeft().getType().getName() + "\" no es compatible con el tipo \""
                + assignment.getRight().getType().getName() + "\"",
            assignment);
        // left.lvalue = true
        predicate(assignment.getLeft().isLvalue(), "La expresión de la izquierda no es modificable", assignment);

        return null;
    }

    // class If(Expression expression, List<Sentence> body, List<Sentence>
    // else_body)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(If ifValue, Object param) {
        // body.parentFeature = If.parentFeature
        for (var sentence : ifValue.getBody()) {

            sentence.setParentFeature(ifValue.getParentFeature());
        }
        // else_body.parentFeature = If.parentFeature
        for (var sentence : ifValue.getElse_body()) {

            sentence.setParentFeature(ifValue.getParentFeature());
        }

        // ifValue.getExpression().accept(this, param);
        // ifValue.getBody().forEach(sentence -> sentence.accept(this, param));
        // ifValue.getElse_body().forEach(sentence -> sentence.accept(this, param));
        super.visit(ifValue, param);

        // expression.type = INTEGER
        predicate(ifValue.getExpression().getType() instanceof IntType, "La condición debe de ser booleana, el tipo "
            + ifValue.getExpression().getType().getName() + "\" no es válido", ifValue);

        return null;
    }

    // class Until(List<Assignment> assignments, Expression expression,
    // List<Sentence> body)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Until until, Object param) {

        // Assigment*.parentFeature = Until.parentFeature
        for (var assignment : until.getAssignments()) {

            assignment.setParentFeature(until.getParentFeature());
        }

        // body.parentFeature = Until.parentFeature
        for (var sentence : until.getBody()) {

            sentence.setParentFeature(until.getParentFeature());
        }

        // until.getAssignments().forEach(assignment -> assignment.accept(this, param));
        // until.getExpression().accept(this, param);
        // until.getBody().forEach(sentence -> sentence.accept(this, param));
        super.visit(until, param);

        // expression.type = INTEGER
        predicate(until.getExpression().getType() instanceof IntType, "La condición debe de ser booleana, el tipo \""
            + until.getExpression().getType().getName() + "\" no es válido", until);

        return null;
    }

    // class ProcInvocation(String name, List<Expression> arguments)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(ProcInvocation procInvocation, Object param) {

        // procInvocation.getArguments().forEach(expression -> expression.accept(this,
        // param));
        super.visit(procInvocation, param);

        // ProcInvocation.featureDefinition.parameters.size = arguments.size
        List<Expression> arguments = procInvocation.getArguments();
        if (predicate(arguments.size() == procInvocation.getFeatureDefinition().getParameters().size(),
            "La llamada al procedimiento \"" + procInvocation.getName() + "\" tiene \"" + arguments.size()
                + "\" argumentos. Se esperaban \"" + procInvocation.getFeatureDefinition().getParameters().size()
                + "\"",
            procInvocation.end())) {

            for (int i = 0; i < arguments.size(); i++) {
                // arguments.type = INTEGER OR arguments.type = FLOAT OR arguments.type = CHAR
                predicate(
                    arguments.get(i).getType() instanceof IntType || arguments.get(i).getType() instanceof FloatType
                        || arguments.get(i).getType() instanceof CharType,
                    arguments.get(i).getType().getName() + "\" no es un tipo válido para un argumento",
                    procInvocation.end());
                // Los tipos de los argumentos son del mismo tipo que los paramaetros de la
                // feature
                predicate(
                    sameType(arguments.get(i).getType(),
                        procInvocation.getFeatureDefinition().getParameters().get(i).getType()),
                    "El argumento número \"" + i + "\" es de tipo \"" + arguments.get(i).getType().getName()
                        + "\" debería de ser de tipo "
                        + procInvocation.getFeatureDefinition().getParameters().get(i).getType().getName() + "\"",
                    procInvocation.end());
            }
        }

        return null;
    }

    // class Return(Optional<Expression> expression)
    // phase Typechecking { Feature featureDefinition }
    @Override
    public Object visit(Return returnValue, Object param) {

        // returnValue.getExpression().ifPresent(expression -> expression.accept(this,
        // param));
        super.visit(returnValue, param);
        // (If(featureDefinition.returnType = VOID) expression = NULL) OR
        // (expression.type = featureDefinition.returnType)
        if (returnValue.getParentFeature().getReturnType() instanceof VoidType) {
            predicate(returnValue.getExpression().isEmpty(),
                "El return de una función con tipo de retorno \"Void\" debe estar vacío.", returnValue.end());
        } else {
            if (predicate(returnValue.getExpression().isPresent(), "El return de la función no devuelve nada",
                returnValue.end())) {
                predicate(
                    sameType(returnValue.getExpression().get().getType(),
                        returnValue.getParentFeature().getReturnType()),
                    "Una función de tipo \"" + returnValue.getParentFeature().getReturnType().getName()
                        + "\" no puede devolver un tipo \"" + returnValue.getExpression().get().getType().getName()
                        + "\"",
                    returnValue);
            }
        }

        // If(featureDefinition.returnType != VOID) Return.featureDefinition.hasReturn =
        // true
        if (!(returnValue.getParentFeature().getReturnType() instanceof VoidType)) {
            returnValue.getParentFeature().setHasReturn(true);
        }

        return null;
    }

    // class IntConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(IntConstant intConstant, Object param) {

        // IntConstant = INTEGER
        intConstant.setType(new IntType());
        // InstConstant.lvalue = FALSE
        intConstant.setLvalue(false);
        return null;
    }

    // class RealConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(RealConstant realConstant, Object param) {

        // RealConstant.type = FLOAT
        realConstant.setType(new FloatType());
        // RealConstant.lvalue = FALSE
        realConstant.setLvalue(false);
        return null;
    }

    // class CharConstant(String name)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(CharConstant charConstant, Object param) {

        // CharConstante.type = CHAR
        charConstant.setType(new CharType());
        // CharConstante.lvalue = FALSE
        charConstant.setLvalue(false);
        return null;
    }

    // class Variable(String name)
    // phase Identification { DefVariable varDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Variable variable, Object param) {

        // Variable.type =Variable.varDefinition.type
        variable.setType(variable.getVarDefinition().getType());
        // Variable.lvalue = TRUE
        variable.setLvalue(true);
        return null;
    }

    // class FunctionCall(String name, List<Expression> arguments)
    // phase Identification { Feature featureDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(FunctionCall functionCall, Object param) {

        // functionCall.getArguments().forEach(expression -> expression.accept(this,
        // param));
        super.visit(functionCall, param);
        // FunctionCall.featureDefinition.parameters.size = arguments.size
        List<Expression> arguments = functionCall.getArguments();
        if (predicate(arguments.size() == functionCall.getFeatureDefinition().getParameters().size(),
            "La llamada a la función \"" + functionCall.getName() + "\" tiene \"" + arguments.size()
                + "\" argumentos. Se esperaban \"" + functionCall.getFeatureDefinition().getParameters().size() + "\"",
            functionCall.end())) {

            for (int i = 0; i < arguments.size(); i++) {
                // arguments.type = INTEGER OR arguments.type = FLOAT OR arguments.type = CHAR
                predicate(
                    arguments.get(i).getType() instanceof IntType || arguments.get(i).getType() instanceof FloatType
                        || arguments.get(i).getType() instanceof CharType,
                    arguments.get(i).getType().getName() + "\" no es un tipo válido para un argumento",
                    functionCall.end());
                // Los tipos de los argumentos son del mismo tipo que los paramaetros de la
                // feature
                predicate(
                    sameType(arguments.get(i).getType(),
                        functionCall.getFeatureDefinition().getParameters().get(i).getType()),
                    "El argumento número \"" + i + "\" es de tipo \"" + arguments.get(i).getType().getName()
                        + "\" debería de ser de tipo "
                        + functionCall.getFeatureDefinition().getParameters().get(i).getType().getName() + "\"",
                    functionCall.end());
            }
        }
        // FunctionCall.type = FunctionCall.featureDefinition.returnType
        functionCall.setType(functionCall.getFeatureDefinition().getReturnType());
        // FunctionCall.lvalue = FALSE
        functionCall.setLvalue(false);
        return null;
    }

    // class ArrayAccess(Expression name, Expression index)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(ArrayAccess arrayAccess, Object param) {

        // arrayAccess.getName().accept(this, param);
        // arrayAccess.getIndex().accept(this, param);
        super.visit(arrayAccess, param);
        arrayAccess.setType(new ErrorType());
        // name.type = arrayType
        if (predicate(arrayAccess.getName().getType() instanceof ArrayType,
            "El tipo \"" + arrayAccess.getName().getType().getName() + "\" no es válido para acceder a un array",
            arrayAccess.end())) {

            // index.type = INTEGER
            predicate(arrayAccess.getIndex().getType() instanceof IntType,
                "El indice de un array debe ser un entero, no un \"" + arrayAccess.getIndex().getType().getName()
                    + "\"",
                arrayAccess.end());

            // arrayAccess.type=name.type.type
            arrayAccess.setType(((ArrayType) arrayAccess.getName().getType()).getType());
        }
        // arrayAccess.lvalue = TRUE
        arrayAccess.setLvalue(true);
        return null;
    }

    // class StructAccess(Expression name, String field)
    // phase Identification { DefField fieldDefinition }
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(StructAccess structAccess, Object param) {

        // structAccess.getName().accept(this, param);
        super.visit(structAccess, param);
        structAccess.setType(new ErrorType());
        // name.type = tupleType
        if (predicate(structAccess.getName().getType() instanceof TupleType,
            "El tipo \"" + structAccess.getName().getType().getName() + "\" no es válido para acceder a una estructura",
            structAccess.end())) {
            // El campo pertence a la tupla
            List<DefField> fields = ((TupleType) structAccess.getName().getType()).getTupleDefinition().getDefFields();
            int index = -1;
            for (int i = 0; i < fields.size(); i++) {
                if (fields.get(i).getField().equals(structAccess.getField())) {
                    index = i;
                    break;
                }
            }
            if (predicate(index != -1, "El campo \"" + structAccess.getField() + "\" no pertence a la tupla \""
                + ((TupleType) structAccess.getName().getType()).getTupleName() + "\"", structAccess.end())) {

                // StructAcces.type=name.fields.get(field),type
                structAccess.setType(fields.get(index).getType());
            }
        }
        // StructAccess.lvalue = TRUE
        structAccess.setLvalue(true);
        return null;
    }

    // class Negative(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negative negative, Object param) {

        // negative.getValue().accept(this, param);
        super.visit(negative, param);
        // value.type = INTEGER OR value.type = FLOAT
        predicate(
            negative.getValue().getType() instanceof IntType || negative.getValue().getType() instanceof FloatType,
            "El tipo \"" + negative.getValue().getType().getName() + "\" no puede ser negativo", negative.end());
        // Negative.type = value.type
        negative.setType(negative.getValue().getType());
        // Negative.lvalue = FALSE
        negative.setLvalue(false);
        return null;
    }

    // class Negation(Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Negation negation, Object param) {

        // negation.getValue().accept(this, param);
        super.visit(negation, param);
        // value.type = INTEGER
        predicate(negation.getValue().getType() instanceof IntType,
            "El operador \"not\" no puede aplicarse sobre el tipo \"" + negation.getValue().getType().getName() + "\"",
            negation.end());

        // Negation.type = INTEGER
        negation.setType(new IntType());
        // Negation.lvalue = FALSE
        negation.setLvalue(false);
        return null;
    }

    // class Cast(Type castType, Expression value)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Cast cast, Object param) {

        // cast.getCastType().accept(this, param);
        // cast.getValue().accept(this, param);
        super.visit(cast, param);
        // isCasteable(value.type,type)
        predicate(isCateable(cast.getValue().getType(), cast.getCastType()),
            "El tipo \"" + cast.getValue().getType().getName() + "\" no puede convertirse en \""
                + cast.getCastType().getName() + "\"",
            cast.end());

        // Cast.type = castType
        cast.setType(cast.getCastType());
        // Cast.lvalue = FALSE
        cast.setLvalue(false);
        return null;
    }

    // class Arithmetic(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Arithmetic arithmetic, Object param) {

        // arithmetic.getLeft().accept(this, param);
        // arithmetic.getRight().accept(this, param);
        super.visit(arithmetic, param);

        // If(operator == mod) left.type = INTEGER
        if (arithmetic.getOperator().equals("mod")) {
            predicate(arithmetic.getLeft().getType() instanceof IntType,
                "El tipo \"" + arithmetic.getLeft().getType().getName() + "\" no es compatible con el operador mod",
                arithmetic.end());
        }
        // sameType(left.type,rightType)
        predicate(sameType(arithmetic.getLeft().getType(), arithmetic.getRight().getType()),
            "Los tipos \"" + arithmetic.getLeft().getType().getName() + "\" y \""
                + arithmetic.getRight().getType().getName() + "\" no son compatibles con el operador \""
                + arithmetic.getOperator() + "\"",
            arithmetic.end());
        // Arithmetic.type = left.type
        arithmetic.setType(arithmetic.getLeft().getType());
        // Arithmetic.lvalue = FALSE
        arithmetic.setLvalue(false);
        return null;
    }

    // class Logical(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Logical logical, Object param) {

        // logical.getLeft().accept(this, param);
        // logical.getRight().accept(this, param);
        super.visit(logical, param);

        // left.type = INTEGER AND right.type = INTEGER
        predicate(logical.getLeft().getType() instanceof IntType && logical.getRight().getType() instanceof IntType,
            "Los tipos \"" + logical.getLeft().getType().getName() + "\" y \"" + logical.getRight().getType().getName()
                + "\" no son compatibles con el operador \"" + logical.getOperator() + "\"",
            logical.end());
        // Logical.type = INTEGER
        logical.setType(new IntType());
        // Logical.lvalue = FALSE
        logical.setLvalue(false);
        return null;
    }

    // class Relational(Expression left, String operator, Expression right)
    // phase Typechecking { Type type, boolean lvalue }
    @Override
    public Object visit(Relational relational, Object param) {

        // relational.getLeft().accept(this, param);
        // relational.getRight().accept(this, param);
        super.visit(relational, param);
        // left.type = INTEGER OR left.type = FLOAT
        predicate(
            relational.getLeft().getType() instanceof IntType || relational.getLeft().getType() instanceof FloatType,
            "El tipo \"" + relational.getLeft().getType().getName() + "\" no es válido para el operador \""
                + relational.getOperator() + "\". Solo se admiten \"" + new IntType().getName() + "\" y \""
                + new FloatType().getName() + "\"",
            relational);
        // sameType(left.type,rightType)
        predicate(sameType(relational.getLeft().getType(), relational.getRight().getType()),
            "Los tipos \"" + relational.getLeft().getType().getName() + "\" y \""
                + relational.getRight().getType().getName() + "\" no son compatibles con el operador \""
                + relational.getOperator() + "\"",
            relational.end());
        // Relationa.type = INTEGER
        relational.setType(new IntType());
        // Relationa.lvalue = FALSE
        relational.setLvalue(false);
        return null;
    }

    // # ----------------------------------------------------------
    // # Auxiliary methods (optional)

    private void notifyError(String errorMessage, Position position) {
        errorManager.notify("Type Checking", errorMessage, position);
    }

    private void notifyError(String msg) {
        errorManager.notify("Type Checking", msg);
    }

    /**
     * predicate. Auxiliary method to implement predicates. Delete if not needed.
     *
     * Usage examples:
     *
     * predicate(expr.type != null), "Type cannot be null", expr.start());
     *
     * predicate(expr.type != null), "Type cannot be null", expr); // expr.start()
     * is assumed
     *
     * The start() method (example 1) indicates the position in the file where the
     * node was. If VGen is used, this method will have been generated in all AST
     * nodes.
     *
     * @param condition     Must be met to avoid an error
     * @param errorMessage  Printed if the condition is not met
     * @param errorPosition Row and column in the file where the error occurred.
     * @return true if the condition is met
     */

    private boolean predicate(boolean condition, String errorMessage, Position position) {
        if (!condition) {
            notifyError(errorMessage, position);
            return false;
        }

        return true;
    }

    private boolean predicate(boolean condition, String errorMessage, AST node) {
        return predicate(condition, errorMessage, node.start());
    }

    private boolean sameType(Type type1, Type type2) {
        return type1.getClass() == type2.getClass();
    }

    private boolean isCateable(Type exprType, Type castType) {
        if (exprType instanceof IntType) {
            return castType instanceof FloatType || castType instanceof CharType;
        } else if (exprType instanceof FloatType || exprType instanceof CharType) {
            return castType instanceof IntType;
        }
        return false;
    }

}
