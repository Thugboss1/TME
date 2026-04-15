// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.IStringSerializable;

public abstract class BlockMetaVariants<T extends Enum<T> & IStringSerializable> extends BlockMod
{
    public static Class temporaryVariantsEnum;
    public static PropertyEnum temporaryVariantProp;
    public final Class<T> variantsEnum;
    public final PropertyEnum<T> variantProp;
    
    public BlockMetaVariants(final String name, final Material materialIn, final Class<T> variantsEnum) {
        super(name, materialIn, asVariantArray(variantsEnum));
        this.variantsEnum = variantsEnum;
        this.variantProp = (PropertyEnum<T>)BlockMetaVariants.temporaryVariantProp;
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.variantProp, (Comparable)variantsEnum.getEnumConstants()[0]));
        this.func_149663_c(name);
    }
    
    @Override
    public boolean registerInConstruction() {
        return false;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockMetaVariants.temporaryVariantProp });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Enum)state.func_177229_b((IProperty)((this.variantProp == null) ? BlockMetaVariants.temporaryVariantProp : this.variantProp))).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= this.variantsEnum.getEnumConstants().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)this.variantProp, (Comparable)this.variantsEnum.getEnumConstants()[meta]);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    @Override
    public Class<T> getVariantEnum() {
        return this.variantsEnum;
    }
    
    @Override
    public IProperty getVariantProp() {
        return (IProperty)this.variantProp;
    }
    
    public static String[] asVariantArray(final Class e) {
        BlockMetaVariants.temporaryVariantsEnum = e;
        BlockMetaVariants.temporaryVariantProp = PropertyEnum.func_177709_a("variant", e);
        final Enum[] values = e.getEnumConstants();
        final String[] variants = new String[values.length];
        for (int i = 0; i < values.length; ++i) {
            variants[i] = values[i].name().toLowerCase(Locale.ENGLISH);
        }
        return variants;
    }
    
    public interface EnumBase extends IStringSerializable
    {
        @Nonnull
        default String func_176610_l() {
            return ((Enum)this).name().toLowerCase(Locale.ENGLISH);
        }
    }
}
