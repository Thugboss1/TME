// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import org.objectweb.asm.ClassVisitor;

public interface IAnyDefinition
{
    void defineMembers(final ClassVisitor p0);
    
    void defineStaticCanCastImplicit(final MethodOutput p0);
    
    void defineStaticAs(final MethodOutput p0);
    
    void defineNot(final MethodOutput p0);
    
    void defineNeg(final MethodOutput p0);
    
    void defineAdd(final MethodOutput p0);
    
    void defineSub(final MethodOutput p0);
    
    void defineCat(final MethodOutput p0);
    
    void defineMul(final MethodOutput p0);
    
    void defineDiv(final MethodOutput p0);
    
    void defineMod(final MethodOutput p0);
    
    void defineAnd(final MethodOutput p0);
    
    void defineOr(final MethodOutput p0);
    
    void defineXor(final MethodOutput p0);
    
    void defineRange(final MethodOutput p0);
    
    void defineCompareTo(final MethodOutput p0);
    
    void defineContains(final MethodOutput p0);
    
    void defineMemberGet(final MethodOutput p0);
    
    void defineMemberSet(final MethodOutput p0);
    
    void defineMemberCall(final MethodOutput p0);
    
    void defineIndexGet(final MethodOutput p0);
    
    void defineIndexSet(final MethodOutput p0);
    
    void defineCall(final MethodOutput p0);
    
    void defineAsBool(final MethodOutput p0);
    
    void defineAsByte(final MethodOutput p0);
    
    void defineAsShort(final MethodOutput p0);
    
    void defineAsInt(final MethodOutput p0);
    
    void defineAsLong(final MethodOutput p0);
    
    void defineAsFloat(final MethodOutput p0);
    
    void defineAsDouble(final MethodOutput p0);
    
    void defineAsString(final MethodOutput p0);
    
    void defineAs(final MethodOutput p0);
    
    void defineIs(final MethodOutput p0);
    
    void defineGetNumberType(final MethodOutput p0);
    
    void defineIteratorSingle(final MethodOutput p0);
    
    void defineIteratorMulti(final MethodOutput p0);
    
    void defineEquals(final MethodOutput p0);
    
    void defineHashCode(final MethodOutput p0);
}
