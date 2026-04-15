// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.item;

import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.INbt;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.entity.IEntityLiving;

public interface IItemStack
{
    int getStackSize();
    
    void setStackSize(final int p0);
    
    int getMaxStackSize();
    
    int getItemDamage();
    
    void setItemDamage(final int p0);
    
    int getMaxItemDamage();
    
    double getAttackDamage();
    
    void damageItem(final int p0, final IEntityLiving p1);
    
    void addEnchantment(final String p0, final int p1);
    
    boolean isEnchanted();
    
    boolean hasEnchant(final String p0);
    
    boolean removeEnchant(final String p0);
    
    @Deprecated
    boolean isBlock();
    
    boolean isWearable();
    
    boolean hasCustomName();
    
    void setCustomName(final String p0);
    
    String getDisplayName();
    
    String getItemName();
    
    String getName();
    
    @Deprecated
    boolean isBook();
    
    IItemStack copy();
    
    ItemStack getMCItemStack();
    
    INbt getNbt();
    
    boolean hasNbt();
    
    void removeNbt();
    
    INbt getItemNbt();
    
    boolean isEmpty();
    
    int getType();
    
    String[] getLore();
    
    void setLore(final String[] p0);
    
    @Deprecated
    void setAttribute(final String p0, final double p1);
    
    void setAttribute(final String p0, final double p1, final int p2);
    
    double getAttribute(final String p0);
    
    boolean hasAttribute(final String p0);
    
    IData getTempdata();
    
    IData getStoreddata();
    
    int getFoodLevel();
    
    boolean compare(final IItemStack p0, final boolean p1);
}
