// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.item.EnumDyeColor;
import knightminer.ceramics.library.Config;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockStained extends BlockEnumBase<StainedColor>
{
    public static final PropertyEnum<StainedColor> COLOR;
    
    public BlockStained() {
        super(Material.field_151576_e, BlockStained.COLOR);
        this.func_149711_c(1.25f);
        this.func_149752_b(30.0f);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    static {
        COLOR = PropertyEnum.func_177709_a("color", (Class)StainedColor.class);
    }
    
    public enum StainedColor implements IStringSerializable, IEnumMeta
    {
        WHITE(16777215), 
        ORANGE(14188339), 
        MAGENTA(11685080), 
        LIGHT_BLUE(6724056), 
        YELLOW(15592704), 
        LIME(8375321), 
        PINK(15892389), 
        GRAY(5000268), 
        SILVER(10066329), 
        CYAN(5013401), 
        PURPLE(8339378), 
        BLUE(3361970), 
        BROWN(6704179), 
        GREEN(6717235), 
        RED(10040115), 
        BLACK(1644825);
        
        private int meta;
        private int color;
        
        private StainedColor(final int color) {
            this.meta = this.ordinal();
            this.color = color;
        }
        
        public int getColor() {
            return this.color;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public static StainedColor fromMeta(int meta) {
            if (meta < 0 || meta >= values().length) {
                meta = 0;
            }
            return values()[meta];
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.US);
        }
        
        public boolean shouldDisplay() {
            return Config.porcelainEnabled;
        }
        
        public EnumDyeColor asDyeColor() {
            return EnumDyeColor.func_176764_b(this.getMeta());
        }
    }
}
