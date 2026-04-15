// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import net.minecraft.entity.player.EntityPlayer;

public class ExperienceHelper
{
    public static int getPlayerXP(final EntityPlayer player) {
        return (int)(getExperienceForLevel(player.field_71068_ca) + player.field_71106_cc * player.func_71050_bK());
    }
    
    public static void drainPlayerXP(final EntityPlayer player, final int amount) {
        addPlayerXP(player, -amount);
    }
    
    public static void addPlayerXP(final EntityPlayer player, final int amount) {
        final int experience = getPlayerXP(player) + amount;
        player.field_71067_cb = experience;
        player.field_71068_ca = getLevelForExperience(experience);
        final int expForLevel = getExperienceForLevel(player.field_71068_ca);
        player.field_71106_cc = (experience - expForLevel) / (float)player.func_71050_bK();
    }
    
    public static int getExperienceForLevel(final int level) {
        if (level == 0) {
            return 0;
        }
        if (level > 0 && level < 17) {
            return level * level + 6 * level;
        }
        if (level > 16 && level < 32) {
            return (int)(2.5 * level * level - 40.5 * level + 360.0);
        }
        return (int)(4.5 * level * level - 162.5 * level + 2220.0);
    }
    
    public static int getLevelForExperience(final int experience) {
        int i;
        for (i = 0; getExperienceForLevel(i) <= experience; ++i) {}
        return i - 1;
    }
}
