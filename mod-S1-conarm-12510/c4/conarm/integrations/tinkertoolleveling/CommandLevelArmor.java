// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.tinkertoolleveling;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.CommandException;
import slimeknights.toolleveling.ToolLevelNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandLevelArmor extends CommandBase
{
    public int func_82362_a() {
        return 4;
    }
    
    @Nonnull
    public String func_71517_b() {
        return "levelupArmor";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "/levelupArmor while holding a tinker armor in your hand";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
        final ItemStack itemStack = player.func_184614_ca();
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ArmorCore) {
            int xp;
            if (args.length > 0) {
                xp = func_175755_a(args[0]);
            }
            else {
                final ToolLevelNBT data = new ToolLevelNBT(TinkerUtil.getModifierTag(itemStack, ModArmorLeveling.modArmorLeveling.getModifierIdentifier()));
                xp = ModArmorLeveling.modArmorLeveling.getXpForLevelup(data.level);
            }
            ModArmorLeveling.modArmorLeveling.addXp(itemStack, xp, player);
            return;
        }
        throw new CommandException("No tinker armor in hand", new Object[0]);
    }
}
