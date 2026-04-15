// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class SidebarButtonGroup implements Comparable<SidebarButtonGroup>
{
    private final ResourceLocation id;
    private final int y;
    private final List<SidebarButton> buttons;
    
    public SidebarButtonGroup(final ResourceLocation _id, final int _y) {
        this.id = _id;
        this.y = _y;
        this.buttons = new ArrayList<SidebarButton>();
    }
    
    public ResourceLocation getId() {
        return this.id;
    }
    
    public int getY() {
        return this.y;
    }
    
    public List<SidebarButton> getButtons() {
        return this.buttons;
    }
    
    @Override
    public int compareTo(final SidebarButtonGroup group) {
        return this.getY() - group.getY();
    }
}
