// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.golems;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;

public interface IGolemAPI
{
    EntityLivingBase getGolemEntity();
    
    IGolemProperties getProperties();
    
    void setProperties(final IGolemProperties p0);
    
    World getGolemWorld();
    
    ItemStack holdItem(final ItemStack p0);
    
    ItemStack dropItem(final ItemStack p0);
    
    boolean canCarry(final ItemStack p0, final boolean p1);
    
    int canCarryAmount(final ItemStack p0);
    
    boolean isCarrying(final ItemStack p0);
    
    NonNullList<ItemStack> getCarrying();
    
    void addRankXp(final int p0);
    
    byte getGolemColor();
    
    void swingArm();
    
    boolean isInCombat();
}
