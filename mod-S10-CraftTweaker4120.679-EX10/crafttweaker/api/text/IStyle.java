// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.text;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.text.IStyle")
public interface IStyle
{
    @ZenGetter("parent")
    IStyle getParent();
    
    @ZenSetter("parent")
    void setParent(final IStyle p0);
    
    @ZenGetter("bold")
    boolean getBold();
    
    @ZenSetter("bold")
    void setBold(final boolean p0);
    
    @ZenGetter("italic")
    boolean getItalic();
    
    @ZenSetter("italic")
    void setItalic(final boolean p0);
    
    @ZenGetter("underline")
    boolean getUnderline();
    
    @ZenSetter("underline")
    void setUnderline(final boolean p0);
    
    @ZenGetter("strikethrough")
    boolean getStrikethrough();
    
    @ZenSetter("strikethrough")
    void setStrikethrough(final boolean p0);
    
    @ZenGetter("obfuscated")
    boolean getObfuscated();
    
    @ZenSetter("obfuscated")
    void setObfuscated(final boolean p0);
    
    @ZenGetter("insertion")
    String getInsertion();
    
    @ZenSetter("insertion")
    void setInsertion(final String p0);
    
    @ZenGetter("color")
    String getColor();
    
    @ZenSetter("color")
    void setColor(final String p0);
    
    @ZenMethod
    IStyle createShallowCopy();
    
    @ZenMethod
    IStyle createDeepCopy();
    
    Object getInternal();
}
