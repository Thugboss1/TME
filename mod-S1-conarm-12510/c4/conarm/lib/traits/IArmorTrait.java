// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.traits;

import net.minecraft.entity.EntityLivingBase;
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
import slimeknights.tconstruct.library.traits.ITrait;

public interface IArmorTrait extends ITrait
{
    ArmorModifications getModifications(final EntityPlayer p0, final ArmorModifications p1, final ItemStack p2, final DamageSource p3, final double p4, final int p5);
    
    void onItemPickup(final ItemStack p0, final EntityItem p1, final EntityItemPickupEvent p2);
    
    float onHeal(final ItemStack p0, final EntityPlayer p1, final float p2, final float p3, final LivingHealEvent p4);
    
    float onHurt(final ItemStack p0, final EntityPlayer p1, final DamageSource p2, final float p3, final float p4, final LivingHurtEvent p5);
    
    float onDamaged(final ItemStack p0, final EntityPlayer p1, final DamageSource p2, final float p3, final float p4, final LivingDamageEvent p5);
    
    void onKnockback(final ItemStack p0, final EntityPlayer p1, final LivingKnockBackEvent p2);
    
    void onFalling(final ItemStack p0, final EntityPlayer p1, final LivingFallEvent p2);
    
    void onJumping(final ItemStack p0, final EntityPlayer p1, final LivingEvent.LivingJumpEvent p2);
    
    void onAbilityTick(final int p0, final World p1, final EntityPlayer p2);
    
    void onArmorEquipped(final ItemStack p0, final EntityPlayer p1, final int p2);
    
    void onArmorRemoved(final ItemStack p0, final EntityPlayer p1, final int p2);
    
    int onArmorDamage(final ItemStack p0, final DamageSource p1, final int p2, final int p3, final EntityPlayer p4, final int p5);
    
    int onArmorHeal(final ItemStack p0, final DamageSource p1, final int p2, final int p3, final EntityPlayer p4, final int p5);
    
    boolean disableRendering(final ItemStack p0, final EntityLivingBase p1);
}
