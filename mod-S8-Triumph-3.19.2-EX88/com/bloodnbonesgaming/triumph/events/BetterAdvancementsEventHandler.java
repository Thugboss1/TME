// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import com.bloodnbonesgaming.triumph.config.IOHelper;
import com.bloodnbonesgaming.lib.util.script.ScriptUtil;
import java.io.File;
import betteradvancements.api.event.AdvancementMovedEvent;
import net.minecraft.advancements.DisplayInfo;
import java.util.Collection;
import com.bloodnbonesgaming.triumph.advancements.display.ExtendedDisplayInfo;
import betteradvancements.api.event.AdvancementDrawConnectionsEvent;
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
import betteradvancements.gui.GuiScreenBetterAdvancements;
import net.minecraftforge.client.event.GuiScreenEvent;

public class BetterAdvancementsEventHandler
{
    @SubscribeEvent
    public void onGuiAboutToOpen(final GuiScreenEvent.InitGuiEvent.Pre event) {
        if (event.getGui() instanceof GuiScreenBetterAdvancements) {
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
            if (ConfigurationManager.getMainConfig() != null) {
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
    public void onAdvancementDrawConnectivity(final AdvancementDrawConnectionsEvent event) {
        final DisplayInfo display = event.getAdvancement().func_192068_c();
        if (display instanceof ExtendedDisplayInfo) {
            final List<ResourceLocation> extraConnections = ((ExtendedDisplayInfo)display).getExtraConnections();
            if (!extraConnections.isEmpty()) {
                final ClientAdvancementManager manager = Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f();
                final List<Advancement> advancements = new ArrayList<Advancement>();
                for (final ResourceLocation location : extraConnections) {
                    final Advancement connection = manager.func_194229_a().func_192084_a(location);
                    if (connection != null) {
                        advancements.add(connection);
                    }
                }
                if (!advancements.isEmpty()) {
                    event.getExtraConnections().addAll(advancements);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onAdvancementMoved(final AdvancementMovedEvent event) {
        final ResourceLocation location = event.getAdvancement().func_192067_g();
        final File file = new File("./config/triumph/script/" + location.func_110624_b() + "/" + location.func_110623_a() + ".txt");
        if (file.exists()) {
            final List<String> lines = ScriptUtil.getScriptLines(file);
            if (lines != null && !lines.isEmpty()) {
                final StringBuilder builder = new StringBuilder();
                boolean setPos = false;
                int lineNum = 0;
                for (final String line : lines) {
                    if (line.startsWith("setPos")) {
                        if (lineNum == 0) {
                            builder.append("setPos(" + event.getX() + "," + event.getY() + ")");
                        }
                        else {
                            builder.append(System.lineSeparator() + "setPos(" + event.getX() + "," + event.getY() + ")");
                        }
                        setPos = true;
                    }
                    else {
                        if (lineNum == 0) {
                            builder.append(line);
                        }
                        else {
                            builder.append(System.lineSeparator() + line);
                        }
                        ++lineNum;
                    }
                }
                if (!setPos) {
                    builder.append(System.lineSeparator() + "setPos(" + event.getX() + "," + event.getY() + ")");
                }
                IOHelper.writeText(file, builder.toString());
            }
        }
    }
}
