// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import knightminer.ceramics.library.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockBarrelUnfired extends BlockBarrelBase
{
    public static PropertyEnum<UnfiredType> TYPE;
    
    public BlockBarrelUnfired() {
        super(Material.field_151571_B);
        this.func_149711_c(0.6f);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_149672_a(SoundType.field_185849_b);
        this.setHarvestLevel("shovel", -1);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockBarrelUnfired.EXTENSION, (Comparable)Boolean.FALSE));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBarrelUnfired.EXTENSION, (IProperty)BlockBarrelUnfired.TYPE });
    }
    
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBarrelUnfired.EXTENSION, (Comparable)((meta & 0x1) == 0x1)).func_177226_a((IProperty)BlockBarrelUnfired.TYPE, (Comparable)UnfiredType.fromMeta(meta >> 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = 0;
        if (state.func_177229_b((IProperty)BlockBarrelUnfired.EXTENSION)) {
            meta = 1;
        }
        meta |= ((UnfiredType)state.func_177229_b((IProperty)BlockBarrelUnfired.TYPE)).getMeta() << 1;
        return meta;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.barrelEnabled) {
            list.add((Object)new ItemStack((Block)this, 1, 0));
            list.add((Object)new ItemStack((Block)this, 1, 1));
            if (Config.porcelainEnabled) {
                list.add((Object)new ItemStack((Block)this, 1, 2));
                list.add((Object)new ItemStack((Block)this, 1, 3));
            }
        }
    }
    
    static {
        BlockBarrelUnfired.TYPE = (PropertyEnum<UnfiredType>)PropertyEnum.func_177709_a("type", (Class)UnfiredType.class);
    }
    
    public enum UnfiredType implements IStringSerializable
    {
        CLAY, 
        PORCELAIN;
        
        private int meta;
        
        private UnfiredType() {
            this.meta = this.ordinal();
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public static UnfiredType fromMeta(int meta) {
            if (meta < 0 || meta >= values().length) {
                meta = 0;
            }
            return values()[meta];
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.US);
        }
    }
}
