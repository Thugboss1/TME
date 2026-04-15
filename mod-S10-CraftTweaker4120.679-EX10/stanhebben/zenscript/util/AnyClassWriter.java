// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import stanhebben.zenscript.type.natives.JavaMethod;
import org.objectweb.asm.ClassWriter;
import java.util.Iterator;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.compiler.ZenClassWriter;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class AnyClassWriter
{
    public static final IJavaMethod METHOD_NOT;
    public static final IJavaMethod METHOD_NEG;
    public static final IJavaMethod METHOD_ADD;
    public static final IJavaMethod METHOD_CAT;
    public static final IJavaMethod METHOD_SUB;
    public static final IJavaMethod METHOD_MUL;
    public static final IJavaMethod METHOD_DIV;
    public static final IJavaMethod METHOD_MOD;
    public static final IJavaMethod METHOD_AND;
    public static final IJavaMethod METHOD_OR;
    public static final IJavaMethod METHOD_XOR;
    public static final IJavaMethod METHOD_RANGE;
    public static final IJavaMethod METHOD_COMPARETO;
    public static final IJavaMethod METHOD_CONTAINS;
    public static final IJavaMethod METHOD_MEMBERGET;
    public static final IJavaMethod METHOD_MEMBERSET;
    public static final IJavaMethod METHOD_MEMBERCALL;
    public static final IJavaMethod METHOD_INDEXGET;
    public static final IJavaMethod METHOD_INDEXSET;
    public static final IJavaMethod METHOD_CALL;
    public static final IJavaMethod METHOD_ASBOOL;
    public static final IJavaMethod METHOD_ASBYTE;
    public static final IJavaMethod METHOD_ASSHORT;
    public static final IJavaMethod METHOD_ASINT;
    public static final IJavaMethod METHOD_ASLONG;
    public static final IJavaMethod METHOD_ASFLOAT;
    public static final IJavaMethod METHOD_ASDOUBLE;
    public static final IJavaMethod METHOD_ASSTRING;
    public static final IJavaMethod METHOD_AS;
    public static final IJavaMethod METHOD_IS;
    public static final IJavaMethod METHOD_CANCASTIMPLICIT;
    public static final IJavaMethod METHOD_GETNUMBERTYPE;
    public static final IJavaMethod METHOD_ITERATORSINGLE;
    public static final IJavaMethod METHOD_ITERATORMULTI;
    private static final String SIG_ANY;
    private static final String SIG_ANY_ANY;
    private static final String SIG_ANY_INT;
    private static final String SIG_ANY_BOOL;
    private static final String SIG_STRING_ANY;
    private static final String SIG_STRING_ANY_VOID;
    private static final String SIG_STRING_ANYARRAY_ANY;
    private static final String SIG_ANY_ANY_VOID;
    private static final String SIG_ANYARRAY_ANY;
    
    private AnyClassWriter() {
    }
    
    public static byte[] construct(final IAnyDefinition definition, final String name, final Type asmType) {
        try {
            final ClassWriter writer = new ZenClassWriter(2);
            writer.visit(50, 17, name, (String)null, ZenTypeUtil.internal(Object.class), new String[] { ZenTypeUtil.internal(IAny.class) });
            definition.defineMembers((ClassVisitor)writer);
            final MethodOutput outputStaticCanCastImplicit = new MethodOutput((ClassVisitor)writer, 9, "rtCanCastImplicit", "(Ljava/lang/Class;)Z", "(Ljava/lang/Class<*>;)Z", null);
            outputStaticCanCastImplicit.start();
            definition.defineStaticCanCastImplicit(outputStaticCanCastImplicit);
            outputStaticCanCastImplicit.end();
            final MethodOutput outputStaticAs = new MethodOutput((ClassVisitor)writer, 9, "rtAs", "(" + asmType.getDescriptor() + "Ljava/lang/Class;)Ljava/lang/Object;", "(" + asmType.getDescriptor() + "Ljava/lang/Class<*>;)Ljava/lang/Object;", null);
            outputStaticAs.start();
            definition.defineStaticAs(outputStaticAs);
            outputStaticAs.end();
            final MethodOutput outputNot = new MethodOutput((ClassVisitor)writer, 1, "not", AnyClassWriter.SIG_ANY, null, null);
            outputNot.start();
            definition.defineNot(outputNot);
            outputNot.end();
            final MethodOutput outputNeg = new MethodOutput((ClassVisitor)writer, 1, "neg", AnyClassWriter.SIG_ANY, null, null);
            outputNeg.start();
            definition.defineNeg(outputNeg);
            outputNeg.end();
            final MethodOutput outputAdd = new MethodOutput((ClassVisitor)writer, 1, "add", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputAdd.start();
            definition.defineAdd(outputAdd);
            outputAdd.end();
            final MethodOutput outputSub = new MethodOutput((ClassVisitor)writer, 1, "sub", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputSub.start();
            definition.defineSub(outputSub);
            outputSub.end();
            final MethodOutput outputCat = new MethodOutput((ClassVisitor)writer, 1, "cat", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputCat.start();
            definition.defineCat(outputCat);
            outputCat.end();
            final MethodOutput outputMul = new MethodOutput((ClassVisitor)writer, 1, "mul", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputMul.start();
            definition.defineMul(outputMul);
            outputMul.end();
            final MethodOutput outputDiv = new MethodOutput((ClassVisitor)writer, 1, "div", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputDiv.start();
            definition.defineDiv(outputDiv);
            outputDiv.end();
            final MethodOutput outputMod = new MethodOutput((ClassVisitor)writer, 1, "mod", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputMod.start();
            definition.defineMod(outputMod);
            outputMod.end();
            final MethodOutput outputAnd = new MethodOutput((ClassVisitor)writer, 1, "and", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputAnd.start();
            definition.defineAnd(outputAnd);
            outputAnd.end();
            final MethodOutput outputOr = new MethodOutput((ClassVisitor)writer, 1, "or", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputOr.start();
            definition.defineOr(outputOr);
            outputOr.end();
            final MethodOutput outputXor = new MethodOutput((ClassVisitor)writer, 1, "xor", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputXor.start();
            definition.defineXor(outputXor);
            outputXor.end();
            final MethodOutput outputRange = new MethodOutput((ClassVisitor)writer, 1, "range", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputRange.start();
            definition.defineRange(outputRange);
            outputRange.end();
            final MethodOutput outputCompare = new MethodOutput((ClassVisitor)writer, 1, "compareTo", AnyClassWriter.SIG_ANY_INT, null, null);
            outputCompare.start();
            definition.defineCompareTo(outputCompare);
            outputCompare.end();
            final MethodOutput outputContains = new MethodOutput((ClassVisitor)writer, 1, "contains", AnyClassWriter.SIG_ANY_BOOL, null, null);
            outputContains.start();
            definition.defineContains(outputContains);
            outputContains.end();
            final MethodOutput outputMemberGet = new MethodOutput((ClassVisitor)writer, 1, "memberGet", AnyClassWriter.SIG_STRING_ANY, null, null);
            outputMemberGet.start();
            definition.defineMemberGet(outputMemberGet);
            outputMemberGet.end();
            final MethodOutput outputMemberSet = new MethodOutput((ClassVisitor)writer, 1, "memberSet", AnyClassWriter.SIG_STRING_ANY_VOID, null, null);
            outputMemberSet.start();
            definition.defineMemberSet(outputMemberSet);
            outputMemberSet.end();
            final MethodOutput outputMemberCall = new MethodOutput((ClassVisitor)writer, 1, "memberCall", AnyClassWriter.SIG_STRING_ANYARRAY_ANY, null, null);
            outputMemberCall.start();
            definition.defineMemberCall(outputMemberCall);
            outputMemberCall.end();
            final MethodOutput outputIndexGet = new MethodOutput((ClassVisitor)writer, 1, "indexGet", AnyClassWriter.SIG_ANY_ANY, null, null);
            outputIndexGet.start();
            definition.defineIndexGet(outputIndexGet);
            outputIndexGet.end();
            final MethodOutput outputIndexSet = new MethodOutput((ClassVisitor)writer, 1, "indexSet", AnyClassWriter.SIG_ANY_ANY_VOID, null, null);
            outputIndexSet.start();
            definition.defineIndexSet(outputIndexSet);
            outputIndexSet.end();
            final MethodOutput outputCall = new MethodOutput((ClassVisitor)writer, 1, "call", AnyClassWriter.SIG_ANYARRAY_ANY, null, null);
            outputCall.start();
            definition.defineCall(outputCall);
            outputCall.end();
            final MethodOutput outputAsBool = new MethodOutput((ClassVisitor)writer, 1, "asBool", "()Z", null, null);
            outputAsBool.start();
            definition.defineAsBool(outputAsBool);
            outputAsBool.end();
            final MethodOutput outputAsByte = new MethodOutput((ClassVisitor)writer, 1, "asByte", "()B", null, null);
            outputAsByte.start();
            definition.defineAsByte(outputAsByte);
            outputAsByte.end();
            final MethodOutput outputAsShort = new MethodOutput((ClassVisitor)writer, 1, "asShort", "()S", null, null);
            outputAsShort.start();
            definition.defineAsShort(outputAsShort);
            outputAsShort.end();
            final MethodOutput outputAsInt = new MethodOutput((ClassVisitor)writer, 1, "asInt", "()I", null, null);
            outputAsInt.start();
            definition.defineAsInt(outputAsInt);
            outputAsInt.end();
            final MethodOutput outputAsLong = new MethodOutput((ClassVisitor)writer, 1, "asLong", "()J", null, null);
            outputAsLong.start();
            definition.defineAsLong(outputAsLong);
            outputAsLong.end();
            final MethodOutput outputAsFloat = new MethodOutput((ClassVisitor)writer, 1, "asFloat", "()F", null, null);
            outputAsFloat.start();
            definition.defineAsFloat(outputAsFloat);
            outputAsFloat.end();
            final MethodOutput outputAsDouble = new MethodOutput((ClassVisitor)writer, 1, "asDouble", "()D", null, null);
            outputAsDouble.start();
            definition.defineAsDouble(outputAsDouble);
            outputAsDouble.end();
            final MethodOutput outputAsString = new MethodOutput((ClassVisitor)writer, 1, "asString", "()Ljava/lang/String;", null, null);
            outputAsString.start();
            definition.defineAsString(outputAsString);
            outputAsString.end();
            final MethodOutput outputAs = new MethodOutput((ClassVisitor)writer, 1, "as", "(Ljava/lang/Class;)" + ZenTypeUtil.signature(IAny.class), "<T:Ljava/lang/Object;>(Ljava/lang/Class<TT;>;)TT;", null);
            outputAs.start();
            definition.defineAs(outputAs);
            outputAs.end();
            final MethodOutput outputIs = new MethodOutput((ClassVisitor)writer, 1, "is", "(Ljava/lang/Class;)Z", "(Ljava/lang/Class<*>;)Z", null);
            outputIs.start();
            definition.defineIs(outputIs);
            outputIs.end();
            final MethodOutput outputCanCastImplicit = new MethodOutput((ClassVisitor)writer, 1, "canCastImplicit", "(" + ZenTypeUtil.signature(Class.class) + ")Z", "(Ljava/lang/Class<*>;)Z", null);
            outputCanCastImplicit.start();
            outputCanCastImplicit.loadObject(1);
            outputCanCastImplicit.invokeStatic(name, "rtCanCastImplicit", "(Ljava/lang/Class;)Z");
            outputCanCastImplicit.returnInt();
            outputCanCastImplicit.end();
            final MethodOutput outputGetNumberType = new MethodOutput((ClassVisitor)writer, 1, "getNumberType", "()I", null, null);
            outputGetNumberType.start();
            definition.defineGetNumberType(outputGetNumberType);
            outputGetNumberType.end();
            final MethodOutput outputIteratorSingle = new MethodOutput((ClassVisitor)writer, 1, "iteratorSingle", "()" + ZenTypeUtil.signature(Iterator.class), "()Ljava/util/Iterator<Lstanhebben/zenscript/value/IAny;>;", null);
            outputIteratorSingle.start();
            definition.defineIteratorSingle(outputIteratorSingle);
            outputIteratorSingle.end();
            final MethodOutput outputIteratorMulti = new MethodOutput((ClassVisitor)writer, 1, "iteratorMulti", "(I)Ljava/util/Iterator;", "(I)Ljava/util/Iterator<[Lstanhebben/zenscript/value/IAny;>;", null);
            outputIteratorMulti.start();
            definition.defineIteratorMulti(outputIteratorMulti);
            outputIteratorMulti.end();
            final MethodOutput outputHashCode = new MethodOutput((ClassVisitor)writer, 1, "hashCode", "()I", null, null);
            outputHashCode.start();
            definition.defineHashCode(outputHashCode);
            outputHashCode.end();
            writer.visitEnd();
            return writer.toByteArray();
        }
        catch (final Exception ex) {
            throw new RuntimeException("Could not construct any class for " + name, ex);
        }
    }
    
    public static void throwUnsupportedException(final MethodOutput output, final String fromType, final String operation) {
        output.newObject(UnsupportedOperationException.class);
        output.dup();
        output.constant(fromType + " does not support the " + operation + " operator");
        output.construct(UnsupportedOperationException.class, String.class);
        output.aThrow();
    }
    
    public static void throwCastException(final MethodOutput output, final String fromType, final String toType) {
        output.newObject(ClassCastException.class);
        output.dup();
        output.constant("Cannot cast " + fromType + " to " + toType);
        output.construct(ClassCastException.class, String.class);
        output.aThrow();
    }
    
    public static void throwCastException(final MethodOutput output, final String fromType, final int local) {
        output.newObject(ClassCastException.class);
        output.dup();
        output.newObject(StringBuilder.class);
        output.dup();
        output.construct(StringBuilder.class, new Class[0]);
        output.constant("Cannot cast " + fromType + " to ");
        output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
        output.loadObject(local);
        output.invokeVirtual(Class.class, "getName", String.class, new Class[0]);
        output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
        output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
        output.construct(ClassCastException.class, String.class);
        output.aThrow();
    }
    
    static {
        METHOD_NOT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "not", new Class[0]);
        METHOD_NEG = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "neg", new Class[0]);
        METHOD_ADD = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "add", IAny.class);
        METHOD_CAT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "cat", IAny.class);
        METHOD_SUB = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "sub", IAny.class);
        METHOD_MUL = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "mul", IAny.class);
        METHOD_DIV = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "div", IAny.class);
        METHOD_MOD = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "mod", IAny.class);
        METHOD_AND = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "and", IAny.class);
        METHOD_OR = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "or", IAny.class);
        METHOD_XOR = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "xor", IAny.class);
        METHOD_RANGE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "range", IAny.class);
        METHOD_COMPARETO = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "compareTo", IAny.class);
        METHOD_CONTAINS = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "contains", IAny.class);
        METHOD_MEMBERGET = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "memberGet", String.class);
        METHOD_MEMBERSET = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "memberSet", String.class, IAny.class);
        METHOD_MEMBERCALL = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "memberCall", String.class, IAny[].class);
        METHOD_INDEXGET = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "indexGet", IAny.class);
        METHOD_INDEXSET = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "indexSet", IAny.class, IAny.class);
        METHOD_CALL = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "call", IAny[].class);
        METHOD_ASBOOL = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asBool", new Class[0]);
        METHOD_ASBYTE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asByte", new Class[0]);
        METHOD_ASSHORT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asShort", new Class[0]);
        METHOD_ASINT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asInt", new Class[0]);
        METHOD_ASLONG = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asLong", new Class[0]);
        METHOD_ASFLOAT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asFloat", new Class[0]);
        METHOD_ASDOUBLE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asDouble", new Class[0]);
        METHOD_ASSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "asString", new Class[0]);
        METHOD_AS = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "as", Class.class);
        METHOD_IS = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "is", Class.class);
        METHOD_CANCASTIMPLICIT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "canCastImplicit", Class.class);
        METHOD_GETNUMBERTYPE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "getNumberType", new Class[0]);
        METHOD_ITERATORSINGLE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "iteratorSingle", new Class[0]);
        METHOD_ITERATORMULTI = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, IAny.class, "iteratorMulti", Integer.TYPE);
        SIG_ANY = "()" + ZenTypeUtil.signature(IAny.class);
        SIG_ANY_ANY = "(" + ZenTypeUtil.signature(IAny.class) + ")" + ZenTypeUtil.signature(IAny.class);
        SIG_ANY_INT = "(" + ZenTypeUtil.signature(IAny.class) + ")I";
        SIG_ANY_BOOL = "(" + ZenTypeUtil.signature(IAny.class) + ")Z";
        SIG_STRING_ANY = "(" + ZenTypeUtil.signature(String.class) + ")" + ZenTypeUtil.signature(IAny.class);
        SIG_STRING_ANY_VOID = "(" + ZenTypeUtil.signature(String.class) + ZenTypeUtil.signature(IAny.class) + ")V";
        SIG_STRING_ANYARRAY_ANY = "(" + ZenTypeUtil.signature(String.class) + ZenTypeUtil.signature(IAny[].class) + ")" + ZenTypeUtil.signature(IAny.class);
        SIG_ANY_ANY_VOID = "(" + ZenTypeUtil.signature(IAny.class) + ZenTypeUtil.signature(IAny.class) + ")V";
        SIG_ANYARRAY_ANY = "(" + ZenTypeUtil.signature(IAny[].class) + ")" + ZenTypeUtil.signature(IAny.class);
    }
}
