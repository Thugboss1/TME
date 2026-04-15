// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import com.rwtema.extrautils2.textures.ISolidWorldTexture;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.textures.ConnectedTexture;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockConnectedTextureBase;

public class BlockIneffableGlass extends XUBlockConnectedTextureBase
{
    public static final PropertyEnumSimple<DecorStates> decor;
    
    public BlockIneffableGlass() {
        super(Material.field_151592_s);
    }
    
    public boolean func_149751_l(final IBlockState state) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).opacity == 0;
    }
    
    public float func_185485_f(final IBlockState state) {
        return this.func_149751_l(state) ? 1.0f : 0.2f;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, @Nonnull final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        for (final DecorStates decorState : DecorStates.values()) {
            decorState.tex = new ConnectedTexture("strange_glass_" + decorState.toString(), this.xuBlockState.defaultState.func_177226_a((IProperty)BlockIneffableGlass.decor, (Comparable)decorState), this);
        }
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, false, (IProperty<?>[])new IProperty[] { (IProperty)BlockIneffableGlass.decor });
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean func_149637_q(final IBlockState state) {
        return super.func_149637_q(state);
    }
    
    @Override
    public boolean func_149721_r(final IBlockState state) {
        return super.func_149721_r(state);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return super.isNormalCube(state, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ISolidWorldTexture getConnectedTexture(final IBlockState state, final EnumFacing side) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).tex;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).opacity;
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).light_level;
    }
    
    @Override
    public BlockRenderLayer renderLayer(final IBlockState state) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).layer;
    }
    
    @Override
    public void addCollisionBoxToListBase(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, final Entity entityIn) {
        if (!((DecorStates)state.func_177229_b((IProperty)BlockIneffableGlass.decor)).shouldAllowPassage(entityIn)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, Block.field_185505_j);
        }
    }
    
    @Override
    public boolean isDoubleSided(final IBlockState state) {
        return true;
    }
    
    @Override
    protected BoxModel createBaseModel() {
        return new BoxModel(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    static {
        decor = new PropertyEnumSimple<DecorStates>(DecorStates.class);
    }
    
    public enum DecorStates implements IItemStackMaker
    {
        normal {
            @Override
            public boolean shouldAllowPassage(final Entity entityIn) {
                return isNotSneakingPlayer(entityIn);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("glass_ineffable_normal", this.newStack(8), "ggg", "gmg", "ggg", 'g', "blockGlass", 'm', ItemIngredients.Type.MOON_STONE);
            }
        }, 
        reverse {
            @Override
            public boolean shouldAllowPassage(final Entity entityIn) {
                return !isNotSneakingPlayer(entityIn);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("glass_ineffable_reverse", this.newStack(1), BlockIneffableGlass$DecorStates$2.normal.newStack(), Blocks.field_150429_aA);
            }
        }, 
        clear {
            @Override
            public boolean shouldAllowPassage(final Entity entityIn) {
                return isNotSneakingPlayer(entityIn);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("glass_ineffable_clear", this.newStack(8), "ggg", "gmg", "ggg", 'g', BlockDecorativeGlass.DecorStates.glass, 'm', ItemIngredients.Type.MOON_STONE);
            }
        }, 
        dark {
            {
                this.layer = BlockRenderLayer.TRANSLUCENT;
                this.opacity = 255;
            }
            
            @Override
            public boolean shouldAllowPassage(final Entity entityIn) {
                return isNotSneakingPlayer(entityIn);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("glass_ineffable_dark", this.newStack(8), "ggg", "gmg", "ggg", 'g', BlockDecorativeGlass.DecorStates.darkglass, 'm', ItemIngredients.Type.MOON_STONE);
            }
        };
        
        public int opacity;
        @SideOnly(Side.CLIENT)
        public ISolidWorldTexture tex;
        public int light_level;
        BlockRenderLayer layer;
        
        private DecorStates() {
            this.light_level = 0;
            this.layer = BlockRenderLayer.CUTOUT;
        }
        
        private static boolean isNotSneakingPlayer(final Entity entityIn) {
            return entityIn != null && !entityIn.func_70093_af() && entityIn instanceof EntityPlayer;
        }
        
        @Override
        public ItemStack newStack(final int amount) {
            return XU2Entries.strangeGlass.newStack(amount, BlockIneffableGlass.decor, this);
        }
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
        
        public abstract boolean shouldAllowPassage(final Entity p0);
        
        public abstract void addRecipes();
    }
}
