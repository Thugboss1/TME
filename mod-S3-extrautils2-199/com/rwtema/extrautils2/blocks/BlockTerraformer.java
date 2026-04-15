// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileTerraformer;
import com.rwtema.extrautils2.tile.TileTerraformerClimograph;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.tile.XUTile;
import java.util.function.Supplier;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import java.util.Locale;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockTerraformer extends XUBlockStatic
{
    public static final PropertyEnumSimple<Type> TYPE;
    public static final List<Pair<Type, Type>> OPPOSITES;
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addDropProperties((IProperty)BlockTerraformer.TYPE).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final Type value = (Type)state.func_177229_b((IProperty)BlockTerraformer.TYPE);
        BoxModel model = null;
        switch (value) {
            case ANTENNA: {
                model = new BoxModel();
                model.addBoxI(2, 0, 2, 14, 1, 14, "terraformer/antenna_base");
                model.addBoxI(7, 1, 7, 9, 6, 9, "terraformer/antenna_side");
                model.addBoxI(4, 6, 6, 12, 10, 10, "terraformer/antenna_top");
                model.addBoxI(6, 6, 4, 10, 10, 12, "terraformer/antenna_top");
                for (int i = 0; i < 4; ++i) {
                    model.addBoxI(0, 5, 6, 4, 16, 10, "terraformer/antenna_side").setTextureSides(EnumFacing.UP, "terraformer/antenna_top", EnumFacing.DOWN, "terraformer/antenna_top").rotateY(i);
                }
                break;
            }
            case CLIMOGRAPH_BASE: {
                model = BoxModel.newStandardBlock("terraformer/terraformer_side").setTextures(EnumFacing.DOWN, "terraformer/terraformer_base");
                break;
            }
            default: {
                model = BoxModel.newStandardBlock("terraformer/" + value.name().toLowerCase(Locale.ENGLISH));
                model.setTextures(EnumFacing.UP, "terraformer/terraformer_side", EnumFacing.DOWN, "terraformer/terraformer_base");
                break;
            }
        }
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockTerraformer.TYPE)).te != null;
    }
    
    @Nullable
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        final Supplier<? extends XUTile> te = ((Type)state.func_177229_b((IProperty)BlockTerraformer.TYPE)).te;
        return (te != null) ? ((TileEntity)te.get()) : null;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final Type type = (Type)this.xuBlockState.getStateFromItemStack(stack).func_177229_b((IProperty)BlockTerraformer.TYPE);
        if (type != Type.CONTROLLER && type != Type.ANTENNA && type != Type.CLIMOGRAPH_BASE) {
            tooltip.add(Lang.translate("Climograph"));
        }
    }
    
    static {
        TYPE = new PropertyEnumSimple<Type>(Type.class);
        final ImmutableList.Builder<Pair<Type, Type>> builder = (ImmutableList.Builder<Pair<Type, Type>>)ImmutableList.builder();
        builder.add((Object)Pair.of((Object)Type.HEATER, (Object)Type.COOLER));
        builder.add((Object)Pair.of((Object)Type.HUMIDIFIER, (Object)Type.DEHUMIDIFIER));
        builder.add((Object)Pair.of((Object)Type.MAGIC_ABSORBTION, (Object)Type.MAGIC_INFUSER));
        OPPOSITES = (List)builder.build();
    }
    
    public enum Type
    {
        CONTROLLER((Supplier<? extends XUTile>)TileTerraformer::new, new int[0]), 
        ANTENNA((int[])null), 
        HUMIDIFIER(new int[] { -16674305, -15829505, -15048961 }), 
        DEHUMIDIFIER(new int[] { -1571, -2888, -5514 }), 
        HEATER(new int[] { -11776, -26368, -38400 }), 
        COOLER(new int[] { -4336395, -7427371, -12820322 }), 
        DEHOSTILIFIER(new int[] { -3542029, -5846326, -8545895, -9599354, -131160 }), 
        MAGIC_ABSORBTION(new int[] { -3473201, 14549162, -393098 }), 
        MAGIC_INFUSER(new int[] { -589601, -2096919, -5111553 }), 
        CLIMOGRAPH_BASE((int[])null);
        
        @Nullable
        public final Supplier<? extends XUTile> te;
        public final int[] colors;
        
        private Type(final int[] colors) {
            this(TileTerraformerClimograph::new, colors);
        }
        
        private Type(final Supplier<? extends XUTile> te, final int[] colors) {
            this.te = te;
            this.colors = colors;
        }
    }
}
