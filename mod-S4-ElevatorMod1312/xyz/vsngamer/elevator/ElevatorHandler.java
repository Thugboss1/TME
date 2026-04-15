// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import xyz.vsngamer.elevator.network.TeleportRequest;
import xyz.vsngamer.elevator.network.NetworkHandler;
import xyz.vsngamer.elevator.init.ModConfig;
import net.minecraft.world.IBlockAccess;
import xyz.vsngamer.elevator.network.TeleportHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ElevatorHandler
{
    private static boolean lastSneaking;
    private static boolean lastJumping;
    
    @SubscribeEvent
    public void onInput(final InputEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (!player.func_175149_v()) {
            final boolean sneaking = player.func_70093_af();
            if (ElevatorHandler.lastSneaking != sneaking && (ElevatorHandler.lastSneaking = sneaking)) {
                tryTeleport((EntityPlayer)player, EnumFacing.DOWN);
            }
            final boolean jumping = player.field_71158_b.field_78901_c;
            if (ElevatorHandler.lastJumping != jumping && (ElevatorHandler.lastJumping = jumping)) {
                tryTeleport((EntityPlayer)player, EnumFacing.UP);
            }
        }
    }
    
    private static void tryTeleport(final EntityPlayer player, final EnumFacing facing) {
        final World world = player.field_70170_p;
        IBlockState fromState = null;
        BlockPos fromPos = new BlockPos(player.field_70165_t, player.field_70163_u + 0.5, player.field_70161_v);
        boolean elevator = false;
        for (int i = 0; i <= 2; ++i) {
            fromState = world.func_180495_p(fromPos);
            if (elevator = TeleportHandler.isElevator(fromState)) {
                break;
            }
            fromPos = fromPos.func_177977_b();
        }
        if (!elevator) {
            return;
        }
        final BlockPos.MutableBlockPos toPos = new BlockPos.MutableBlockPos(fromPos);
        IBlockState toState;
        do {
            toPos.func_185336_p(toPos.func_177956_o() + facing.func_96559_d());
            if (Math.abs(toPos.func_177956_o() - fromPos.func_177956_o()) > ModConfig.getClientConfig().range) {
                return;
            }
            toState = world.func_180495_p((BlockPos)toPos);
        } while (!TeleportHandler.isElevator(toState) || !TeleportHandler.validateTarget((IBlockAccess)world, (BlockPos)toPos) || (ModConfig.getClientConfig().sameColor && fromState.func_177230_c() != toState.func_177230_c()));
        NetworkHandler.networkWrapper.sendToServer((IMessage)new TeleportRequest(fromPos, (BlockPos)toPos));
    }
}
