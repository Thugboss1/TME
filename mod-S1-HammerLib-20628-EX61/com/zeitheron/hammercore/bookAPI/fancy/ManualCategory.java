// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class ManualCategory
{
    public static final ResourceLocation DEF_BG;
    public int minDisplayColumn;
    public int minDisplayRow;
    public int maxDisplayColumn;
    public int maxDisplayRow;
    public ResourceLocation icon;
    public ResourceLocation background;
    public Map<String, ManualEntry> entries;
    
    public ManualCategory(final ResourceLocation icon, final ResourceLocation background) {
        this.background = ManualCategory.DEF_BG;
        this.entries = new HashMap<String, ManualEntry>();
        this.icon = icon;
        this.background = background;
    }
    
    public ManualCategory(final ResourceLocation icon) {
        this.background = ManualCategory.DEF_BG;
        this.entries = new HashMap<String, ManualEntry>();
        this.icon = icon;
    }
    
    public boolean isVisibleTo(final EntityPlayer player) {
        return true;
    }
    
    static {
        DEF_BG = new ResourceLocation("hammercore", "textures/gui/manual_back.png");
    }
}
