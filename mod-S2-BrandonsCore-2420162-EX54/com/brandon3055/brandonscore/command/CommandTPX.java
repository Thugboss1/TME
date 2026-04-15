// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.command;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.CommandException;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.command.ICommand;
import com.brandon3055.brandonscore.lib.TeleportUtils;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandTPX extends CommandBase
{
    public String func_71517_b() {
        return "tpx";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "bc.commands.tpx.usage";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            throw new WrongUsageException("bc.commands.tpx.usage", new Object[0]);
        }
        boolean isFirstPlayer = false;
        try {
            func_184885_b(server, sender, args[0]);
            isFirstPlayer = true;
        }
        catch (final EntityNotFoundException ex) {}
        Entity entity;
        if (args.length == 1 || args.length == 3 || (args.length == 4 && !isFirstPlayer)) {
            entity = (Entity)func_71521_c(sender);
        }
        else {
            entity = func_184885_b(server, sender, args[0]);
        }
        if (args.length == 1 || args.length == 2) {
            final String t = (args.length == 2) ? args[1] : args[0];
            try {
                final Entity target = func_184885_b(server, sender, t);
                TeleportUtils.teleportEntity(entity, target.field_71093_bK, target.field_70165_t, target.field_70163_u, target.field_70161_v);
                func_152373_a(sender, (ICommand)this, "commands.tp.success", new Object[] { entity.func_70005_c_(), target.func_70005_c_() });
                return;
            }
            catch (final EntityNotFoundException ex2) {
                try {
                    final int targetDim = func_175755_a(t);
                    if (!DimensionManager.isDimensionRegistered(targetDim)) {
                        throw new WrongUsageException("bc.commands.tpx.invalid_dim", new Object[0]);
                    }
                    TeleportUtils.teleportEntity(entity, targetDim, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
                    func_152373_a(sender, (ICommand)this, "bc.commands.tpx.success.dim", new Object[] { entity.func_70005_c_(), targetDim });
                    return;
                }
                catch (final NumberInvalidException ex3) {
                    throw new CommandException("bc.commands.tpx.player_or_dim_not_found", new Object[] { t });
                }
            }
        }
        if (args.length >= 4 || !isFirstPlayer) {
            int i = isFirstPlayer ? 1 : 0;
            final CommandBase.CoordinateArg xArg = func_175770_a(entity.field_70165_t, args[i++], true);
            final CommandBase.CoordinateArg yArg = func_175767_a(entity.field_70163_u, args[i++], -4096, 4096, false);
            final CommandBase.CoordinateArg zArg = func_175770_a(entity.field_70161_v, args[i++], true);
            int dim = entity.field_71093_bK;
            if (args.length > i) {
                final String arg = args[i++];
                if (!arg.equals("~")) {
                    dim = func_175755_a(arg);
                }
            }
            final CommandBase.CoordinateArg yawArg = func_175770_a((double)entity.field_70177_z, (args.length > i) ? args[i++] : "~", false);
            final CommandBase.CoordinateArg pitchArg = func_175770_a((double)entity.field_70125_A, (args.length > i) ? args[i] : "~", false);
            TeleportUtils.teleportEntity(entity, dim, xArg.func_179628_a(), yArg.func_179628_a(), zArg.func_179628_a(), (float)yawArg.func_179628_a(), (float)pitchArg.func_179628_a());
            func_152373_a(sender, (ICommand)this, "bc.commands.tpx.success.coordinates", new Object[] { entity.func_70005_c_(), xArg.func_179628_a(), yArg.func_179628_a(), zArg.func_179628_a(), dim });
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1 || args.length == 2) {
            return func_71530_a(args, server.func_71213_z());
        }
        return super.func_184883_a(server, sender, args, targetPos);
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return index == 0;
    }
}
