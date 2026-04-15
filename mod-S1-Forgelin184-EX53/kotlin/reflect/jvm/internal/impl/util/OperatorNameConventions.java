// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class OperatorNameConventions
{
    @JvmField
    @NotNull
    public static final Name GET_VALUE;
    @JvmField
    @NotNull
    public static final Name SET_VALUE;
    @JvmField
    @NotNull
    public static final Name PROVIDE_DELEGATE;
    @JvmField
    @NotNull
    public static final Name EQUALS;
    @JvmField
    @NotNull
    public static final Name COMPARE_TO;
    @JvmField
    @NotNull
    public static final Name CONTAINS;
    @JvmField
    @NotNull
    public static final Name INVOKE;
    @JvmField
    @NotNull
    public static final Name ITERATOR;
    @JvmField
    @NotNull
    public static final Name GET;
    @JvmField
    @NotNull
    public static final Name SET;
    @JvmField
    @NotNull
    public static final Name NEXT;
    @JvmField
    @NotNull
    public static final Name HAS_NEXT;
    @JvmField
    @NotNull
    public static final Regex COMPONENT_REGEX;
    @JvmField
    @NotNull
    public static final Name AND;
    @JvmField
    @NotNull
    public static final Name OR;
    @JvmField
    @NotNull
    public static final Name INC;
    @JvmField
    @NotNull
    public static final Name DEC;
    @JvmField
    @NotNull
    public static final Name PLUS;
    @JvmField
    @NotNull
    public static final Name MINUS;
    @JvmField
    @NotNull
    public static final Name NOT;
    @JvmField
    @NotNull
    public static final Name UNARY_MINUS;
    @JvmField
    @NotNull
    public static final Name UNARY_PLUS;
    @JvmField
    @NotNull
    public static final Name TIMES;
    @JvmField
    @NotNull
    public static final Name DIV;
    @JvmField
    @NotNull
    public static final Name MOD;
    @JvmField
    @NotNull
    public static final Name REM;
    @JvmField
    @NotNull
    public static final Name RANGE_TO;
    @JvmField
    @NotNull
    public static final Name TIMES_ASSIGN;
    @JvmField
    @NotNull
    public static final Name DIV_ASSIGN;
    @JvmField
    @NotNull
    public static final Name MOD_ASSIGN;
    @JvmField
    @NotNull
    public static final Name REM_ASSIGN;
    @JvmField
    @NotNull
    public static final Name PLUS_ASSIGN;
    @JvmField
    @NotNull
    public static final Name MINUS_ASSIGN;
    @JvmField
    @NotNull
    public static final Set<Name> UNARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> SIMPLE_UNARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> BINARY_OPERATION_NAMES;
    @JvmField
    @NotNull
    public static final Set<Name> ASSIGNMENT_OPERATIONS;
    public static final OperatorNameConventions INSTANCE;
    
    private OperatorNameConventions() {
    }
    
    static {
        INSTANCE = new OperatorNameConventions();
        final Name identifier = Name.identifier("getValue");
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(\"getValue\")");
        GET_VALUE = identifier;
        final Name identifier2 = Name.identifier("setValue");
        Intrinsics.checkExpressionValueIsNotNull(identifier2, "Name.identifier(\"setValue\")");
        SET_VALUE = identifier2;
        final Name identifier3 = Name.identifier("provideDelegate");
        Intrinsics.checkExpressionValueIsNotNull(identifier3, "Name.identifier(\"provideDelegate\")");
        PROVIDE_DELEGATE = identifier3;
        final Name identifier4 = Name.identifier("equals");
        Intrinsics.checkExpressionValueIsNotNull(identifier4, "Name.identifier(\"equals\")");
        EQUALS = identifier4;
        final Name identifier5 = Name.identifier("compareTo");
        Intrinsics.checkExpressionValueIsNotNull(identifier5, "Name.identifier(\"compareTo\")");
        COMPARE_TO = identifier5;
        final Name identifier6 = Name.identifier("contains");
        Intrinsics.checkExpressionValueIsNotNull(identifier6, "Name.identifier(\"contains\")");
        CONTAINS = identifier6;
        final Name identifier7 = Name.identifier("invoke");
        Intrinsics.checkExpressionValueIsNotNull(identifier7, "Name.identifier(\"invoke\")");
        INVOKE = identifier7;
        final Name identifier8 = Name.identifier("iterator");
        Intrinsics.checkExpressionValueIsNotNull(identifier8, "Name.identifier(\"iterator\")");
        ITERATOR = identifier8;
        final Name identifier9 = Name.identifier("get");
        Intrinsics.checkExpressionValueIsNotNull(identifier9, "Name.identifier(\"get\")");
        GET = identifier9;
        final Name identifier10 = Name.identifier("set");
        Intrinsics.checkExpressionValueIsNotNull(identifier10, "Name.identifier(\"set\")");
        SET = identifier10;
        final Name identifier11 = Name.identifier("next");
        Intrinsics.checkExpressionValueIsNotNull(identifier11, "Name.identifier(\"next\")");
        NEXT = identifier11;
        final Name identifier12 = Name.identifier("hasNext");
        Intrinsics.checkExpressionValueIsNotNull(identifier12, "Name.identifier(\"hasNext\")");
        HAS_NEXT = identifier12;
        COMPONENT_REGEX = new Regex("component\\d+");
        final Name identifier13 = Name.identifier("and");
        Intrinsics.checkExpressionValueIsNotNull(identifier13, "Name.identifier(\"and\")");
        AND = identifier13;
        final Name identifier14 = Name.identifier("or");
        Intrinsics.checkExpressionValueIsNotNull(identifier14, "Name.identifier(\"or\")");
        OR = identifier14;
        final Name identifier15 = Name.identifier("inc");
        Intrinsics.checkExpressionValueIsNotNull(identifier15, "Name.identifier(\"inc\")");
        INC = identifier15;
        final Name identifier16 = Name.identifier("dec");
        Intrinsics.checkExpressionValueIsNotNull(identifier16, "Name.identifier(\"dec\")");
        DEC = identifier16;
        final Name identifier17 = Name.identifier("plus");
        Intrinsics.checkExpressionValueIsNotNull(identifier17, "Name.identifier(\"plus\")");
        PLUS = identifier17;
        final Name identifier18 = Name.identifier("minus");
        Intrinsics.checkExpressionValueIsNotNull(identifier18, "Name.identifier(\"minus\")");
        MINUS = identifier18;
        final Name identifier19 = Name.identifier("not");
        Intrinsics.checkExpressionValueIsNotNull(identifier19, "Name.identifier(\"not\")");
        NOT = identifier19;
        final Name identifier20 = Name.identifier("unaryMinus");
        Intrinsics.checkExpressionValueIsNotNull(identifier20, "Name.identifier(\"unaryMinus\")");
        UNARY_MINUS = identifier20;
        final Name identifier21 = Name.identifier("unaryPlus");
        Intrinsics.checkExpressionValueIsNotNull(identifier21, "Name.identifier(\"unaryPlus\")");
        UNARY_PLUS = identifier21;
        final Name identifier22 = Name.identifier("times");
        Intrinsics.checkExpressionValueIsNotNull(identifier22, "Name.identifier(\"times\")");
        TIMES = identifier22;
        final Name identifier23 = Name.identifier("div");
        Intrinsics.checkExpressionValueIsNotNull(identifier23, "Name.identifier(\"div\")");
        DIV = identifier23;
        final Name identifier24 = Name.identifier("mod");
        Intrinsics.checkExpressionValueIsNotNull(identifier24, "Name.identifier(\"mod\")");
        MOD = identifier24;
        final Name identifier25 = Name.identifier("rem");
        Intrinsics.checkExpressionValueIsNotNull(identifier25, "Name.identifier(\"rem\")");
        REM = identifier25;
        final Name identifier26 = Name.identifier("rangeTo");
        Intrinsics.checkExpressionValueIsNotNull(identifier26, "Name.identifier(\"rangeTo\")");
        RANGE_TO = identifier26;
        final Name identifier27 = Name.identifier("timesAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier27, "Name.identifier(\"timesAssign\")");
        TIMES_ASSIGN = identifier27;
        final Name identifier28 = Name.identifier("divAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier28, "Name.identifier(\"divAssign\")");
        DIV_ASSIGN = identifier28;
        final Name identifier29 = Name.identifier("modAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier29, "Name.identifier(\"modAssign\")");
        MOD_ASSIGN = identifier29;
        final Name identifier30 = Name.identifier("remAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier30, "Name.identifier(\"remAssign\")");
        REM_ASSIGN = identifier30;
        final Name identifier31 = Name.identifier("plusAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier31, "Name.identifier(\"plusAssign\")");
        PLUS_ASSIGN = identifier31;
        final Name identifier32 = Name.identifier("minusAssign");
        Intrinsics.checkExpressionValueIsNotNull(identifier32, "Name.identifier(\"minusAssign\")");
        MINUS_ASSIGN = identifier32;
        UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.INC, OperatorNameConventions.DEC, OperatorNameConventions.UNARY_PLUS, OperatorNameConventions.UNARY_MINUS, OperatorNameConventions.NOT });
        SIMPLE_UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.UNARY_PLUS, OperatorNameConventions.UNARY_MINUS, OperatorNameConventions.NOT });
        BINARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TIMES, OperatorNameConventions.PLUS, OperatorNameConventions.MINUS, OperatorNameConventions.DIV, OperatorNameConventions.MOD, OperatorNameConventions.REM, OperatorNameConventions.RANGE_TO });
        ASSIGNMENT_OPERATIONS = SetsKt__SetsKt.setOf(new Name[] { OperatorNameConventions.TIMES_ASSIGN, OperatorNameConventions.DIV_ASSIGN, OperatorNameConventions.MOD_ASSIGN, OperatorNameConventions.REM_ASSIGN, OperatorNameConventions.PLUS_ASSIGN, OperatorNameConventions.MINUS_ASSIGN });
    }
}
