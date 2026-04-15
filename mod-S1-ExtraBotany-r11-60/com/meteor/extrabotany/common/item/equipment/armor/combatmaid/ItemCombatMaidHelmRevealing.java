// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.combatmaid;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import thaumcraft.api.items.IRevealer;
import thaumcraft.api.items.IGoggles;

@Optional.InterfaceList({ @Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.items.IGoggles", striprefs = true), @Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.items.IRevealer", striprefs = true) })
public class ItemCombatMaidHelmRevealing extends ItemCombatMaidHelm implements IGoggles, IRevealer
{
    public ItemCombatMaidHelmRevealing() {
        super("combatmaidhelmrevealing");
    }
    
    public boolean showNodes(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean showIngamePopups(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
}
