// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.oredict;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.api.oredict.WeightedOreDictEntry;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.oredict.IOreDictEntry")
@ZenRegister
public class ExpandOreDictEntry
{
    @ZenOperator(OperatorType.MOD)
    public static WeightedOreDictEntry percent(final IOreDictEntry thisEntry, final float p) {
        return new WeightedOreDictEntry(thisEntry, p * 0.01f);
    }
    
    @ZenMethod
    public static WeightedOreDictEntry weight(final IOreDictEntry thisEntry, final float p) {
        return new WeightedOreDictEntry(thisEntry, p);
    }
}
