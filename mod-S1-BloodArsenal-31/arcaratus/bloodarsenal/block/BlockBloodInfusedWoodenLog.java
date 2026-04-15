// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.properties.PropertyEnum;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockLog;

public class BlockBloodInfusedWoodenLog extends BlockLog implements IVariantProvider, IBABlock
{
    public static final PropertyEnum<EnumType> VARIANT;
    
    public BlockBloodInfusedWoodenLog(final String name) {
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(3.0f);
        this.func_149752_b(6.0f);
        this.setHarvestLevel("axe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBloodInfusedWoodenLog.VARIANT, (Comparable)EnumType.BLOOD_INFUSED).func_177226_a((IProperty)BlockBloodInfusedWoodenLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBloodInfusedWoodenLog.field_176299_a, (Comparable)BlockLog.EnumAxis.values()[meta >> 2]).func_177226_a((IProperty)BlockBloodInfusedWoodenLog.VARIANT, (Comparable)EnumType.BLOOD_INFUSED);
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        i |= ((EnumType)state.func_177229_b((IProperty)BlockBloodInfusedWoodenLog.VARIANT)).getMetadata();
        switch ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockBloodInfusedWoodenLog.field_176299_a)) {
            case X: {
                i |= 0x4;
                break;
            }
            case Z: {
                i |= 0x8;
                break;
            }
            case NONE: {
                i |= 0xC;
                break;
            }
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBloodInfusedWoodenLog.VARIANT, (IProperty)BlockBloodInfusedWoodenLog.field_176299_a });
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176203_a(meta).func_177226_a((IProperty)BlockBloodInfusedWoodenLog.field_176299_a, (Comparable)BlockLog.EnumAxis.func_176870_a(facing.func_176740_k()));
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((EnumType)state.func_177229_b((IProperty)BlockBloodInfusedWoodenLog.VARIANT)).getMetadata();
    }
    
    public boolean canSustainLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    static {
        VARIANT = PropertyEnum.func_177708_a("variant", (Class)EnumType.class, apply -> true);
    }
    
    public enum EnumType implements IStringSerializable
    {
        BLOOD_INFUSED(0, "blood_infused", MapColor.field_151645_D);
        
        private static final EnumType[] META_LOOKUP;
        private final int meta;
        private final String name;
        private final MapColor mapColor;
        
        private EnumType(final int metaIn, final String nameIn, final MapColor mapColorIn) {
            this.meta = metaIn;
            this.name = nameIn;
            this.mapColor = mapColorIn;
        }
        
        public int getMetadata() {
            return this.meta;
        }
        
        public MapColor getMapColor() {
            return this.mapColor;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public static EnumType byMetadata(int meta) {
            if (meta < 0 || meta >= EnumType.META_LOOKUP.length) {
                meta = 0;
            }
            return EnumType.META_LOOKUP[meta];
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        static {
            META_LOOKUP = new EnumType[values().length];
            for (final EnumType type : values()) {
                EnumType.META_LOOKUP[type.getMetadata()] = type;
            }
        }
    }
}
