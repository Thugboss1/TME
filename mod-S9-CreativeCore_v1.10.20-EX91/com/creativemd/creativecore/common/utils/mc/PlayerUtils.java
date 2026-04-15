// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.GameType;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class PlayerUtils
{
    @SideOnly(Side.CLIENT)
    private static boolean isAdventureClient(final EntityPlayer player) {
        return Minecraft.func_71410_x().field_71442_b.func_178889_l() == GameType.ADVENTURE;
    }
    
    public static boolean isAdventure(final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K) {
            return isAdventureClient(player);
        }
        return ((EntityPlayerMP)player).field_71134_c.func_73081_b() == GameType.ADVENTURE;
    }
    
    @SideOnly(Side.CLIENT)
    private static GameType getGameTypeClient(final EntityPlayer player) {
        return Minecraft.func_71410_x().field_71442_b.func_178889_l();
    }
    
    public static GameType getGameType(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            return ((EntityPlayerMP)player).field_71134_c.func_73081_b();
        }
        return getGameTypeClient(player);
    }
}
