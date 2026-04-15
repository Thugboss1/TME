// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.command;

import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.world.SkyblockWorldEvents;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandSkyblockSpread extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "botania-skyblock-spread";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "<player> [<range>]";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        final int maxAllowed = 1000000;
        final int minAllowed = 250;
        final int minDist = 100;
        int maxrange = 200000;
        if (args.length == 2) {
            maxrange = func_175755_a(args[1]);
        }
        if (maxrange > maxAllowed) {
            throw new CommandException("botaniamisc.skyblockRangeTooHigh", new Object[0]);
        }
        if (maxrange < minAllowed) {
            throw new CommandException(I18n.func_74838_a("botaniamisc.skyblockRangeTooLow"), new Object[0]);
        }
        final EntityPlayer player = (EntityPlayer)func_184888_a(server, sender, args[0]);
        if (player != null) {
            final BlockPos spawn = player.field_70170_p.func_175694_M();
            int x;
            int z;
            do {
                x = player.field_70170_p.field_73012_v.nextInt(maxrange) - maxrange / 2 + spawn.func_177958_n();
                z = player.field_70170_p.field_73012_v.nextInt(maxrange) - maxrange / 2 + spawn.func_177952_p();
            } while (MathHelper.pointDistancePlane(x, z, spawn.func_177958_n(), spawn.func_177952_p()) < minDist);
            SkyblockWorldEvents.spawnPlayer(player, new BlockPos(x, spawn.func_177956_o(), z), true);
        }
    }
}
