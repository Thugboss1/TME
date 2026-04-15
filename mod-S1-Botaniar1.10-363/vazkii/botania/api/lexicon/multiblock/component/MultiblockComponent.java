// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock.component;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;

public class MultiblockComponent
{
    protected BlockPos relPos;
    protected final IBlockState state;
    protected final TileEntity tileEntity;
    private final boolean doFancyRender;
    
    public MultiblockComponent(final BlockPos relPos, final IBlockState state) {
        this(relPos, state, null);
    }
    
    public MultiblockComponent(final BlockPos relPos, final IBlockState state, final boolean doFancyRender) {
        this(relPos, state, doFancyRender, null);
    }
    
    public MultiblockComponent(final BlockPos relPos, final IBlockState state, final TileEntity tileEntity) {
        this(relPos, state, state.func_177230_c().hasTileEntity(state) == (tileEntity != null), tileEntity);
    }
    
    public MultiblockComponent(final BlockPos relPos, final IBlockState state, final boolean doFancyRender, final TileEntity tileEntity) {
        this.relPos = relPos;
        this.state = state;
        this.tileEntity = tileEntity;
        this.doFancyRender = doFancyRender;
    }
    
    public BlockPos getRelativePosition() {
        return this.relPos;
    }
    
    public IBlockState getBlockState() {
        return this.state;
    }
    
    public boolean matches(final World world, final BlockPos pos) {
        return world.func_180495_p(pos) == this.state;
    }
    
    public ItemStack[] getMaterials() {
        return new ItemStack[] { new ItemStack(this.state.func_177230_c(), 1, this.state.func_177230_c().func_176201_c(this.state)) };
    }
    
    public void rotate(final double angle) {
        final double x = this.relPos.func_177958_n();
        final double z = this.relPos.func_177952_p();
        final double sin = Math.sin(angle);
        final double cos = Math.cos(angle);
        final double xn = x * cos - z * sin;
        final double zn = x * sin + z * cos;
        this.relPos = new BlockPos((int)Math.round(xn), this.relPos.func_177956_o(), (int)Math.round(zn));
    }
    
    public MultiblockComponent copy() {
        return new MultiblockComponent(this.relPos, this.state, this.tileEntity);
    }
    
    public TileEntity getTileEntity() {
        return this.tileEntity;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldDoFancyRender() {
        return this.doFancyRender;
    }
}
