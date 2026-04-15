// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import net.minecraft.util.EnumFacing;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.IBlockAccess;

public class AirBlockRenderWorld implements IBlockAccess
{
    private final Biome globalBiome;
    private final WorldType globalType;
    
    public AirBlockRenderWorld(final Biome globalBiome, final WorldType globalType) {
        this.globalBiome = globalBiome;
        this.globalType = globalType;
    }
    
    @Nullable
    public TileEntity func_175625_s(final BlockPos pos) {
        return null;
    }
    
    public int func_175626_b(final BlockPos pos, final int lightValue) {
        return 0;
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        return Blocks.field_150350_a.func_176223_P();
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        return true;
    }
    
    public Biome func_180494_b(final BlockPos pos) {
        return this.globalBiome;
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
        return 0;
    }
    
    public WorldType func_175624_G() {
        return this.globalType;
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
        return _default;
    }
}
