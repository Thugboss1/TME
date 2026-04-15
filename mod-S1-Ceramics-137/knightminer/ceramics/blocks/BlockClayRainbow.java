// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import java.util.Locale;
import knightminer.ceramics.library.Config;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockClayRainbow extends BlockEnumBase<RainbowStart>
{
    public static final PropertyEnum<RainbowStart> START;
    
    public BlockClayRainbow() {
        super(Material.field_151576_e, BlockClayRainbow.START);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(1.25f);
        this.func_149752_b(30.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    static {
        START = PropertyEnum.func_177709_a("start", (Class)RainbowStart.class);
    }
    
    public enum RainbowStart implements IStringSerializable, IEnumMeta
    {
        RED, 
        ORANGE, 
        YELLOW, 
        GREEN, 
        CYAN, 
        BLUE, 
        PURPLE, 
        MAGENTA;
        
        private int meta;
        
        private RainbowStart() {
            this.meta = this.ordinal();
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public boolean shouldDisplay() {
            return Config.rainbowClayEnabled;
        }
        
        public static RainbowStart fromMeta(int meta) {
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
