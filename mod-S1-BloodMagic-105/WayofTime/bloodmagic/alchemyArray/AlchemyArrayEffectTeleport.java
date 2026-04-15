// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.world.WorldServer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketUpdateHealth;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.tileentity.TileEntity;

public class AlchemyArrayEffectTeleport extends AlchemyArrayEffect
{
    public static final int MAX_SEARCH = 20;
    public static final int TELEPORT_DELAY = 40;
    
    public AlchemyArrayEffectTeleport(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        return false;
    }
    
    @Override
    public void onEntityCollidedWithBlock(final IAlchemyArray array, final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        final EnumFacing direction = array.getRotation();
        this.teleportEntityInDirection(world, pos, entity, direction);
    }
    
    public void teleportEntityInDirection(final World world, final BlockPos currentPos, final Entity entity, final EnumFacing direction) {
        if (entity != null && entity.field_71088_bW <= 0) {
            for (int i = 1; i <= 20; ++i) {
                final BlockPos offsetPos = currentPos.func_177967_a(direction, i);
                final Block testBlock = world.func_180495_p(offsetPos).func_177230_c();
                if (testBlock == RegistrarBloodMagicBlocks.ALCHEMY_ARRAY) {
                    final int x = offsetPos.func_177958_n();
                    final int y = offsetPos.func_177956_o();
                    final int z = offsetPos.func_177952_p();
                    entity.func_130014_f_().func_184134_a((double)x, (double)y, (double)z, SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
                    entity.field_71088_bW = 40;
                    if (!world.field_72995_K) {
                        if (entity instanceof EntityPlayer) {
                            final EntityPlayerMP player = (EntityPlayerMP)entity;
                            player.func_70634_a(x + 0.5, y + 0.5, z + 0.5);
                            player.func_130014_f_().func_72866_a((Entity)player, false);
                            player.field_71135_a.func_147359_a((Packet)new SPacketUpdateHealth(player.func_110143_aJ(), player.func_71024_bL().func_75116_a(), player.func_71024_bL().func_75115_e()));
                        }
                        else {
                            final WorldServer worldServer = (WorldServer)entity.func_130014_f_();
                            entity.func_70107_b(x + 0.5, y + 0.5, z + 0.5);
                            worldServer.func_82742_i();
                        }
                    }
                    return;
                }
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectTeleport(this.key);
    }
}
