// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public class PlayerStatHandler
{
    private static final String TAG_RAINBOWCURSOR = "rainbowcursor";
    
    public static NBTTagCompound getPlayerPersistentNBT(final EntityPlayer player) {
        final NBTTagCompound nbt = player.getEntityData().func_74775_l("PlayerPersisted");
        if (!nbt.func_74764_b("extrabotany_data")) {
            nbt.func_74782_a("extrabotany_data", (NBTBase)new NBTTagCompound());
            ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74768_a("greenhatTicks", 0);
            ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74768_a("greenhats", 0);
            player.getEntityData().func_74782_a("PlayerPersisted", (NBTBase)nbt);
        }
        return nbt;
    }
    
    public static int getGreenHats(final EntityPlayer player) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        if (nbt.func_74764_b("extrabotany_data")) {
            return ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74762_e("greenhats");
        }
        return 0;
    }
    
    public static int getGreenHatTicks(final EntityPlayer player) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        if (nbt.func_74764_b("extrabotany_data")) {
            return ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74762_e("greenhatTicks");
        }
        return 0;
    }
    
    public static void setGreenHats(final EntityPlayer player, final int d) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        if (nbt.func_74764_b("extrabotany_data")) {
            ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74768_a("greenhats", d);
        }
    }
    
    public static void setGreenHatTicks(final EntityPlayer player, final int d) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        if (nbt.func_74764_b("extrabotany_data")) {
            ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74768_a("greenhatTicks", d);
        }
    }
    
    public static boolean getCursor(final EntityPlayer player) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        return nbt.func_74764_b("extrabotany_data") && ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74767_n("rainbowcursor");
    }
    
    public static void setCursor(final EntityPlayer player, final boolean b) {
        final NBTTagCompound nbt = getPlayerPersistentNBT(player);
        if (nbt.func_74764_b("extrabotany_data")) {
            ((NBTTagCompound)nbt.func_74781_a("extrabotany_data")).func_74757_a("rainbowcursor", b);
        }
    }
}
