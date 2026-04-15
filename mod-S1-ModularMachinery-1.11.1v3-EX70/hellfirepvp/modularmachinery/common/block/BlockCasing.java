// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import net.minecraft.util.IStringSerializable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import java.util.List;
import java.util.LinkedList;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockCasing extends BlockMachineComponent implements BlockCustomName, BlockVariants
{
    private static final PropertyEnum<CasingType> CASING;
    
    public BlockCasing() {
        super(Material.field_151573_f);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149647_a(CommonProxy.creativeTabModularMachinery);
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (final CasingType type : CasingType.values()) {
            items.add((Object)new ItemStack((Block)this, 1, type.ordinal()));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((CasingType)state.func_177229_b((IProperty)BlockCasing.CASING)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCasing.CASING, (Comparable)CasingType.values()[MathHelper.func_76125_a(meta, 0, CasingType.values().length - 1)]);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCasing.CASING });
    }
    
    @Override
    public String getIdentifierForMeta(final int meta) {
        return CasingType.values()[MathHelper.func_76125_a(meta, 0, CasingType.values().length - 1)].func_176610_l();
    }
    
    @Override
    public Iterable<IBlockState> getValidStates() {
        final List<IBlockState> ret = new LinkedList<IBlockState>();
        for (final CasingType type : CasingType.values()) {
            ret.add(this.func_176223_P().func_177226_a((IProperty)BlockCasing.CASING, (Comparable)type));
        }
        return ret;
    }
    
    @Override
    public String getBlockStateName(final IBlockState state) {
        return ((CasingType)state.func_177229_b((IProperty)BlockCasing.CASING)).func_176610_l();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT;
    }
    
    static {
        CASING = PropertyEnum.func_177709_a("casing", (Class)CasingType.class);
    }
    
    public enum CasingType implements IStringSerializable
    {
        PLAIN, 
        VENT, 
        FIREBOX, 
        GEARBOX, 
        REINFORCED, 
        CIRCUITRY;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
}
