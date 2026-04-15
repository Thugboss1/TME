// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.advancements.AdvancementList;
import net.minecraft.client.multiplayer.ClientAdvancementManager;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.triumph.config.ConfigurationManager;
import java.util.Comparator;
import java.util.Collections;
import net.minecraft.advancements.Advancement;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.advancements.GuiScreenAdvancements;
import net.minecraftforge.client.event.GuiScreenEvent;

public class TClientEventHandler
{
    @SubscribeEvent
    public void onGuiAboutToOpen(final GuiScreenEvent.InitGuiEvent.Pre event) {
        if (event.getGui() instanceof GuiScreenAdvancements) {
            final Minecraft mc = Minecraft.func_71410_x();
            final ClientAdvancementManager manager = mc.field_71439_g.field_71174_a.func_191982_f();
            final AdvancementList advancementList = manager.func_194229_a();
            final Set<Advancement> roots = (Set<Advancement>)advancementList.func_192088_b();
            final List<String> advancementLocations = new ArrayList<String>();
            for (final Advancement advancement : roots) {
                advancementLocations.add(advancement.func_192067_g().toString());
            }
            Collections.sort(advancementLocations, String.CASE_INSENSITIVE_ORDER);
            final List<Advancement> advancements = new ArrayList<Advancement>();
            for (final Advancement advancement2 : roots) {
                advancements.add(advancement2);
            }
            roots.clear();
            final String[] configOrder = ConfigurationManager.getMainConfig().getPageOrder();
            if (configOrder != null) {
                for (final String page : configOrder) {
                    final Advancement advancement3 = advancementList.func_192084_a(new ResourceLocation(page));
                    if (advancement3 != null && advancements.contains(advancement3)) {
                        advancementLocations.remove(page);
                        roots.add(advancement3);
                    }
                }
            }
            for (final String location : advancementLocations) {
                for (final Advancement advancement4 : advancements) {
                    if (advancement4.func_192067_g().toString().equals(location)) {
                        roots.add(advancement4);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onLogin(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                ConfigurationManager.loadMainConfig();
            }
        });
    }
}
