// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import java.util.Locale;
import knightminer.ceramics.library.Config;
import net.minecraft.util.IStringSerializable;
import knightminer.ceramics.items.ItemClayUnfired;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockClaySoft extends BlockEnumBase<ClayTypeSoft>
{
    public static final PropertyEnum<ClayTypeSoft> TYPE;
    
    public BlockClaySoft() {
        super(Material.field_151571_B, BlockClaySoft.TYPE);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_149711_c(0.6f);
        this.func_149752_b(3.0f);
        this.func_149672_a(SoundType.field_185849_b);
        this.setHarvestLevel("shovel", -1);
    }
    
    @Nullable
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Ceramics.clayUnfired;
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return ItemClayUnfired.UnfiredType.PORCELAIN.getMeta();
    }
    
    public int func_149745_a(final Random random) {
        return 4;
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)ClayTypeSoft.class);
    }
    
    public enum ClayTypeSoft implements IStringSerializable, IEnumMeta
    {
        PORCELAIN;
        
        private int meta;
        
        private ClayTypeSoft() {
            this.meta = this.ordinal();
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public static ClayTypeSoft fromMeta(int meta) {
            if (meta < 0 || meta >= values().length) {
                meta = 0;
            }
            return values()[meta];
        }
        
        public boolean shouldDisplay() {
            return Config.porcelainEnabled;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.US);
        }
    }
}
