// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.BlockStairs;

public class BlockIEStairs extends BlockStairs
{
    public boolean hasFlavour;
    public boolean isFlammable;
    public String name;
    float explosionResistance;
    BlockRenderLayer renderLayer;
    
    public BlockIEStairs(final String name, final IBlockState state) {
        super(state);
        this.hasFlavour = false;
        this.isFlammable = false;
        this.renderLayer = BlockRenderLayer.SOLID;
        this.name = name;
        this.func_149663_c("immersiveengineering." + name);
        this.func_149647_a(ImmersiveEngineering.creativeTab);
        this.field_149783_u = true;
        this.explosionResistance = this.field_149781_w / 5.0f;
        IEContent.registeredIEBlocks.add((Block)this);
        IEContent.registeredIEItems.add((Item)new ItemBlockIEStairs((Block)this));
    }
    
    public BlockIEStairs setFlammable(final boolean b) {
        this.isFlammable = b;
        return this;
    }
    
    public BlockIEStairs setHasFlavour(final boolean hasFlavour) {
        this.hasFlavour = hasFlavour;
        return this;
    }
    
    public float func_149638_a(final Entity exploder) {
        return this.explosionResistance;
    }
    
    public BlockIEStairs setExplosionResistance(final float explosionResistance) {
        this.explosionResistance = explosionResistance;
        return this;
    }
    
    public boolean doesSideBlockRendering(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.renderLayer == BlockRenderLayer.SOLID && super.doesSideBlockRendering(state, world, pos, face);
    }
    
    public BlockIEStairs setRenderLayer(final BlockRenderLayer layer) {
        this.renderLayer = layer;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return this.renderLayer;
    }
}
