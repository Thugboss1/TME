// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.traits;

import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.utils.RecipeMatchHolder;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import crafttweaker.api.event.EntityLivingJumpEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingJumpEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import crafttweaker.api.event.EntityLivingFallEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingFallEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import crafttweaker.mc1120.events.handling.MCLivingKnockBackEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import crafttweaker.api.event.EntityLivingDamageEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import crafttweaker.api.event.EntityLivingHurtEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import crafttweaker.api.event.PlayerPickupItemEvent;
import crafttweaker.mc1120.events.handling.MCPlayerPickupItemEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraft.entity.item.EntityItem;
import c4.conarm.integrations.contenttweaker.utils.IArmorModifications;
import c4.conarm.integrations.contenttweaker.utils.CTArmorModifications;
import net.minecraft.util.DamageSource;
import c4.conarm.lib.armor.ArmorModifications;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import crafttweaker.mc1120.enchantments.MCEnchantmentDefinition;
import net.minecraft.enchantment.Enchantment;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.ITrait;
import javax.annotation.Nonnull;
import c4.conarm.integrations.contenttweaker.utils.ArmorFunctions;
import c4.conarm.lib.traits.IArmorTrait;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class CoTArmorTrait extends ArmorModifierTrait implements IArmorTrait
{
    ArmorFunctions.OnUpdate onUpdate;
    ArmorFunctions.OnArmorRepair onArmorRepair;
    ArmorFunctions.CanApplyTogetherTrait canApplyTogetherTrait;
    ArmorFunctions.CanApplyTogetherEnchantment canApplyTogetherEnchantment;
    ArmorFunctions.ExtraInfo extraInfo;
    ArmorFunctions.OnArmorTick onArmorTick;
    ArmorFunctions.GetModifications getModifications;
    ArmorFunctions.OnItemPickup onItemPickup;
    ArmorFunctions.OnHeal onHeal;
    ArmorFunctions.OnHurt onHurt;
    ArmorFunctions.OnDamaged onDamaged;
    ArmorFunctions.OnFalling onFalling;
    ArmorFunctions.OnJumping onJumping;
    ArmorFunctions.OnKnockback onKnockback;
    ArmorFunctions.OnArmorDamaged onArmorDamaged;
    ArmorFunctions.OnArmorHealed onArmorHealed;
    ArmorFunctions.OnArmorEquip onArmorEquip;
    ArmorFunctions.OnArmorRemove onArmorRemove;
    ArmorFunctions.OnAbility onAbility;
    ArmorFunctions.GetAbilityLevel getAbilityLevel;
    String localizedName;
    String localizedDescription;
    boolean hidden;
    private final ConArmTraitRepresentation thisTrait;
    
    public CoTArmorTrait(@Nonnull final String identifier, final int color, final int maxLevel, final int countPerLevel) {
        super(identifier, color, maxLevel, countPerLevel);
        this.onUpdate = null;
        this.onArmorRepair = null;
        this.canApplyTogetherTrait = null;
        this.canApplyTogetherEnchantment = null;
        this.extraInfo = null;
        this.onArmorTick = null;
        this.getModifications = null;
        this.onItemPickup = null;
        this.onHeal = null;
        this.onHurt = null;
        this.onDamaged = null;
        this.onFalling = null;
        this.onJumping = null;
        this.onKnockback = null;
        this.onArmorDamaged = null;
        this.onArmorHealed = null;
        this.onArmorEquip = null;
        this.onArmorRemove = null;
        this.onAbility = null;
        this.getAbilityLevel = null;
        this.localizedName = null;
        this.localizedDescription = null;
        this.hidden = false;
        this.thisTrait = new ConArmTraitRepresentation((ITrait)this);
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    public void onUpdate(final ItemStack tool, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (this.onUpdate != null) {
            this.onUpdate.handle(this.thisTrait, CraftTweakerMC.getIItemStack(tool), CraftTweakerMC.getIWorld(world), CraftTweakerMC.getIEntity(entity), itemSlot, isSelected);
        }
        else {
            super.onUpdate(tool, world, entity, itemSlot, isSelected);
        }
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (this.onArmorTick != null) {
            this.onArmorTick.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIWorld(world), CraftTweakerMC.getIPlayer(player));
        }
        else {
            super.onArmorTick(armor, world, player);
        }
    }
    
    public void onRepair(final ItemStack tool, final int amount) {
        if (this.onArmorRepair != null) {
            this.onArmorRepair.handle(this.thisTrait, CraftTweakerMC.getIItemStack(tool), amount);
        }
        else {
            super.onRepair(tool, amount);
        }
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        if (this.canApplyTogetherTrait != null) {
            return this.canApplyTogetherTrait.handle(this.thisTrait, otherModifier.getIdentifier());
        }
        return super.canApplyTogether(otherModifier);
    }
    
    public boolean canApplyTogether(final Enchantment enchantment) {
        if (this.canApplyTogetherEnchantment != null) {
            return this.canApplyTogetherEnchantment.handle(this.thisTrait, (IEnchantmentDefinition)new MCEnchantmentDefinition(enchantment));
        }
        return super.canApplyTogether(enchantment);
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        if (this.extraInfo != null) {
            return Arrays.asList(this.extraInfo.handle(this.thisTrait, CraftTweakerMC.getIItemStack(tool), NBTConverter.from((NBTBase)modifierTag, true)));
        }
        return super.getExtraInfo(tool, modifierTag);
    }
    
    public String getLocalizedName() {
        if (this.localizedName != null) {
            return this.localizedName;
        }
        return super.getLocalizedName();
    }
    
    public String getLocalizedDesc() {
        if (this.localizedDescription != null) {
            return this.localizedDescription;
        }
        return super.getLocalizedDesc();
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (this.getModifications != null) {
            this.getModifications.handle(this.thisTrait, CraftTweakerMC.getIPlayer(player), new CTArmorModifications(mods), CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIDamageSource(source), damage, slot);
        }
        return super.getModifications(player, mods, armor, source, damage, slot);
    }
    
    @Override
    public void onItemPickup(final ItemStack armor, final EntityItem item, final EntityItemPickupEvent evt) {
        if (this.onItemPickup != null) {
            this.onItemPickup.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIEntityItem(item), (PlayerPickupItemEvent)new MCPlayerPickupItemEvent(evt));
        }
        else {
            super.onItemPickup(armor, item, evt);
        }
    }
    
    @Override
    public float onHeal(final ItemStack armor, final EntityPlayer player, final float amount, final float newAmount, final LivingHealEvent evt) {
        if (this.onHeal != null) {
            return this.onHeal.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), amount, newAmount, evt);
        }
        return super.onHeal(armor, player, amount, newAmount, evt);
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        if (this.onHurt != null) {
            return this.onHurt.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), CraftTweakerMC.getIDamageSource(source), damage, newDamage, (EntityLivingHurtEvent)new MCEntityLivingHurtEvent(evt));
        }
        return super.onHurt(armor, player, source, damage, newDamage, evt);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        if (this.onDamaged != null) {
            return this.onDamaged.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), CraftTweakerMC.getIDamageSource(source), damage, newDamage, (EntityLivingDamageEvent)new MCEntityLivingDamageEvent(evt));
        }
        return super.onDamaged(armor, player, source, damage, newDamage, evt);
    }
    
    @Override
    public void onKnockback(final ItemStack armor, final EntityPlayer player, final LivingKnockBackEvent evt) {
        if (this.onKnockback != null) {
            this.onKnockback.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), (crafttweaker.api.event.LivingKnockBackEvent)new MCLivingKnockBackEvent(evt));
        }
        else {
            super.onKnockback(armor, player, evt);
        }
    }
    
    @Override
    public void onFalling(final ItemStack armor, final EntityPlayer player, final LivingFallEvent evt) {
        if (this.onFalling != null) {
            this.onFalling.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), (EntityLivingFallEvent)new MCEntityLivingFallEvent(evt));
        }
        else {
            super.onFalling(armor, player, evt);
        }
    }
    
    @Override
    public void onJumping(final ItemStack armor, final EntityPlayer player, final LivingEvent.LivingJumpEvent evt) {
        if (this.onJumping != null) {
            this.onJumping.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), (EntityLivingJumpEvent)new MCEntityLivingJumpEvent(evt));
        }
        else {
            super.onJumping(armor, player, evt);
        }
    }
    
    @Override
    public void onAbilityTick(final int level, final World world, final EntityPlayer player) {
        if (this.onAbility != null) {
            this.onAbility.handle(this.thisTrait, level, CraftTweakerMC.getIWorld(world), CraftTweakerMC.getIPlayer(player));
        }
        else {
            super.onAbilityTick(level, world, player);
        }
    }
    
    @Override
    public void onArmorEquipped(final ItemStack armor, final EntityPlayer player, final int slot) {
        if (this.onArmorEquip != null) {
            this.onArmorEquip.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), slot);
        }
        else {
            super.onArmorEquipped(armor, player, slot);
        }
    }
    
    @Override
    public void onArmorRemoved(final ItemStack armor, final EntityPlayer player, final int slot) {
        if (this.onArmorRemove != null) {
            this.onArmorRemove.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIPlayer(player), slot);
        }
        else {
            super.onArmorRemoved(armor, player, slot);
        }
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, final int newDamage, final EntityPlayer player, final int slot) {
        if (this.onArmorDamaged != null) {
            return this.onArmorDamaged.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIDamageSource(source), damage, newDamage, CraftTweakerMC.getIPlayer(player), slot);
        }
        return super.onArmorDamage(armor, source, damage, newDamage, player, slot);
    }
    
    @Override
    public int onArmorHeal(final ItemStack armor, final DamageSource source, final int amount, final int newAmount, final EntityPlayer player, final int slot) {
        if (this.onArmorHealed != null) {
            return this.onArmorHealed.handle(this.thisTrait, CraftTweakerMC.getIItemStack(armor), CraftTweakerMC.getIDamageSource(source), amount, newAmount, CraftTweakerMC.getIPlayer(player), slot);
        }
        return super.onArmorHeal(armor, source, amount, newAmount, player, slot);
    }
    
    @Override
    public int getAbilityLevel(final ModifierNBT data) {
        if (this.getAbilityLevel != null) {
            return this.getAbilityLevel.handle(this.thisTrait, data);
        }
        return super.getAbilityLevel(data);
    }
    
    public void addItem(final RecipeMatch recipeMatch) {
        RecipeMatchHolder.addRecipeMatch((IModifier)this, recipeMatch);
    }
}
