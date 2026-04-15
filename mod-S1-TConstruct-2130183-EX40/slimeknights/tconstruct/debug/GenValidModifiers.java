// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.debug;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import net.minecraftforge.items.ItemHandlerHelper;
import slimeknights.tconstruct.tools.modifiers.ModFortify;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class GenValidModifiers extends CommandBase
{
    public String func_71517_b() {
        return "genValidModifiers";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Hold tool while calling /genValidModifiers to generate all modified variants";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (sender.func_174793_f() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sender.func_174793_f();
            final ItemStack item = player.field_71071_by.func_70448_g();
            sender.func_145747_a((ITextComponent)new TextComponentString(item.func_82833_r() + " accepts the following modifiers:"));
            for (final IModifier mod : TinkerRegistry.getAllModifiers()) {
                if (!mod.hasItemsToApplyWith()) {
                    continue;
                }
                try {
                    if ((!(mod instanceof ModifierTrait) && mod instanceof AbstractTrait) || !mod.canApply(item.func_77946_l(), item) || (!mod.getIdentifier().equals("fortified") && mod instanceof ModFortify)) {
                        continue;
                    }
                    final ItemStack copy = item.func_77946_l();
                    mod.apply(copy);
                    ItemHandlerHelper.giveItemToPlayer(player, copy);
                }
                catch (final TinkerGuiException ex) {}
            }
        }
    }
}
