// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.value;

import java.util.Iterator;

public interface IAny
{
    public static final String NAME = "stanhebben/zenscript/value/IAny";
    public static final int NUM_BYTE = 1;
    public static final int NUM_SHORT = 2;
    public static final int NUM_INT = 3;
    public static final int NUM_LONG = 4;
    public static final int NUM_FLOAT = 5;
    public static final int NUM_DOUBLE = 6;
    
    IAny not();
    
    IAny neg();
    
    IAny add(final IAny p0);
    
    IAny sub(final IAny p0);
    
    IAny cat(final IAny p0);
    
    IAny mul(final IAny p0);
    
    IAny div(final IAny p0);
    
    IAny mod(final IAny p0);
    
    IAny and(final IAny p0);
    
    IAny or(final IAny p0);
    
    IAny xor(final IAny p0);
    
    IAny range(final IAny p0);
    
    int compareTo(final IAny p0);
    
    boolean contains(final IAny p0);
    
    IAny memberGet(final String p0);
    
    void memberSet(final String p0, final IAny p1);
    
    IAny memberCall(final String p0, final IAny... p1);
    
    IAny indexGet(final IAny p0);
    
    void indexSet(final IAny p0, final IAny p1);
    
    IAny call(final IAny... p0);
    
    boolean asBool();
    
    byte asByte();
    
    short asShort();
    
    int asInt();
    
    long asLong();
    
    float asFloat();
    
    double asDouble();
    
    String asString();
    
     <T> T as(final Class<T> p0);
    
    boolean is(final Class<?> p0);
    
    boolean canCastImplicit(final Class<?> p0);
    
    int getNumberType();
    
    Iterator<IAny> iteratorSingle();
    
    Iterator<IAny[]> iteratorMulti(final int p0);
}
