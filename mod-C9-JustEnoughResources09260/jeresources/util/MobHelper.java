// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.EntityLiving;
import jeresources.entry.MobEntry;

public class MobHelper
{
    public static int getExpDrop(final MobEntry entry) {
        if (entry.getEntity() instanceof EntityLiving) {
            return ((EntityLiving)entry.getEntity()).field_70728_aV;
        }
        return 0;
    }
    
    public static String getExpandedName(final MobEntry entry) {
        String raw = entry.getEntity().func_70005_c_();
        if (entry.getEntity() instanceof EntitySheep) {
            raw = ((EntitySheep)entry.getEntity()).func_175509_cj().func_176610_l().replace("_", " ") + " " + raw;
        }
        final StringBuilder sb = new StringBuilder();
        for (final String s : raw.split(" ")) {
            sb.append(s.substring(0, 1).toUpperCase()).append(s.substring(1).toLowerCase()).append(" ");
        }
        return sb.toString().trim();
    }
}
