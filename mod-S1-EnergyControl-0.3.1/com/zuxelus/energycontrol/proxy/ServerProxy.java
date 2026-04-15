// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.proxy;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.io.File;
import com.zuxelus.energycontrol.ServerTickHandler;
import net.minecraftforge.common.MinecraftForge;

public class ServerProxy implements IProxy
{
    @Override
    public void registerSpecialRenderers() {
    }
    
    @Override
    public void registerEventHandlers() {
        MinecraftForge.EVENT_BUS.register((Object)ServerTickHandler.instance);
    }
    
    @Override
    public void importSound(final File configFolder) {
    }
    
    @Override
    public String getItemName(final ItemStack stack) {
        return stack.func_77973_b().func_77658_a();
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
}
