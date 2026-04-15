// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common;

import com.mojang.authlib.GameProfile;
import slimeknights.tconstruct.library.materials.Material;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.meteor.extrabotany.common.core.handler.FakePlayerHandler;
import com.meteor.extrabotany.common.core.handler.LootHandler;
import com.meteor.extrabotany.client.core.handler.ContributorHandler;
import com.meteor.extrabotany.common.crafting.ModStageLock;
import com.meteor.extrabotany.common.block.dispenser.DispenserBehaviors;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import com.meteor.extrabotany.common.crafting.ModRecipe;
import com.meteor.extrabotany.common.brew.ModBrew;
import com.meteor.extrabotany.common.entity.ModEntities;
import com.meteor.extrabotany.common.item.equipment.shield.ItemShieldCopy;
import com.meteor.extrabotany.common.core.handler.ToolTipHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.meteor.extrabotany.common.integration.Integration;
import com.meteor.extrabotany.common.block.fluid.ModFluid;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        ConfigHandler.INSTANCE.loadConfig(event);
        ModFluid.init();
        Integration.preInit();
    }
    
    public void init(final FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)ConfigHandler.INSTANCE);
        if (event.getSide().isClient()) {
            MinecraftForge.EVENT_BUS.register((Object)new ToolTipHandler());
        }
        MinecraftForge.EVENT_BUS.register((Object)ItemShieldCopy.EventHandler.INSTANCE);
        ModEntities.init();
        ModBrew.init();
        ModRecipe.init();
        LexiconData.init();
        Integration.init();
        DispenserBehaviors.init();
        MinecraftForge.EVENT_BUS.register((Object)new ModStageLock());
        MinecraftForge.EVENT_BUS.register((Object)new ContributorHandler());
        MinecraftForge.EVENT_BUS.register((Object)new LootHandler());
        new FakePlayerHandler();
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public void serverStarting(final FMLServerStartingEvent event) {
    }
    
    public void setTinkersRenderColor(final Material material, final int color) {
    }
    
    public void preloadSkin(final GameProfile customSkin) {
    }
}
