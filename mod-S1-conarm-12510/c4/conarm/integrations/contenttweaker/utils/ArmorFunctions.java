// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.utils;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import crafttweaker.api.data.IData;
import crafttweaker.api.event.PlayerPickupItemEvent;
import crafttweaker.api.entity.IEntityItem;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import crafttweaker.api.event.EntityLivingHurtEvent;
import crafttweaker.api.event.EntityLivingDamageEvent;
import crafttweaker.api.event.LivingKnockBackEvent;
import crafttweaker.api.event.EntityLivingFallEvent;
import crafttweaker.api.event.EntityLivingJumpEvent;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.api.item.IItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.integrations.contenttweaker.traits.ConArmTraitRepresentation;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

public class ArmorFunctions
{
    @ZenClass("mods.conarm.traits.AbilityLevel")
    @ZenRegister
    public interface GetAbilityLevel
    {
        int handle(final ConArmTraitRepresentation p0, final ModifierNBT p1);
    }
    
    @ZenClass("mods.conarm.traits.ArmorHealed")
    @ZenRegister
    public interface OnArmorHealed
    {
        int handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IDamageSource p2, final int p3, final int p4, final IPlayer p5, final int p6);
    }
    
    @ZenClass("mods.conarm.traits.ArmorDamaged")
    @ZenRegister
    public interface OnArmorDamaged
    {
        int handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IDamageSource p2, final int p3, final int p4, final IPlayer p5, final int p6);
    }
    
    @Deprecated
    @ZenClass("mods.conarm.traits.ArmorChange")
    @ZenRegister
    public interface OnArmorChange
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final int p3);
    }
    
    @ZenClass("mods.conarm.traits.ArmorRemoved")
    @ZenRegister
    public interface OnArmorRemove
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final int p3);
    }
    
    @ZenClass("mods.conarm.traits.ArmorEquipped")
    @ZenRegister
    public interface OnArmorEquip
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final int p3);
    }
    
    @ZenClass("mods.conarm.traits.Ability")
    @ZenRegister
    public interface OnAbility
    {
        void handle(final ConArmTraitRepresentation p0, final int p1, final IWorld p2, final IPlayer p3);
    }
    
    @ZenClass("mods.conarm.traits.Jumping")
    @ZenRegister
    public interface OnJumping
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final EntityLivingJumpEvent p3);
    }
    
    @ZenClass("mods.conarm.traits.Falling")
    @ZenRegister
    public interface OnFalling
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final EntityLivingFallEvent p3);
    }
    
    @ZenClass("mods.conarm.traits.Knockback")
    @ZenRegister
    public interface OnKnockback
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final LivingKnockBackEvent p3);
    }
    
    @ZenClass("mods.conarm.traits.Damaged")
    @ZenRegister
    public interface OnDamaged
    {
        float handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final IDamageSource p3, final float p4, final float p5, final EntityLivingDamageEvent p6);
    }
    
    @ZenClass("mods.conarm.traits.Hurt")
    @ZenRegister
    public interface OnHurt
    {
        float handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final IDamageSource p3, final float p4, final float p5, final EntityLivingHurtEvent p6);
    }
    
    @ZenClass("mods.conarm.traits.Heal")
    @ZenRegister
    public interface OnHeal
    {
        float handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IPlayer p2, final float p3, final float p4, final LivingHealEvent p5);
    }
    
    @ZenClass("mods.conarm.traits.ItemPickup")
    @ZenRegister
    public interface OnItemPickup
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IEntityItem p2, final PlayerPickupItemEvent p3);
    }
    
    @ZenClass("mods.conarm.traits.Modifications")
    @ZenRegister
    public interface GetModifications
    {
        IArmorModifications handle(final ConArmTraitRepresentation p0, final IPlayer p1, final IArmorModifications p2, final IItemStack p3, final IDamageSource p4, final double p5, final int p6);
    }
    
    @ZenClass("mods.conarm.traits.ArmorTick")
    @ZenRegister
    public interface OnArmorTick
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IWorld p2, final IPlayer p3);
    }
    
    @ZenClass("mods.conarm.traits.ArmorRepair")
    @ZenRegister
    public interface OnArmorRepair
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final int p2);
    }
    
    @ZenClass("mods.conarm.traits.ExtraInfo")
    @ZenRegister
    public interface ExtraInfo
    {
        String[] handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IData p2);
    }
    
    @ZenClass("mods.conarm.traits.CanApplyTogetherEnchantment")
    @ZenRegister
    public interface CanApplyTogetherEnchantment
    {
        boolean handle(final ConArmTraitRepresentation p0, final IEnchantmentDefinition p1);
    }
    
    @ZenClass("mods.conarm.traits.CanApplyTogetherTrait")
    @ZenRegister
    public interface CanApplyTogetherTrait
    {
        boolean handle(final ConArmTraitRepresentation p0, final String p1);
    }
    
    @ZenClass("mods.conarm.traits.Update")
    @ZenRegister
    public interface OnUpdate
    {
        void handle(final ConArmTraitRepresentation p0, final IItemStack p1, final IWorld p2, final IEntity p3, final int p4, final boolean p5);
    }
}
