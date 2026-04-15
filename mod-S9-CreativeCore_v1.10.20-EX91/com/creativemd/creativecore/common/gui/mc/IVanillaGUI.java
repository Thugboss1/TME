// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.mc;

import net.minecraft.client.Minecraft;
import com.creativemd.creativecore.common.gui.container.SubGui;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IVanillaGUI
{
    List<SubGui> getLayers();
    
    void removeLayer(final SubGui p0);
    
    void addLayer(final SubGui p0);
    
    int getMaxScale(final Minecraft p0);
    
    boolean hasTopLayer();
    
    SubGui getTopLayer();
    
    boolean isTopLayer(final SubGui p0);
    
    boolean isOpen(final Class<? extends SubGui> p0);
    
     <T extends SubGui> T get(final Class<T> p0);
    
    int getGuiLeft();
    
    int getGuiTop();
    
    void onLayerClosed();
    
    void sendChat(final String p0);
}
