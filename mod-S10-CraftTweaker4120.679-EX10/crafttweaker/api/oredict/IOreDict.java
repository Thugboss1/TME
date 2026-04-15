// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.oredict;

import stanhebben.zenscript.annotations.ZenGetter;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMemberGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.IterableSimple;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.oredict.IOreDict")
@IterableSimple("crafttweaker.oredict.IOreDictEntry")
@ZenRegister
public interface IOreDict extends Iterable<IOreDictEntry>
{
    @ZenMemberGetter
    @ZenOperator(OperatorType.INDEXGET)
    @ZenMethod
    IOreDictEntry get(final String p0);
    
    @ZenGetter("entries")
    List<IOreDictEntry> getEntries();
    
    @ZenOperator(OperatorType.CONTAINS)
    @ZenMethod
    boolean contains(final String p0);
}
