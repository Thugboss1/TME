// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.entity.player.EntityPlayer;

public class XPUtil
{
    public static int takeXP(final EntityPlayer player, final int xp) {
        int total = getXPTotal(player);
        final int taken = Math.min(xp, total);
        total -= taken;
        setPlayersExpTo(player, total);
        return taken;
    }
    
    public static void giveXP(final EntityPlayer player, final int xp) {
        setPlayersExpTo(player, getXPTotal(player) + xp);
    }
    
    public static void setPlayersExpTo(final EntityPlayer player, final int total) {
        player.field_71068_ca = Math.max(getLevelFromXPValue(total), 0);
        player.field_71106_cc = Math.max(getCurrentFromXPValue(total), 0.0f);
    }
    
    public static int getXPTotal(final int xpLevel, final float current) {
        return (int)(getXPValueFromLevel(xpLevel) + getXPValueToNextLevel(xpLevel) * current);
    }
    
    public static int getXPTotal(final EntityPlayer player) {
        return (int)(getXPValueFromLevel(player.field_71068_ca) + getXPValueToNextLevel(player.field_71068_ca) * player.field_71106_cc);
    }
    
    public static int getLevelFromXPValue(final int value) {
        int level = 0;
        if (value >= getXPValueFromLevel(30)) {
            level = (int)(0.07142857142857142 * (Math.sqrt(56.0 * value - 32511.0) + 303.0));
        }
        else if (value >= getXPValueFromLevel(15)) {
            level = (int)(0.16666666666666666 * (Math.sqrt(24.0 * value - 5159.0) + 59.0));
        }
        else {
            level = (int)(value / 17.0);
        }
        return level;
    }
    
    public static float getCurrentFromXPValue(final int value) {
        if (value == 0) {
            return 0.0f;
        }
        final int level = getLevelFromXPValue(value);
        final float needed = (float)getXPValueFromLevel(level);
        final float next = (float)getXPValueToNextLevel(level);
        final float difference = value - needed;
        final float current = difference / next;
        return current;
    }
    
    public static int getXPValueFromLevel(final int xpLevel) {
        int val = 0;
        if (xpLevel >= 30) {
            val = (int)(3.5 * Math.pow(xpLevel, 2.0) - 151.5 * xpLevel + 2220.0);
        }
        else if (xpLevel >= 15) {
            val = (int)(1.5 * Math.pow(xpLevel, 2.0) - 29.5 * xpLevel + 360.0);
        }
        else {
            val = 17 * xpLevel;
        }
        return val;
    }
    
    public static int getXPValueToNextLevel(final int xpLevel) {
        int val = 0;
        if (xpLevel >= 30) {
            val = 7 * xpLevel - 148;
        }
        else if (xpLevel >= 15) {
            val = 3 * xpLevel - 28;
        }
        else {
            val = 17;
        }
        return val;
    }
}
