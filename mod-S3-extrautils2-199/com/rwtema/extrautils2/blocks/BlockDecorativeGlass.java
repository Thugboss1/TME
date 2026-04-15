// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileResonator;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.textures.ISolidWorldTexture;
import net.minecraft.util.EnumFacing;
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
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockConnectedTextureBase;

public class BlockDecorativeGlass extends XUBlockConnectedTextureBase
{
    public static final PropertyEnumSimple<DecorStates> decor;
    
    public BlockDecorativeGlass() {
        super(Material.field_151592_s);
    }
    
    public boolean func_149751_l(final IBlockState state) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).opacity == 0;
    }
    
    public float func_185485_f(final IBlockState state) {
        return this.func_149751_l(state) ? 1.0f : 0.2f;
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, @Nonnull final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        for (final DecorStates decorState : DecorStates.values()) {
            decorState.tex = new ConnectedTexture(decorState.toString(), this.xuBlockState.defaultState.func_177226_a((IProperty)BlockDecorativeGlass.decor, (Comparable)decorState), this);
        }
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, false, (IProperty<?>[])new IProperty[] { (IProperty)BlockDecorativeGlass.decor });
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
    
    @SideOnly(Side.CLIENT)
    @Override
    public ISolidWorldTexture getConnectedTexture(final IBlockState state, final EnumFacing side) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).tex;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).opacity;
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).light_level;
    }
    
    @Override
    public BlockRenderLayer renderLayer(final IBlockState state) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).layer;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177230_c() == this && ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).redstone_level > 0;
    }
    
    public int func_180656_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        if (state == null) {
            if (worldIn instanceof World && !((World)worldIn).func_175667_e(pos)) {
                return 0;
            }
            state = worldIn.func_180495_p(pos);
        }
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeGlass.decor)).redstone_level;
    }
    
    static {
        decor = new PropertyEnumSimple<DecorStates>(DecorStates.class);
    }
    
    public enum DecorStates implements IItemStackMaker
    {
        glass {
            @Override
            public void addRecipes() {
                FurnaceRecipes.func_77602_a().func_151394_a(BlockDecorativeSolid.DecorStates.sandy_glass.newStack(1), this.newStack(1), 0.0f);
            }
        }, 
        glass_border {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("glass_border", this.newStack(4), "SS", "SS", 'S', BlockDecorativeGlass$DecorStates$2.glass.newStack(1));
            }
        }, 
        glass_diamonds {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("glass_diamonds", this.newStack(4), "SS", "SS", 'S', BlockDecorativeGlass$DecorStates$3.glass_border.newStack(1));
            }
        }, 
        darkglass {
            {
                this.layer = BlockRenderLayer.TRANSLUCENT;
                this.opacity = 255;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("glass_dark", this.newStack(2), BlockDecorativeGlass$DecorStates$4.glass.newStack(1), "dyeBlack", BlockDecorativeGlass$DecorStates$4.glass.newStack(1));
            }
        }, 
        glass_glowstone {
            {
                this.layer = BlockRenderLayer.TRANSLUCENT;
                this.light_level = 15;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("glass_glowstone", this.newStack(2), BlockDecorativeGlass$DecorStates$5.glass.newStack(1), "dustGlowstone", BlockDecorativeGlass$DecorStates$5.glass.newStack(1));
            }
        }, 
        glass_redstone {
            {
                this.redstone_level = 15;
            }
            
            @Override
            public void addRecipes() {
                if (XU2Entries.resonator.isActive()) {
                    TileResonator.register(BlockDecorativeGlass$DecorStates$6.glass.newStack(1), this.newStack(1), 100);
                }
                else {
                    CraftingHelper.addShapeless("glass_redstone", this.newStack(2), BlockDecorativeGlass$DecorStates$6.glass.newStack(1), "dustRedstone", BlockDecorativeGlass$DecorStates$6.glass.newStack(1));
                }
            }
        };
        
        @SideOnly(Side.CLIENT)
        public ISolidWorldTexture tex;
        int opacity;
        int light_level;
        int redstone_level;
        BlockRenderLayer layer;
        
        private DecorStates() {
            this.opacity = 0;
            this.light_level = 0;
            this.redstone_level = 0;
            this.layer = BlockRenderLayer.CUTOUT;
        }
        
        public abstract void addRecipes();
        
        @Override
        public ItemStack newStack(final int amount) {
            return XU2Entries.decorativeGlass.newStack(amount, BlockDecorativeGlass.decor, this);
        }
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
    }
}
