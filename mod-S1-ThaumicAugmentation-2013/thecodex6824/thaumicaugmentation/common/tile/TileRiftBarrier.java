// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import net.minecraft.tileentity.TileEntity;

public class TileRiftBarrier extends TileEntity implements IShaderRenderingCallback
{
    protected BlockPos lock;
    
    public TileRiftBarrier() {
        this.lock = BlockPos.field_177992_a;
    }
    
    public void setLock(final BlockPos pos) {
        this.lock = pos.func_185334_h();
    }
    
    public BlockPos getLock() {
        return this.lock;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public void renderWithShader(final ShaderType type, final double pX, final double pY, final double pZ) {
        ThaumicAugmentation.proxy.getRenderHelper().renderRiftBarrier(type, this, pX, pY, pZ);
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public double func_145833_n() {
        return 16384.0;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74783_a("lockPos", new int[] { this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() });
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        final int[] coord = compound.func_74759_k("lockPos");
        if (coord.length == 3) {
            this.lock = new BlockPos(coord[0], coord[1], coord[2]);
        }
    }
}
