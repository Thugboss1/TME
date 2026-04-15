// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.network;

import xyz.vsngamer.elevator.blocks.BlockElevator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import xyz.vsngamer.elevator.init.ModSounds;
import xyz.vsngamer.elevator.init.ModConfig;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class TeleportHandler implements IMessageHandler<TeleportRequest, IMessage>
{
    public IMessage onMessage(final TeleportRequest message, final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        final World world = player.field_70170_p;
        final BlockPos from = message.getFrom();
        final BlockPos to = message.getTo();
        if (from.func_177958_n() != to.func_177958_n() || from.func_177952_p() != to.func_177952_p()) {
            return null;
        }
        if (player.func_174831_c(from) > 4.0) {
            return null;
        }
        final IBlockState fromState = world.func_180495_p(from);
        final IBlockState toState = world.func_180495_p(to);
        if (!isElevator(fromState) || !isElevator(toState)) {
            return null;
        }
        if (!validateTarget((IBlockAccess)world, to)) {
            return null;
        }
        player.func_71121_q().func_152344_a(() -> {
            if (ModConfig.serverConfig.precisionTarget) {
                player.func_70634_a(to.func_177958_n() + 0.5, to.func_177956_o() + 1.0, to.func_177952_p() + 0.5);
            }
            else {
                player.func_70634_a(player.field_70165_t, to.func_177956_o() + 1.0, player.field_70161_v);
            }
            player.field_70181_x = 0.0;
            world.func_184133_a((EntityPlayer)null, to, ModSounds.teleport, SoundCategory.BLOCKS, 1.0f, 1.0f);
            return;
        });
        return null;
    }
    
    public static boolean validateTarget(final IBlockAccess world, final BlockPos target) {
        return validateTarget(world.func_180495_p(target.func_177981_b(1))) && validateTarget(world.func_180495_p(target.func_177981_b(2)));
    }
    
    private static boolean validateTarget(final IBlockState blockState) {
        return !blockState.func_191058_s();
    }
    
    public static boolean isElevator(final IBlockState blockState) {
        return blockState.func_177230_c() instanceof BlockElevator;
    }
}
