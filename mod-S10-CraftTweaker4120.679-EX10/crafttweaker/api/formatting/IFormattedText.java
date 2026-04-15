// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.formatting;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.text.ITextComponent;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.formatting.IFormattedText")
@ZenRegister
public interface IFormattedText
{
    @ZenOperator(OperatorType.ADD)
    IFormattedText add(final IFormattedText p0);
    
    @ZenOperator(OperatorType.CAT)
    IFormattedText cat(final IFormattedText p0);
    
    String getText();
    
    @ZenCaster
    @ZenMethod
    default ITextComponent asTextComponent() {
        CraftTweakerAPI.logError(this.getClass().getCanonicalName() + " doesn't override IFormattedText#asTextComponent! It is a bug!");
        return null;
    }
}
