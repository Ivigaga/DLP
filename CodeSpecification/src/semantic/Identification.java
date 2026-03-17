package semantic;

import java.util.*;

import ast.*;
import ast.definition.DefTuple;
import ast.definition.DefVariable;
import ast.definition.Feature;
import ast.expression.*;
import ast.sentence.*;
import ast.type.*;
import main.ErrorManager;
import visitor.DefaultVisitor;

// This class will be implemented in identification phase

public class Identification extends DefaultVisitor {

    private ErrorManager errorManager;

    private ContextMap<String, DefVariable> variables = new ContextMap<String, DefVariable>();
    private ContextMap<String, Feature> features = new ContextMap<String, Feature>();
    private ContextMap<String, DefTuple> tuples = new ContextMap<String, DefTuple>();
    private List<String> constructors = new ArrayList<String>();
    private Map<String, Map<String, DefField>> fields = new HashMap<String, Map<String, DefField>>();

    public Identification(ErrorManager errorManager) {
        this.errorManager = errorManager;
    }

    public void process(AST ast) {
        ast.accept(this, null);
    }

    // # ----------------------------------------------------------
    /*
     * Write "visits" here...
     */
    // class Program(String name, Optional<Global> global, List<String> methods,
    // List<Feature> features, Run run)
    @Override
    public Object visit(Program program, Object param) {

        program.getGlobal().ifPresent(global -> global.accept(this, param));
        // Rellenar la lista de constructores
        for (String method : program.getMethods()) {
            if (predicate(!constructors.contains(method), "El constructor \"" + method + "\" ya ha sido definido",
                program.end())) {
                constructors.add(method);
            }
        }
        program.getFeatures().forEach(feature -> {
            feature.accept(this, param);
            // Quitar de la lista los constructores encontrados
            constructors.remove(feature.getName());
        });

        program.getRun().accept(this, param);
        // super.visit(program, param);
        StringBuilder notFound = new StringBuilder("");
        constructors.forEach(method -> notFound.append(" \"" + method + "\""));
        // Al acabar constructors está vacía
        predicate(constructors.isEmpty(), "No se han definido los constructores" + notFound + ".", program.end());
        return null;
    }

    // class Global(List<DefTuple> defTuples, List<DefVariable> defVariables)
    @Override
    public Object visit(Global global, Object param) {

        // global.getDefTuples().forEach(defTuple -> defTuple.accept(this,
        // param));
        // global.getDefVariables().forEach(defVariable ->
        // defVariable.accept(this, param));
        super.visit(global, param);

        return null;
    }

    // class DefTuple(String tuple, List<DefField> defFields)
    @Override
    public Object visit(DefTuple defTuple, Object param) {

        // super.visit(defTuple, param);
        // La tupla no ha sido declarada previamente
        if (predicate(tuples.getFromTop(defTuple.getTuple()) == null,
            "La tupla \"" + defTuple.getTuple() + "\" ya existe.", defTuple.end())) {
            // Introducir la tupla en el ContextMap
            tuples.put(defTuple.getTuple(), defTuple);
            // Introducir el nombre y los campos en el map.
            fields.put(defTuple.getTuple(), new HashMap<String, DefField>());
            defTuple.getDefFields().forEach(defField -> defField.accept(this, defTuple));
        }

        return null;

    }

    // class DefVariable(String variable, Type type)
    @Override
    public Object visit(DefVariable defVariable, Object param) {

        // defVariable.getType().accept(this, param);
        super.visit(defVariable, param);
        // La variable no ha sido declarada previamente
        if (predicate(variables.getFromTop(defVariable.getVariable()) == null,
            "La variable \"" + defVariable.getVariable() + "\" ya existe.", defVariable.end())) {
            // Introducir la variable en el ContextMap
            variables.put(defVariable.getVariable(), defVariable);
        }

        return null;
    }

    // class DefField(String field, Type type)
    // phase Identification { DefTuple parentTuple }
    @Override
    public Object visit(DefField defField, Object param) {
        DefTuple parent = (DefTuple) param;
        // defField.getType().accept(this, param);
        super.visit(defField, param);
        // El campo no ha sido declarado previamente para la tupla padre
        if (predicate(fields.get(parent.getTuple()).get(defField.getField()) == null,
            "El campo \"" + defField.getField() + "\" ya exsite en la tupla \"" + parent.getTuple() + "\".", parent)) {
            // Poner parentTuple apuntando a la definición de la tupla padre
            defField.setParentTuple(parent);
            // Introducir el campo en el map
            fields.get(parent.getTuple()).put(defField.getField(), defField);

        }
        return null;
    }

