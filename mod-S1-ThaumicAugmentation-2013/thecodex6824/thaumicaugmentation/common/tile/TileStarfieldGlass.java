// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import net.minecraft.tileentity.TileEntity;

public class TileStarfieldGlass extends TileEntity implements IShaderRenderingCallback
{
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public double func_145833_n() {
        return 16384.0;
    }
    
    public void renderWithShader(final ShaderType type, final double pX, final double pY, final double pZ) {
        ThaumicAugmentation.proxy.getRenderHelper().renderStarfieldGlass(type, this, pX, pY, pZ);
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
}
