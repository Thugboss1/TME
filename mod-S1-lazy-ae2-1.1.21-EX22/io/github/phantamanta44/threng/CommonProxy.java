// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import io.github.phantamanta44.threng.block.BlockMachine;
import appeng.api.config.Upgrades;
import net.minecraftforge.oredict.OreDictionary;
import io.github.phantamanta44.threng.item.ItemMaterial;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import io.github.phantamanta44.threng.recipe.ThrEngRecipes;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.LinkedList;
import io.github.phantamanta44.threng.event.TileReadyHandler;
import java.util.Deque;
import io.github.phantamanta44.threng.integration.IntegrationManager;

public class CommonProxy
{
    private final IntegrationManager intManager;
    private final Deque<Runnable> postInitTasks;
    private boolean postPostInit;
    private final TileReadyHandler tileReadyer;
    
    public CommonProxy() {
        this.intManager = new IntegrationManager();
        this.postInitTasks = new LinkedList<Runnable>();
        this.postPostInit = false;
        this.tileReadyer = new TileReadyHandler();
    }
    
    public void onPreInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)this.tileReadyer);
        ThrEngRecipes.registerRecipeTypes();
        this.intManager.load(event.getAsmData());
    }
    
    public void onInit(final FMLInitializationEvent event) {
        OreDictionary.registerOre("ingotFluixSteel", ItemMaterial.Type.FLUIX_STEEL.newStack(1));
        OreDictionary.registerOre("dustCoal", ItemMaterial.Type.COAL_DUST.newStack(1));
        ThrEngRecipes.addRecipes();
        Upgrades.SPEED.registerItem(BlockMachine.Type.AGGREGATOR.newStack(1), 8);
        Upgrades.SPEED.registerItem(BlockMachine.Type.CENTRIFUGE.newStack(1), 8);
        Upgrades.SPEED.registerItem(BlockMachine.Type.ETCHER.newStack(1), 8);
        this.intManager.init();
    }
    
    public void onPostInit(final FMLPostInitializationEvent event) {
        this.postPostInit = true;
        while (!this.postInitTasks.isEmpty()) {
            this.postInitTasks.pop().run();
        }
    }
    
    public void registerPostInitTask(final Runnable task) {
        if (this.postPostInit) {
            task.run();
        }
        else {
            this.postInitTasks.add(task);
        }
    }
    
    public TileReadyHandler getTileReadyHandler() {
        return this.tileReadyer;
    }
}
