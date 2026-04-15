// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.command;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommand;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.CommandBase;

public class CommandClearCosArmor extends CommandBase
{
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP target = (args.length == 0) ? func_71521_c(sender) : func_184888_a(server, sender, args[0]);
        CosmeticArmorReworked.invMan.getCosArmorInventory(target.func_110124_au()).func_174888_l();
        func_152373_a(sender, (ICommand)this, "cos.command.clearcosarmor.success", new Object[] { target.func_70005_c_() });
    }
    
    public String func_71517_b() {
        return "clearcosarmor";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1) {
            return func_71530_a(args, server.func_71213_z());
        }
        return Collections.emptyList();
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "cos.command.clearcosarmor";
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return index == 0;
    }
}
