// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.traits;

import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class AbstractArmorTrait extends AbstractTrait implements IArmorTrait, IArmorAbility
{
    public AbstractArmorTrait(final String identifier, final TextFormatting color) {
        super(identifier + "_armor", color);
    }
    
    public AbstractArmorTrait(final String identifier, final int color) {
        super(identifier + "_armor", color);
    }
    
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        return mods;
    }
    
    public void onItemPickup(final ItemStack armor, final EntityItem item, final EntityItemPickupEvent evt) {
    }
    
    public float onHeal(final ItemStack armor, final EntityPlayer player, final float amount, final float newAmount, final LivingHealEvent evt) {
        return newAmount;
    }
    
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        return newDamage;
    }
    
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        return newDamage;
    }
    
    public void onKnockback(final ItemStack armor, final EntityPlayer player, final LivingKnockBackEvent evt) {
    }
    
    public void onFalling(final ItemStack armor, final EntityPlayer player, final LivingFallEvent evt) {
    }
    
    public void onJumping(final ItemStack armor, final EntityPlayer player, final LivingEvent.LivingJumpEvent evt) {
    }
    
    public void onAbilityTick(final int level, final World world, final EntityPlayer player) {
    }
    
    public void onArmorEquipped(final ItemStack armor, final EntityPlayer player, final int slot) {
    }
    
    public void onArmorRemoved(final ItemStack armor, final EntityPlayer player, final int slot) {
    }
    
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, final int newDamage, final EntityPlayer player, final int slot) {
        return newDamage;
    }
    
    public int onArmorHeal(final ItemStack armor, final DamageSource source, final int amount, final int newAmount, final EntityPlayer player, final int slot) {
        return newAmount;
    }
    
    public int getAbilityLevel(final ModifierNBT data) {
        return data.level;
    }
    
    public boolean disableRendering(final ItemStack armor, final EntityLivingBase entityLivingBase) {
        return false;
    }
}
