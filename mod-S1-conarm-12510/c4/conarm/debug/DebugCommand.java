// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.debug;

import net.minecraft.item.ItemStack;
import net.minecraft.command.CommandException;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.command.CommandBase;

public class DebugCommand extends CommandBase
{
    private final List<String> aliases;
    
    public DebugCommand() {
        this.aliases = Lists.newArrayList((Object[])new String[] { "conarm", "DB", "db" });
    }
    
    @Nonnull
    public String func_71517_b() {
        return "db";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "db";
    }
    
    @Nonnull
    public List<String> func_71514_a() {
        return this.aliases;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
        final ItemStack itemStack = player.func_184614_ca();
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ArmorCore) {
            int damage;
            if (args.length > 0) {
                damage = func_175755_a(args[0]);
            }
            else {
                damage = ToolHelper.getCurrentDurability(itemStack) - 1;
            }
            ArmorHelper.damageArmor(itemStack, DamageSource.field_76380_i, damage, player, EntityLiving.func_184640_d(itemStack).func_188454_b());
            return;
        }
        throw new CommandException("No tinker armor in hand", new Object[0]);
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
}
