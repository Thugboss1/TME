// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.verdantartifice.thaumicwonders.common.init.InitAspects;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.verdantartifice.thaumicwonders.common.misc.BehaviorDispensePrimalArrow;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.block.BlockDispenser;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.init.InitResearch;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IProxyTW, IGuiHandler
{
    private ProxyGUI proxyGUI;
    
    public CommonProxy() {
        this.proxyGUI = new ProxyGUI();
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        PacketHandler.registerMessages();
        InitResearch.initResearch();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThaumicWonders.INSTANCE, (IGuiHandler)this);
        BlockDispenser.field_149943_a.func_82595_a((Object)ItemsTW.PRIMAL_ARROW, (Object)new BehaviorDispensePrimalArrow());
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        InitAspects.initAspects();
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return this.proxyGUI.getServerGuiElement(ID, player, world, x, y, z);
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return this.proxyGUI.getClientGuiElement(ID, player, world, x, y, z);
    }
}
