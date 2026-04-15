// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.materials;

import slimeknights.tconstruct.library.client.CustomFontColor;
import slimeknights.tconstruct.library.Util;
import com.google.common.collect.Lists;
import java.util.List;
import slimeknights.tconstruct.library.materials.AbstractMaterialStats;

public class PlatesMaterialStats extends AbstractMaterialStats
{
    public static final String LOC_Durability = "stat.plates.durability.name";
    public static final String LOC_Modifier = "stat.plates.modifier.name";
    public static final String LOC_Toughness = "stat.plates.toughness.name";
    public static final String LOC_DurabilityDesc = "stat.plates.durability.desc";
    public static final String LOC_ModifierDesc = "stat.plates.modifier.desc";
    public static final String LOC_ToughnessDesc = "stat.plates.toughness.desc";
    public static final String COLOR_Durability;
    public static final String COLOR_Modifier;
    public static final String COLOR_Toughness;
    public final float durability;
    public final float modifier;
    public final float toughness;
    
    public PlatesMaterialStats(final float modifier, final float durability, final float toughness) {
        super(ArmorMaterialType.PLATES);
        this.durability = durability;
        this.modifier = modifier;
        this.toughness = toughness;
    }
    
    public List<String> getLocalizedInfo() {
        final List<String> info = Lists.newArrayList();
        info.add(formatModifier(this.modifier));
        info.add(formatDurability(this.durability));
        info.add(formatToughness(this.toughness));
        return info;
    }
    
    public List<String> getLocalizedDesc() {
        final List<String> info = Lists.newArrayList();
        info.add(Util.translate("stat.plates.modifier.desc", new Object[0]));
        info.add(Util.translate("stat.plates.durability.desc", new Object[0]));
        info.add(Util.translate("stat.plates.toughness.desc", new Object[0]));
        return info;
    }
    
    public static String formatToughness(final float toughness) {
        return formatNumber("stat.plates.toughness.name", PlatesMaterialStats.COLOR_Toughness, toughness);
    }
    
    public static String formatModifier(final float quality) {
        return formatNumber("stat.plates.modifier.name", PlatesMaterialStats.COLOR_Modifier, quality);
    }
    
    public static String formatDurability(final float durability) {
        return formatNumber("stat.plates.durability.name", PlatesMaterialStats.COLOR_Durability, durability);
    }
    
    static {
        COLOR_Durability = CoreMaterialStats.COLOR_Durability;
        COLOR_Modifier = CustomFontColor.encodeColor(185, 185, 90);
        COLOR_Toughness = CustomFontColor.encodeColor(120, 160, 205);
    }
}
