// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.materials;

import slimeknights.tconstruct.library.Util;
import com.google.common.collect.ImmutableList;
import java.util.List;
import slimeknights.tconstruct.library.materials.AbstractMaterialStats;

public class TrimMaterialStats extends AbstractMaterialStats
{
    public static final String LOC_Durability = "stat.trim.durability.name";
    public static final String LOC_DurabilityDesc = "stat.trim.durability.desc";
    public static final String COLOR_Durability;
    public final float extraDurability;
    
    public TrimMaterialStats(final float extraDurability) {
        super(ArmorMaterialType.TRIM);
        this.extraDurability = extraDurability;
    }
    
    public List<String> getLocalizedInfo() {
        return (List<String>)ImmutableList.of((Object)formatDurability(this.extraDurability));
    }
    
    public List<String> getLocalizedDesc() {
        return (List<String>)ImmutableList.of((Object)Util.translate("stat.trim.durability.desc", new Object[0]));
    }
    
    public static String formatDurability(final float durability) {
        return formatNumber("stat.trim.durability.name", TrimMaterialStats.COLOR_Durability, durability);
    }
    
    static {
        COLOR_Durability = CoreMaterialStats.COLOR_Durability;
    }
}