    // class Feature(String name, List<DefVariable> parameters, Type returnType,
    // List<DefVariable> locals, List<Sentence> sentences)
    // phase Identification { boolean isConstructor }
    @Override
    public Object visit(Feature feature, Object param) {
        // Añadir un nuevo nivel en el ContextMap variables
        variables.set();
        feature.getParameters().forEach(defVariable -> defVariable.accept(this, param));
        feature.getReturnType().accept(this, param);
        feature.getLocals().forEach(defVariable -> defVariable.accept(this, param));

        // El método no ha sido declarado previamente
        if (predicate(features.getFromTop(feature.getName()) == null,
            "El método \"" + feature.getName() + "\" ya existe.", feature.end())) {
            // Introducir el método en el ContextMap features
            features.put(feature.getName(), feature);
            if (constructors.contains(feature.getName())) {
                // Marcar el método como constructor
                feature.setConstructor(true);
            }
        }
        feature.getSentences().forEach(sentence -> sentence.accept(this, feature));
        // super.visit(feature, param);

        // Al acabar eliminar el nivel de variables
        variables.reset();

        return null;
    }

    // class Run(String name, List<Expression> expressions)
    // phase Identification { Feature featureDefinition }
    @Override
    public Object visit(Run run, Object param) {

        // run.getExpressions().forEach(expression -> expression.accept(this,
        // param));
        super.visit(run, param);
        // El método ha sido definido previamente
        if (predicate(features.getFromAny(run.getName()) != null, "El método \"" + run.getName() + "\" no existe.",
            run.end())) {
            // El método es un constructor
            if (predicate(features.getFromAny(run.getName()).isConstructor(),
                "El método \"" + run.getName() + "\" no es un constructor", run.end())) {
                // Poner featureDefinition apuntando a la definición del método
                run.setFeatureDefinition(features.getFromAny(run.getName()));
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

        // La tupla ha sido definida previamente
        if (predicate(tuples.getFromAny(tupleType.getTupleName()) != null,
            "La tupla \"" + tupleType.getTupleName() + "\" no existe.", tupleType.end())) {
            // Poner StructDefinition apuntando a la definición de la tupla
            tupleType.setTupleDefinition(tuples.getFromAny(tupleType.getTupleName()));
        }
        return null;
    }

    // class VoidType()
    @Override
    public Object visit(VoidType voidType, Object param) {

        return null;
    }

    // class Print(List<Expression> expressions)
    @Override
    public Object visit(Print print, Object param) {

        // print.getExpressions().forEach(expression -> expression.accept(this,
        // param));
        super.visit(print, param);

        return null;
    }

    // class Println(List<Expression> expressions)
    @Override
    public Object visit(Println println, Object param) {

        // println.getExpressions().forEach(expression ->
        // expression.accept(this, param));
        super.visit(println, param);

        return null;
    }

    // class Read(List<Expression> expressions)
    @Override
    public Object visit(Read read, Object param) {

        // read.getExpressions().forEach(expression -> expression.accept(this,
        // param));
        super.visit(read, param);

        return null;
    }

    // class Assignment(Expression left, Expression right)
    @Override
    public Object visit(Assignment assignment, Object param) {

        // assignment.getLeft().accept(this, param);
        // assignment.getRight().accept(this, param);
        super.visit(assignment, param);

        return null;
    }

    // class If(Expression expression, List<Sentence> body, List<Sentence>
    // else_body)
    @Override
    public Object visit(If ifValue, Object param) {

        // ifValue.getExpression().accept(this, param);
        // ifValue.getBody().forEach(sentence -> sentence.accept(this, param));
        // ifValue.getElse_body().forEach(sentence -> sentence.accept(this,
        // param));
        super.visit(ifValue, param);

        return null;
    }

    // class Until(List<Assignment> assignments, Expression expression,
    // List<Sentence> body)
    @Override
    public Object visit(Until until, Object param) {

        // until.getAssignments().forEach(assignment -> assignment.accept(this,
        // param));
        // until.getExpression().accept(this, param);
        // until.getBody().forEach(sentence -> sentence.accept(this, param));
        super.visit(until, param);

        return null;
    }

    // class ProcInvocation(String name, List<Expression> arguments)
    // phase Identification { DefVariable featureDefinition }
    @Override
    public Object visit(ProcInvocation procInvocation, Object param) {

        // procInvocation.getArguments().forEach(expression ->
        // expression.accept(this, param));
        super.visit(procInvocation, param);

        // El procedimiento ha sido definido previamente
        if (predicate(features.getFromAny(procInvocation.getName()) != null,
            "El procedimiento \"" + procInvocation.getName() + "\" no existe.", procInvocation.end())) {
            // Poner featureDefinition apuntando a la definición del método
            procInvocation.setFeatureDefinition(features.getFromAny(procInvocation.getName()));
        }
        return null;
    }

    // class Return(Optional<Expression> expression)
    @Override
    public Object visit(Return returnValue, Object param) {

        // returnValue.getExpression().ifPresent(expression ->
        // expression.accept(this, param));
        super.visit(returnValue, param);

        return null;
    }

    // class IntConstant(String name)
    @Override
    public Object visit(IntConstant intConstant, Object param) {

        return null;
    }

    // class RealConstant(String name)
    @Override
    public Object visit(RealConstant realConstant, Object param) {

        return null;
    }

    // class CharConstant(String name)
    @Override
    public Object visit(CharConstant charConstant, Object param) {

        return null;
    }

    // class Variable(String name)
    // phase Identification { DefVariable varDefinition }
    @Override
    public Object visit(Variable variable, Object param) {

        // La variable ha sido definida previamente
        if (predicate(variables.getFromAny(variable.getName()) != null,
            "La variable \"" + variable.getName() + "\" no ha sido definida", variable.end())) {
            // Poner varDefinition apuntando a la definición de la variable
            variable.setVarDefinition(variables.getFromAny(variable.getName()));
        }
        return null;
    }

    // class FunctionCall(String name, List<Expression> arguments)
    // phase Identification { Feature featureDefinition }
    @Override
    public Object visit(FunctionCall functionCall, Object param) {

        // functionCall.getArguments().forEach(expression ->
        // expression.accept(this, param));
        super.visit(functionCall, param);

        // La función ha sido definida previamente
        if (predicate(features.getFromAny(functionCall.getName()) != null,
            "La función \"" + functionCall.getName() + "\" no existe.", functionCall.end())) {
            // Poner featureDefinition apuntando a la definición del método
            functionCall.setFeatureDefinition(features.getFromAny(functionCall.getName()));
        }
        return null;
    }

    // class ArrayAccess(Expression name, Expression index)
    @Override
    public Object visit(ArrayAccess arrayAccess, Object param) {

        // arrayAccess.getName().accept(this, param);
        // arrayAccess.getIndex().accept(this, param);
        super.visit(arrayAccess, param);

        return null;
    }

    // class StructAccess(Expression name, String field)
    // phase Identification { DefField fieldDefinition }
    @Override
    public Object visit(StructAccess structAccess, Object param) {

        // structAccess.getName().accept(this, param);
        super.visit(structAccess, param);
        return null;
    }

    // class Negative(Expression value)
    @Override
    public Object visit(Negative negative, Object param) {

        // negative.getValue().accept(this, param);
        super.visit(negative, param);

        return null;
    }

    // class Negation(Expression value)
    @Override
    public Object visit(Negation negation, Object param) {

        // negation.getValue().accept(this, param);
        super.visit(negation, param);

        return null;
    }

    // class Cast(Type type, Expression value)
    @Override
    public Object visit(Cast cast, Object param) {

        // cast.getType().accept(this, param);
        // cast.getValue().accept(this, param);
        super.visit(cast, param);

        return null;
    }

    // class Arithmetic(Expression left, String operator, Expression right)
    @Override
    public Object visit(Arithmetic arithmetic, Object param) {

        // arithmetic.getLeft().accept(this, param);
        // arithmetic.getRight().accept(this, param);
        super.visit(arithmetic, param);

        return null;
    }

    // class Logical(Expression left, String operator, Expression right)
    @Override
    public Object visit(Logical logical, Object param) {

        // logical.getLeft().accept(this, param);
        // logical.getRight().accept(this, param);
        super.visit(logical, param);

        return null;
    }

    // class Relational(Expression left, String operator, Expression right)
    @Override
    public Object visit(Relational relational, Object param) {

        // relational.getLeft().accept(this, param);
        // relational.getRight().accept(this, param);
        super.visit(relational, param);

        return null;
    }

    // # --------------------------------------------------------
    // Métodos auxiliares recomendados (opcionales) -------------

    private void notifyError(String msg) {
        errorManager.notify("Identification", msg);
    }

    private void notifyError(String msg, Position position) {
        errorManager.notify("Identification", msg, position);
    }

    private void notifyError(String msg, AST node) {
        notifyError(msg, node.start());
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

}
