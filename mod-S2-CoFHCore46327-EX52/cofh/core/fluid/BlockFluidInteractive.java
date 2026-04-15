// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.fluid;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;

public class BlockFluidInteractive extends BlockFluidCore
{
    private final HashMap<IBlockState, IBlockState> collisionMap;
    private final HashMap<Block, IBlockState> anyState;
    
    public BlockFluidInteractive(final Fluid fluid, final Material material, final String name) {
        super(fluid, material, name);
        this.collisionMap = new HashMap<IBlockState, IBlockState>();
        this.anyState = new HashMap<Block, IBlockState>();
    }
    
    public BlockFluidInteractive(final Fluid fluid, final Material material, final String modName, final String name) {
        super(fluid, material, modName, name);
        this.collisionMap = new HashMap<IBlockState, IBlockState>();
        this.anyState = new HashMap<Block, IBlockState>();
    }
    
    public boolean addInteraction(final Block preBlock, final Block postBlock) {
        return preBlock != null && postBlock != null && this.addInteraction(preBlock.func_176223_P(), postBlock.func_176223_P(), true);
    }
    
    public boolean addInteraction(final IBlockState pre, final IBlockState post) {
        return this.addInteraction(pre, post, false);
    }
    
    public boolean addInteraction(final IBlockState pre, final IBlockState post, final boolean anyState) {
        if (pre == null || post == null) {
            return false;
        }
        if (anyState) {
            this.anyState.put(pre.func_177230_c(), post);
        }
        else {
            this.collisionMap.put(pre, post);
        }
        return true;
    }
    
    public boolean addInteraction(final IBlockState pre, final Block postBlock) {
        return this.addInteraction(pre, postBlock.func_176223_P(), false);
    }
    
    public boolean hasInteraction(final IBlockState state) {
        return this.collisionMap.containsKey(state) || this.anyState.containsKey(state.func_177230_c());
    }
    
    protected void checkForInteraction(final World world, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            this.interactWithBlock(world, pos.func_177972_a(face));
        }
        this.interactWithBlock(world, pos.func_177982_a(-1, 0, -1));
        this.interactWithBlock(world, pos.func_177982_a(-1, 0, 1));
        this.interactWithBlock(world, pos.func_177982_a(1, 0, -1));
        this.interactWithBlock(world, pos.func_177982_a(1, 0, 1));
    }
    
    protected void interactWithBlock(final World world, final BlockPos pos) {
    }
    
    public IBlockState getInteraction(final IBlockState state) {
        if (this.collisionMap.containsKey(state)) {
            return this.collisionMap.get(state);
        }
        return this.anyState.get(state.func_177230_c());
    }
}
