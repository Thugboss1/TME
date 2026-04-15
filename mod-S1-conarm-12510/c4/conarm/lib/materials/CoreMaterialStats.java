// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.materials;

import slimeknights.tconstruct.library.client.CustomFontColor;
import slimeknights.tconstruct.library.Util;
import com.google.common.collect.Lists;
import java.util.List;
import slimeknights.tconstruct.library.materials.AbstractMaterialStats;

public class CoreMaterialStats extends AbstractMaterialStats
{
    public static final String LOC_Durability = "stat.core.durability.name";
    public static final String LOC_Defense = "stat.core.defense.name";
    public static final String LOC_DurabilityDesc = "stat.core.durability.desc";
    public static final String LOC_DefenseDesc = "stat.core.defense.desc";
    public static final String COLOR_Durability;
    public static final String COLOR_Defense;
    public final float durability;
    public final float defense;
    
    public CoreMaterialStats(final float durability, final float defense) {
        super(ArmorMaterialType.CORE);
        this.durability = durability;
        this.defense = defense;
    }
    
    public List<String> getLocalizedInfo() {
        final List<String> info = Lists.newArrayList();
        info.add(formatDurability(this.durability));
        info.add(formatDefense(this.defense));
        return info;
    }
    
    public static String formatDurability(final float durability) {
        return formatNumber("stat.core.durability.name", CoreMaterialStats.COLOR_Durability, durability);
    }
    
    public static String formatDefense(final float defense) {
        return formatNumber("stat.core.defense.name", CoreMaterialStats.COLOR_Defense, defense);
    }
    
    public List<String> getLocalizedDesc() {
        final List<String> info = Lists.newArrayList();
        info.add(Util.translate("stat.core.durability.desc", new Object[0]));
        info.add(Util.translate("stat.core.defense.desc", new Object[0]));
        return info;
    }
    
    static {
        COLOR_Durability = CustomFontColor.valueToColorCode(1.0f);
        COLOR_Defense = CustomFontColor.encodeColor(215, 100, 100);
    }
}
