// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import java.util.Iterator;
import com.feed_the_beast.ftblib.events.SidebarButtonCreatedEvent;
import java.util.Comparator;
import com.feed_the_beast.ftblib.FTBLibConfig;
import java.io.FileNotFoundException;
import com.google.gson.JsonElement;
import java.util.Map;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import com.google.gson.JsonObject;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;

public enum SidebarButtonManager implements ISelectiveResourceReloadListener
{
    INSTANCE;
    
    public final List<SidebarButtonGroup> groups;
    
    private SidebarButtonManager() {
        this.groups = new ArrayList<SidebarButtonGroup>();
    }
    
    public void onResourceManagerReload(final IResourceManager manager, final Predicate<IResourceType> resourcePredicate) {
        if (!resourcePredicate.test((IResourceType)FTBLibResourceType.FTB_CONFIG)) {
            return;
        }
        this.groups.clear();
        final JsonElement element = DataReader.get(new File(Minecraft.func_71410_x().field_71412_D, "local/client/sidebar_buttons.json")).safeJson();
        JsonObject sidebarButtonConfig;
        if (element.isJsonObject()) {
            sidebarButtonConfig = element.getAsJsonObject();
        }
        else {
            sidebarButtonConfig = new JsonObject();
        }
        final Map<ResourceLocation, SidebarButtonGroup> groupMap = new HashMap<ResourceLocation, SidebarButtonGroup>();
        for (final String domain : manager.func_135055_a()) {
            try {
                for (final IResource resource : manager.func_135056_b(new ResourceLocation(domain, "sidebar_button_groups.json"))) {
                    final JsonElement json = DataReader.get(resource).json();
                    for (final Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) {
                        if (entry.getValue().isJsonObject()) {
                            final JsonObject groupJson = entry.getValue().getAsJsonObject();
                            int y = 0;
                            if (groupJson.has("y")) {
                                y = groupJson.get("y").getAsInt();
                            }
                            final SidebarButtonGroup group = new SidebarButtonGroup(new ResourceLocation(domain, (String)entry.getKey()), y);
                            groupMap.put(group.getId(), group);
                        }
                    }
                }
            }
            catch (final Exception ex) {
                if (ex instanceof FileNotFoundException) {
                    continue;
                }
                ex.printStackTrace();
            }
        }
        for (final String domain : manager.func_135055_a()) {
            try {
                for (final IResource resource : manager.func_135056_b(new ResourceLocation(domain, "sidebar_buttons.json"))) {
                    final JsonElement json = DataReader.get(resource).json();
                    if (json.isJsonObject()) {
                        for (final Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) {
                            if (entry.getValue().isJsonObject()) {
                                final JsonObject buttonJson = entry.getValue().getAsJsonObject();
                                if (!buttonJson.has("group")) {
                                    continue;
                                }
                                if (!FTBLibConfig.debugging.dev_sidebar_buttons && buttonJson.has("dev_only") && buttonJson.get("dev_only").getAsBoolean()) {
                                    continue;
                                }
                                final SidebarButtonGroup group2 = groupMap.get(new ResourceLocation(buttonJson.get("group").getAsString()));
                                if (group2 == null) {
                                    continue;
                                }
                                final SidebarButton button = new SidebarButton(new ResourceLocation(domain, (String)entry.getKey()), group2, buttonJson);
                                group2.getButtons().add(button);
                                if (sidebarButtonConfig.has(button.id.func_110624_b())) {
                                    final JsonElement e = sidebarButtonConfig.get(button.id.func_110624_b());
                                    if (!e.isJsonObject() || !e.getAsJsonObject().has(button.id.func_110623_a())) {
                                        continue;
                                    }
                                    button.setConfig(e.getAsJsonObject().get(button.id.func_110623_a()).getAsBoolean());
                                }
                                else {
                                    if (!sidebarButtonConfig.has(button.id.toString())) {
                                        continue;
                                    }
                                    button.setConfig(sidebarButtonConfig.get(button.id.toString()).getAsBoolean());
                                }
                            }
                        }
                    }
                }
            }
            catch (final Exception ex) {
                if (ex instanceof FileNotFoundException) {
                    continue;
                }
                ex.printStackTrace();
            }
        }
        for (final SidebarButtonGroup group3 : groupMap.values()) {
            if (!group3.getButtons().isEmpty()) {
                group3.getButtons().sort(null);
                this.groups.add(group3);
            }
        }
        this.groups.sort(null);
        for (final SidebarButtonGroup group3 : this.groups) {
            for (final SidebarButton button2 : group3.getButtons()) {
                new SidebarButtonCreatedEvent(button2).post();
            }
        }
        this.saveConfig();
    }
    
    public void saveConfig() {
        final JsonObject o = new JsonObject();
        for (final SidebarButtonGroup group : this.groups) {
            for (final SidebarButton button : group.getButtons()) {
                JsonObject o2 = o.getAsJsonObject(button.id.func_110624_b());
                if (o2 == null) {
                    o2 = new JsonObject();
                    o.add(button.id.func_110624_b(), (JsonElement)o2);
                }
                o2.addProperty(button.id.func_110623_a(), Boolean.valueOf(button.getConfig()));
            }
        }
        JsonUtils.toJsonSafe(new File(Minecraft.func_71410_x().field_71412_D, "local/client/sidebar_buttons.json"), (JsonElement)o);
    }
}
