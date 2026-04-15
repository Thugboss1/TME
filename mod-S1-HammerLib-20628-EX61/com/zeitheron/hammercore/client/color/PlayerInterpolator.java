// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.color;

import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public class PlayerInterpolator
{
    public static int getRendered(final EntityPlayer player, final NBTTagCompound data) {
        if (data == null) {
            return 65280;
        }
        final long ctime = player.field_70170_p.func_82737_E();
        final int old = data.func_74762_e("Old");
        final int nev = data.func_74762_e("New");
        final long stime = data.func_74763_f("TimeStart");
        final int time = data.func_74762_e("Time");
        final long ttime = stime + time;
        return (time == 0) ? nev : ((ctime > ttime) ? nev : ((ctime < stime) ? old : ColorHelper.interpolate(old, nev, 1.0f - (float)((ttime - ctime) / (double)time))));
    }
    
    public static NBTTagCompound targetTo(final NBTTagCompound data, final EntityPlayer player, final int targetColor, final int time) {
        final NBTTagCompound nbt = new NBTTagCompound();
        final int currentColor = getRendered(player, data);
        nbt.func_74768_a("Old", currentColor);
        nbt.func_74768_a("New", targetColor);
        nbt.func_74768_a("Time", time);
        nbt.func_74772_a("TimeStart", player.field_70170_p.func_82737_E());
        return nbt;
    }
}
