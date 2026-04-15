// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.text.expand;

import crafttweaker.api.data.DataList;
import crafttweaker.api.data.DataMap;
import crafttweaker.api.data.IData;
import net.minecraft.util.text.TextComponentTranslation;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.text.TextComponentString;
import crafttweaker.api.text.ITextComponent;
import stanhebben.zenscript.annotations.ZenExpansion;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenExpansion("crafttweaker.text.ITextComponent")
public class ExpandTextComponent
{
    @ZenMethodStatic
    public static ITextComponent fromString(final String s) {
        return CraftTweakerMC.getITextComponent((net.minecraft.util.text.ITextComponent)new TextComponentString(s));
    }
    
    @ZenMethodStatic
    public static ITextComponent fromTranslation(final String translationKey) {
        return CraftTweakerMC.getITextComponent((net.minecraft.util.text.ITextComponent)new TextComponentTranslation(translationKey, new Object[0]));
    }
    
    @ZenMethodStatic
    public static ITextComponent fromTranslation(final String translationKey, final Object... args) {
        return CraftTweakerMC.getITextComponent((net.minecraft.util.text.ITextComponent)new TextComponentTranslation(translationKey, args));
    }
    
    @ZenMethodStatic
    public static ITextComponent fromData(final IData data) {
        if (data instanceof DataMap || data instanceof DataList) {
            return CraftTweakerMC.getITextComponent(net.minecraft.util.text.ITextComponent.Serializer.func_186877_b(data.asString()));
        }
        throw new IllegalArgumentException("data argument must be DataMap or DataList!");
    }
}
