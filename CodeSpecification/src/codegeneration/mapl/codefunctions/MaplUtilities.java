package codegeneration.mapl.codefunctions;

import ast.type.*;

public class MaplUtilities {
    private static int counter = 0;

    private MaplUtilities() {
        super();
    }

    // # ------------------------------------------------------------------
    // # Auxiliary methods

    public static String getMaplTypeName(Type type) {
        if (type instanceof IntType) {
            return "int";
        }
        if (type instanceof FloatType) {
            return "float";
        }
        if (type instanceof CharType) {
            return "char";
        }
        if (type instanceof TupleType) {

            return ((TupleType) (type)).getTupleName();
        }
        if (type instanceof ArrayType) {
            return ((ArrayType) type).getIntValue() + "*" + getMaplTypeName(((ArrayType) type).getType());
        }
        if (type instanceof VoidType) {
            return "void";
        }

        // Sealed classes + pattern matching would avoid this situation. Those features
        // were not
        // finished when this code was implemented
        throw new IllegalArgumentException("Unknown Type: " + type);
    }

    public static String getMaplSuffix(Type type) {
        if (type instanceof IntType) {
            return "i";
        }
        if (type instanceof FloatType) {
            return "f";
        }
        if (type instanceof CharType) {
            return "b";
        }

        // Sealed classes + pattern matching would avoid this situation. Those features
        // were not
        // finished when this code was implemented
        throw new IllegalArgumentException("Unknown Type: " + type);
    }

    public static String getMaplOperator(String op) {
        switch (op) {
        case "+":
            return "add";
        case "-":
            return "sub";
        case "*":
            return "mul";
        case "/":
            return "div";
        case "mod":
            return "mod";
        case "<":
            return "lt";
        case ">":
            return "gt";
        case "<=":
            return "le";
        case ">=":
            return "ge";
        case "=":
            return "eq";
        case "<>":
            return "ne";
        case "and":
            return "and";
        case "or":
            return "or";
        default:
            return "error";
        }
    }

    public static String getLabelNumber() {
        return String.format("%04d", counter++);
    }

}
