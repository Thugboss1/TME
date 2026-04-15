// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMemberSetter;
import stanhebben.zenscript.annotations.ZenMemberGetter;
import java.util.Map;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenCaster;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.data.IData")
@ZenRegister
public interface IData
{
    @ZenOperator(OperatorType.ADD)
    IData add(final IData p0);
    
    @ZenOperator(OperatorType.SUB)
    IData sub(final IData p0);
    
    @ZenOperator(OperatorType.MUL)
    IData mul(final IData p0);
    
    @ZenOperator(OperatorType.DIV)
    IData div(final IData p0);
    
    @ZenOperator(OperatorType.MOD)
    IData mod(final IData p0);
    
    @ZenOperator(OperatorType.AND)
    IData and(final IData p0);
    
    @ZenOperator(OperatorType.OR)
    IData or(final IData p0);
    
    @ZenOperator(OperatorType.XOR)
    IData xor(final IData p0);
    
    @ZenOperator(OperatorType.NEG)
    IData neg();
    
    @ZenOperator(OperatorType.NOT)
    IData not();
    
    @ZenCaster
    @ZenMethod
    boolean asBool();
    
    @ZenCaster
    @ZenMethod
    byte asByte();
    
    @ZenCaster
    @ZenMethod
    short asShort();
    
    @ZenCaster
    @ZenMethod
    int asInt();
    
    @ZenCaster
    @ZenMethod
    long asLong();
    
    @ZenCaster
    @ZenMethod
    float asFloat();
    
    @ZenCaster
    @ZenMethod
    double asDouble();
    
    @ZenCaster
    @ZenMethod
    String asString();
    
    @ZenCaster
    @ZenMethod
    List<IData> asList();
    
    @ZenCaster
    @ZenMethod
    Map<String, IData> asMap();
    
    @ZenCaster
    @ZenMethod
    byte[] asByteArray();
    
    @ZenCaster
    @ZenMethod
    int[] asIntArray();
    
    @ZenOperator(OperatorType.INDEXGET)
    IData getAt(final int p0);
    
    @ZenOperator(OperatorType.INDEXSET)
    void setAt(final int p0, final IData p1);
    
    @ZenMethod
    @ZenMemberGetter
    IData memberGet(final String p0);
    
    @ZenMethod
    @ZenMemberSetter
    void memberSet(final String p0, final IData p1);
    
    @ZenGetter
    int length();
    
    @ZenOperator(OperatorType.CONTAINS)
    boolean contains(final IData p0);
    
    @ZenOperator(OperatorType.COMPARE)
    int compareTo(final IData p0);
    
    @ZenOperator(OperatorType.EQUALS)
    boolean equals(final IData p0);
    
    @ZenGetter
    IData immutable();
    
    @ZenMethod
    IData update(final IData p0);
    
     <T> T convert(final IDataConverter<T> p0);
    
    String toString();
}
