// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.dynamic;

import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStatus;
import com.jaquadro.minecraft.chameleon.geometry.Area2D;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import org.apache.commons.io.IOUtils;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class StatusModelData
{
    private double frontDepth;
    private Slot[] slots;
    
    public StatusModelData(final int slotCount, final ResourceLocation location) {
        this.slots = new Slot[slotCount];
        this.load(location);
    }
    
    private void load(final ResourceLocation location) {
        try {
            final IResource configResource = Minecraft.func_71410_x().func_110442_L().func_110536_a(location);
            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new InputStreamReader(configResource.func_110527_b()));
                final JsonObject root = new JsonParser().parse((Reader)reader).getAsJsonObject();
                if (root.has("frontDepth")) {
                    this.frontDepth = root.get("frontDepth").getAsDouble();
                }
                if (root.has("slots")) {
                    final JsonArray slotsArray = root.getAsJsonArray("slots");
                    if (slotsArray != null && slotsArray.size() == this.slots.length) {
                        for (int i = 0; i < this.slots.length; ++i) {
                            this.slots[i] = new Slot(slotsArray.get(i).getAsJsonObject());
                        }
                    }
                }
            }
            finally {
                IOUtils.closeQuietly((Reader)reader);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public double getFrontDepth() {
        return this.frontDepth;
    }
    
    public Slot getSlot(final int i) {
        return this.slots[i];
    }
    
    public static class Slot
    {
        private ResourceLocation level1On;
        private ResourceLocation level1Off;
        private ResourceLocation level2On;
        private ResourceLocation level2Off;
        private Area2D statusArea;
        private Area2D statusActiveArea;
        private Area2D labelArea;
        private Area2D slotArea;
        private Area2D iconArea;
        private int activeStepsX;
        private int activeStepsY;
        
        public Slot(final JsonObject json) {
            if (json == null) {
                return;
            }
            this.statusArea = this.readArea(json, "statusAreaFrom", "statusAreaTo");
            this.statusActiveArea = this.readArea(json, "statusActiveFrom", "statusActiveTo");
            this.labelArea = this.readArea(json, "labelAreaFrom", "labelAreaTo");
            if (this.labelArea.equals((Object)Area2D.EMPTY)) {
                this.labelArea = this.statusActiveArea;
            }
            this.slotArea = this.readArea(json, "slotAreaFrom", "slotAreaTo");
            if (this.slotArea.equals((Object)Area2D.EMPTY)) {
                this.slotArea = this.statusArea;
            }
            this.iconArea = this.readIconArea(json, "iconSize", this.slotArea);
            if (json.has("statusActiveSteps")) {
                final JsonArray arr = json.getAsJsonArray("statusActiveSteps");
                if (arr != null && arr.size() == 2) {
                    this.activeStepsX = arr.get(0).getAsInt();
                    this.activeStepsY = arr.get(1).getAsInt();
                }
            }
            if (json.has("textures")) {
                final JsonObject textures = json.getAsJsonObject("textures");
                if (textures.has("level1Off")) {
                    this.level1Off = new ResourceLocation(textures.get("level1Off").getAsString());
                }
                if (textures.has("level1On")) {
                    this.level1On = new ResourceLocation(textures.get("level1On").getAsString());
                }
                if (textures.has("level2Off")) {
                    this.level2Off = new ResourceLocation(textures.get("level2Off").getAsString());
                }
                if (textures.has("level2On")) {
                    this.level2On = new ResourceLocation(textures.get("level2On").getAsString());
                }
            }
        }
        
        public Area2D getStatusArea() {
            return this.statusArea;
        }
        
        public Area2D getStatusActiveArea() {
            return this.statusActiveArea;
        }
        
        public Area2D getLabelArea() {
            return this.labelArea;
        }
        
        public Area2D getSlotArea() {
            return this.slotArea;
        }
        
        public Area2D getIconArea() {
            return this.iconArea;
        }
        
        public int getActiveStepsX() {
            return this.activeStepsX;
        }
        
        public int getActiveStepsY() {
            return this.activeStepsY;
        }
        
        public ResourceLocation getOnResource(final EnumUpgradeStatus status) {
            switch (status.getLevel()) {
                case 1: {
                    return this.level1On;
                }
                case 2: {
                    return this.level2On;
                }
                default: {
                    return null;
                }
            }
        }
        
        public ResourceLocation getOffResource(final EnumUpgradeStatus status) {
            switch (status.getLevel()) {
                case 1: {
                    return this.level1Off;
                }
                case 2: {
                    return this.level2Off;
                }
                default: {
                    return null;
                }
            }
        }
        
        private Area2D readArea(final JsonObject object, final String keyStart, final String keyStop) {
            if (object == null) {
                return Area2D.EMPTY;
            }
            final double[] start = this.readDoublePair(object, keyStart);
            final double[] stop = this.readDoublePair(object, keyStop);
            return Area2D.From(start[0], start[1], stop[0], stop[1]);
        }
        
        private Area2D readIconArea(final JsonObject object, final String key, final Area2D bound) {
            if (object == null) {
                return Area2D.EMPTY;
            }
            final double[] size = this.readDoublePair(object, key);
            final double startX = bound.getX() + bound.getWidth() / 2.0 - size[0] / 2.0;
            final double startY = bound.getY() + bound.getHeight() / 2.0 - size[1] / 2.0;
            return Area2D.From(startX, startY, startX + size[0], startY + size[1]);
        }
        
        private double[] readDoublePair(final JsonObject object, final String key) {
            final double[] size = { 0.0, 0.0 };
            if (object.has(key)) {
                final JsonArray arr = object.getAsJsonArray(key);
                if (arr != null && arr.size() == 2) {
                    size[0] = arr.get(0).getAsDouble();
                    size[1] = arr.get(1).getAsDouble();
                }
            }
            return size;
        }
    }
}
