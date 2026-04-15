// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import net.minecraft.item.ItemStack;

public interface IRecipe
{
    String getName();
    
    boolean isGlobal();
    
    void setIsGlobal(final boolean p0);
    
    boolean getIgnoreNBT();
    
    void setIgnoreNBT(final boolean p0);
    
    boolean getIgnoreDamage();
    
    void setIgnoreDamage(final boolean p0);
    
    int getWidth();
    
    int getHeight();
    
    ItemStack getResult();
    
    ItemStack[] getRecipe();
    
    void saves(final boolean p0);
    
    boolean saves();
    
    void save();
    
    void delete();
    
    int getId();
}
