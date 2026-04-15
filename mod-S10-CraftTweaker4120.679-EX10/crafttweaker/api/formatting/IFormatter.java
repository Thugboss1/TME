// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.formatting;

import stanhebben.zenscript.annotations.ZenMethod;

public interface IFormatter
{
    IFormattedText string(final String p0);
    
    @ZenMethod
    IFormattedText black(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkBlue(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkGreen(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkAqua(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkRed(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkPurple(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText gold(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText gray(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText darkGray(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText blue(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText green(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText aqua(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText red(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText lightPurple(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText yellow(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText white(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText obfuscated(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText bold(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText strikethrough(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText underline(final IFormattedText p0);
    
    @ZenMethod
    IFormattedText italic(final IFormattedText p0);
}
