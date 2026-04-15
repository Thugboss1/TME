// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.text;

import stanhebben.zenscript.annotations.ZenMethod;
import java.util.List;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.text.ITextComponent")
public interface ITextComponent
{
    @ZenOperator(OperatorType.ADD)
    ITextComponent append(final ITextComponent p0);
    
    @ZenOperator(OperatorType.CAT)
    default ITextComponent cat(final ITextComponent text) {
        return this.append(text);
    }
    
    @ZenSetter("style")
    void setStyle(final IStyle p0);
    
    @ZenGetter("style")
    IStyle getStyle();
    
    @ZenGetter("unformattedComponentText")
    String getUnformattedComponentText();
    
    @ZenGetter("unformattedText")
    String getUnformattedText();
    
    @ZenGetter("formattedText")
    String getFormattedText();
    
    @ZenGetter("siblings")
    List<ITextComponent> getSiblings();
    
    @ZenMethod
    ITextComponent createCopy();
    
    Object getInternal();
}
