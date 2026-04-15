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

public class BlockClayWall extends BlockEnumWallBase<ClayWallType>
{
    public static final PropertyEnum<ClayWallType> TYPE;
    
    public BlockClayWall() {
        super(Material.field_151576_e, BlockClayWall.TYPE);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(1.25f);
        this.func_149752_b(30.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)ClayWallType.class);
    }
    
    public enum ClayWallType implements IStringSerializable, BlockEnumBase.IEnumMeta
    {
        BRICKS, 
        PORCELAIN_BRICKS, 
        DARK_BRICKS, 
        MARINE_BRICKS, 
        GOLDEN_BRICKS, 
        DRAGON_BRICKS, 
        LAVA_BRICKS, 
        RAINBOW_BRICKS, 
        MONOCHROME_BRICKS;
        
        private int meta;
        
        private ClayWallType() {
            this.meta = this.ordinal();
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public boolean shouldDisplay() {
            switch (this) {
                case BRICKS: {
                    return Config.brickWallEnabled;
                }
                case PORCELAIN_BRICKS: {
                    return Config.porcelainEnabled;
                }
                case RAINBOW_BRICKS: {
                    return Config.rainbowClayEnabled;
                }
                default: {
                    return Config.fancyBricksEnabled;
                }
            }
        }
        
        public static ClayWallType fromMeta(int meta) {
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
