// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;

public class TileCamo extends TileMod
{
    private static final String TAG_CAMO = "camo";
    private static final String TAG_CAMO_META = "camoMeta";
    public IBlockState camoState;
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        if (this.camoState != null) {
            cmp.func_74778_a("camo", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.camoState.func_177230_c())).toString());
            cmp.func_74768_a("camoMeta", this.camoState.func_177230_c().func_176201_c(this.camoState));
        }
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        final Block b = Block.func_149684_b(cmp.func_74779_i("camo"));
        if (b != null) {
            this.camoState = b.func_176203_a(cmp.func_74762_e("camoMeta"));
        }
    }
    
    @Override
    public void onDataPacket(final NetworkManager manager, final SPacketUpdateTileEntity packet) {
        super.onDataPacket(manager, packet);
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
}
