// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.command.expand;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.text.ITextComponent;
import crafttweaker.api.command.ICommandSender;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.command.ICommandSender")
@ZenRegister
public class ExpandCommandSender
{
    @ZenMethod
    public static void sendRichTextMessage(final ICommandSender sender, final ITextComponent textComponent) {
        CraftTweakerMC.getICommandSender(sender).func_145747_a(CraftTweakerMC.getITextComponent(textComponent));
    }
}
