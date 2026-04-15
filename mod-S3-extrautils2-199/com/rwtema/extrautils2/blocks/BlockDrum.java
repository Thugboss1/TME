// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fluids.Fluid;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxSingleQuad;
import com.rwtema.extrautils2.backend.model.UV;
import com.rwtema.extrautils2.backend.model.BoxModel;
import java.util.Random;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.fluids.FluidColors;
import com.rwtema.extrautils2.tile.TileDrum;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockDrum extends XUBlockStatic
{
    public static final PropertyEnumSimple<Capacity> PROPERTY_CAPACITY;
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
        for (int i = 0; i < this.xuBlockState.dropmeta2state.length; ++i) {
            final ItemStack emptyStack = new ItemStack(itemIn, 1, i);
            list.add(emptyStack);
        }
    }
    
    @Override
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    @Override
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return super.func_180641_l(blockState, worldIn, pos);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
        itemColors.func_186731_a((stack, tintIndex) -> {
            final FluidStack fluidStack = TileDrum.getFluidFromItemStack(stack);
            return FluidColors.getColor(fluidStack);
        }, new Block[] { this });
        blockColors.func_186722_a((IBlockColor)new IBlockColor() {
            public int func_186720_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                if (tintIndex != 0 && world != null && pos != null) {
                    final TileEntity te = world.func_175625_s(pos);
                    if (te instanceof TileDrum) {
                        final FluidStack fluid = ((TileDrum)te).tanks.getFluid();
                        return FluidColors.getColor(fluid);
                    }
                }
                return -1;
            }
        }, new Block[] { this });
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addDropProperties((IProperty)BlockDrum.PROPERTY_CAPACITY).build();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return ((Capacity)state.func_177229_b((IProperty)BlockDrum.PROPERTY_CAPACITY)).createTile();
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileDrum) {
            return (List<ItemStack>)ImmutableList.of((Object)((TileDrum)tile).createDropStack());
        }
        return super.getDrops(world, pos, state, fortune);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!worldIn.field_72995_K) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te instanceof TileDrum) {
                ((TileDrum)te).ticked();
            }
        }
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final Capacity capacity = (Capacity)state.func_177229_b((IProperty)BlockDrum.PROPERTY_CAPACITY);
        final BoxModel model = new BoxModel();
        final int n = 8;
        final float[] t = new float[8];
        final float[] x = new float[8];
        final float[] z = new float[8];
        for (int i = 0; i < 8; ++i) {
            final double angle1 = (0.5 + i) / 8.0 * 2.0 * 3.141592653589793;
            x[i] = 0.5f + capacity.getWidth() * (float)Math.cos(angle1);
            z[i] = 0.5f + capacity.getWidth() * (float)Math.sin(angle1);
            t[i] = i / 8.0f * 2.0f % 1.0f;
        }
        for (int i = 0; i < 8; ++i) {
            final int j = (i + 1) % 8;
            final float u1 = t[i];
            float u2 = t[j];
            if (u2 < 1.0E-10) {
                u2 = 1.0f;
            }
            model.add(new BoxSingleQuad(new UV[] { new UV(x[i], 0.0f, z[i], u1, 0.0f), new UV(x[i], 1.0f, z[i], u1, 1.0f), new UV(x[j], 1.0f, z[j], u2, 1.0f), new UV(x[j], 0.0f, z[j], u2, 0.0f) }).setTexture("drum_center_colored").setLayer(BlockRenderLayer.CUTOUT).setTint(1));
            model.add(new BoxSingleQuad(new UV[] { new UV(x[i], 0.0f, z[i], u1, 0.0f), new UV(x[i], 1.0f, z[i], u1, 1.0f), new UV(x[j], 1.0f, z[j], u2, 1.0f), new UV(x[j], 0.0f, z[j], u2, 0.0f) }).setTexture(capacity.texture_side));
        }
        final int[][] array;
        final int[][] vs = array = new int[][] { { 0, 1, 2, 3 }, { 4, 5, 6, 7 }, { 0, 3, 4, 7 } };
        for (final int[] v : array) {
            UV[] vals = new UV[4];
            for (int k = 0; k < 4; ++k) {
                final int l = v[k];
                vals[k] = new UV(x[l], 0.0625f, z[l], x[l], z[l]);
            }
            model.add(new BoxSingleQuad(vals).setTexture(capacity.texture_top));
            vals = new UV[4];
            for (int k = 0; k < 4; ++k) {
                final int l = v[3 - k];
                vals[k] = new UV(x[l], 0.9375f, z[l], x[l], z[l]);
            }
            model.add(new BoxSingleQuad(vals).setTexture(capacity.texture_top));
        }
        model.overrideBounds = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        return model;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final FluidStack fluidStack = TileDrum.getFluidFromItemStack(stack);
        if (fluidStack != null) {
            final Fluid fluid = fluidStack.getFluid();
            String unlocalizedName;
            if (fluid == FluidRegistry.WATER) {
                unlocalizedName = "tile.water.name";
            }
            else if (fluid == FluidRegistry.LAVA) {
                unlocalizedName = "tile.lava.name";
            }
            else {
                unlocalizedName = fluid.getUnlocalizedName(fluidStack);
            }
            final int capacity = ((Capacity)this.xuBlockState.getStateFromDropMeta(stack.func_77960_j()).func_177229_b((IProperty)BlockDrum.PROPERTY_CAPACITY)).capacity;
            tooltip.add(Lang.translateArgs("Drum: %s (%s / %s)", I18n.func_74838_a(unlocalizedName), StringHelper.format(fluidStack.amount), StringHelper.format(capacity)));
        }
    }
    
    static {
        PROPERTY_CAPACITY = new PropertyEnumSimple<Capacity>(Capacity.class);
    }
    
    public enum Capacity
    {
        DRUM_16("stone", ExtraUtils2.config.getInt("Tank16", "tank_size", 16000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank16")) {
            @Override
            public TileDrum createTile() {
                return new TileDrum.Tank16();
            }
        }, 
        DRUM_256("iron", ExtraUtils2.config.getInt("Tank256", "tank_size", 256000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank256")) {
            @Override
            public TileDrum createTile() {
                return new TileDrum.Tank256();
            }
        }, 
        DRUM_4096("highcapacity", ExtraUtils2.config.getInt("Tank4096", "tank_size", 1024000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank4096")) {
            @Override
            public float getWidth() {
                return 0.4f;
            }
            
            @Override
            public TileDrum createTile() {
                return new TileDrum.Tank4096();
            }
        }, 
        DRUM_65536("insane", ExtraUtils2.config.getInt("Tank65536", "tank_size", 4096000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank65536")) {
            @Override
            public TileDrum createTile() {
                return new TileDrum.Tank65536();
            }
            
            @Override
            public float getWidth() {
                return 0.484375f;
            }
        }, 
        DRUM_CREATIVE("creative", 10000) {
            @Override
            public TileDrum createTile() {
                return new TileDrum.TankInf();
            }
        };
        
        public final String texture;
        public final String texture_side;
        public final String texture_top;
        public final int capacity;
        
        private Capacity(final String texture, final int capacity) {
            this.texture = texture;
            this.capacity = capacity;
            this.texture_side = "drum_center_stripe_" + texture;
            this.texture_top = "drum_top_" + texture;
        }
        
        public abstract TileDrum createTile();
        
        public float getWidth() {
            return 0.4f;
        }
    }
}
