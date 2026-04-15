// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.items.armor.ICustomArmor;

public class ShieldBauble extends EnergyBauble implements ICustomArmor
{
    private boolean[] canFly;
    
    public ShieldBauble() {
        this.canFly = new boolean[] { false, false, false };
    }
    
    public int getEnergyPerProtectionPoint() {
        return 0;
    }
    
    public float getProtectionPoints(final ItemStack arg0) {
        return 0.0f;
    }
    
    public float getRecoveryRate(final ItemStack arg0) {
        return 0.0f;
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public float getFireResistance(final ItemStack arg0) {
        return 0.0f;
    }
    
    public float getFlightSpeedModifier(final ItemStack arg0, final EntityPlayer arg1) {
        return 0.0f;
    }
    
    public float getFlightVModifier(final ItemStack arg0, final EntityPlayer arg1) {
        return 0.0f;
    }
    
    public float getJumpModifier(final ItemStack arg0, final EntityPlayer arg1) {
        return 0.0f;
    }
    
    public float getSpeedModifier(final ItemStack arg0, final EntityPlayer arg1) {
        return 0.0f;
    }
    
    public boolean[] hasFlight(final ItemStack arg0) {
        return this.canFly;
    }
    
    public boolean hasHillStep(final ItemStack arg0, final EntityPlayer arg1) {
        return false;
    }
    
    @Override
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        final CustomArmorHandler.ArmorSummery armorSummary = new CustomArmorHandler.ArmorSummery().getSummery((EntityPlayer)player);
        this.canFly = armorSummary.flight;
        super.onEquipped(stack, player);
    }
}
