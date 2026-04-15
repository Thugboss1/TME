// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import net.minecraft.block.SoundType;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketFXSignal extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final VisualFXType visualFX;
    private final SoundFXType soundFX;
    private final IBlockState blockState;
    
    public PacketFXSignal(final VisualFXType type, final BlockPos pos, final IBlockState blockState) {
        this(type, SoundFXType.NONE, pos, blockState);
    }
    
    public PacketFXSignal(final SoundFXType type, final BlockPos pos, final IBlockState blockState) {
        this(VisualFXType.NONE, type, pos, blockState);
    }
    
    public PacketFXSignal(final VisualFXType visualFX, final SoundFXType soundFX, final BlockPos pos, final IBlockState blockState) {
        this.pos = pos;
        this.visualFX = visualFX;
        this.soundFX = soundFX;
        this.blockState = blockState;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeByte(this.visualFX.ordinal());
        data.writeByte(this.soundFX.ordinal());
        final NBTTagCompound tag = new NBTTagCompound();
        NBTUtil.func_190009_a(tag, this.blockState);
        data.func_150786_a(tag);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.FX_SIGNAL;
    }
    
    public enum VisualFXType
    {
        NONE, 
        BLOCK_BREAK, 
        SAPLING_PLACE;
    }
    
    public enum SoundFXType
    {
        NONE, 
        BLOCK_BREAK, 
        BLOCK_PLACE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final VisualFXType visualFX = VisualFXType.values()[data.readByte()];
            final SoundFXType soundFX = SoundFXType.values()[data.readByte()];
            final World world = player.field_70170_p;
            final IBlockState blockState = NBTUtil.func_190008_d(data.func_150793_b());
            final Block block = blockState.func_177230_c();
            if (visualFX == VisualFXType.BLOCK_BREAK) {
                Minecraft.func_71410_x().field_71452_i.func_180533_a(pos, blockState);
            }
            if (soundFX != SoundFXType.NONE) {
                final SoundType soundType = block.getSoundType(blockState, world, pos, (Entity)null);
                if (soundFX == SoundFXType.BLOCK_BREAK) {
                    world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, soundType.func_185845_c(), SoundCategory.BLOCKS, (soundType.func_185843_a() + 1.0f) / 2.0f, soundType.func_185847_b() * 0.8f, false);
                }
                else if (soundFX == SoundFXType.BLOCK_PLACE) {
                    world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, soundType.func_185841_e(), SoundCategory.BLOCKS, (soundType.func_185843_a() + 1.0f) / 2.0f, soundType.func_185847_b() * 0.8f, false);
                }
            }
        }
    }
}
