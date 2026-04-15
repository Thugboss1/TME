// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.item.IItemStack;
import java.util.List;

public interface ICustomGui
{
    int getID();
    
    int getWidth();
    
    int getHeight();
    
    List<ICustomGuiComponent> getComponents();
    
    List<IItemSlot> getSlots();
    
    void setSize(final int p0, final int p1);
    
    void setDoesPauseGame(final boolean p0);
    
    void setBackgroundTexture(final String p0);
    
    IButton addButton(final int p0, final String p1, final int p2, final int p3);
    
    IButton addButton(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5);
    
    IButton addTexturedButton(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5, final String p6);
    
    IButton addTexturedButton(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5, final String p6, final int p7, final int p8);
    
    ILabel addLabel(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5);
    
    ILabel addLabel(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5, final int p6);
    
    ITextField addTextField(final int p0, final int p1, final int p2, final int p3, final int p4);
    
    ITexturedRect addTexturedRect(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5);
    
    ITexturedRect addTexturedRect(final int p0, final String p1, final int p2, final int p3, final int p4, final int p5, final int p6, final int p7);
    
    IScroll addScroll(final int p0, final int p1, final int p2, final int p3, final int p4, final String[] p5);
    
    IItemSlot addItemSlot(final int p0, final int p1);
    
    IItemSlot addItemSlot(final int p0, final int p1, final IItemStack p2);
    
    void showPlayerInventory(final int p0, final int p1);
    
    ICustomGuiComponent getComponent(final int p0);
    
    void removeComponent(final int p0);
    
    void updateComponent(final ICustomGuiComponent p0);
    
    void update(final IPlayer p0);
}
