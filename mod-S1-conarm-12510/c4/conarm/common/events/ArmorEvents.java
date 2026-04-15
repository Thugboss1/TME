// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.events;

import c4.conarm.lib.events.ArmoryEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraft.util.EntityDamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import c4.conarm.common.armor.utils.ArmorHelper;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.traits.IArmorAbility;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.library.traits.ITrait;
import java.util.Iterator;
import c4.conarm.lib.traits.IArmorTrait;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.lib.capabilities.ArmorAbilityHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ArmorEvents
{
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent evt) {
        if (evt.phase == TickEvent.Phase.END) {
            final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(evt.player);
            if (armorAbilities != null) {
                for (final String identifier : armorAbilities.getAbilityMap().keySet()) {
                    final ITrait trait = TinkerRegistry.getTrait(identifier);
                    if (trait != null && trait instanceof IArmorTrait) {
                        ((IArmorTrait)trait).onAbilityTick(armorAbilities.getAbilityLevel(identifier), evt.player.field_70170_p, evt.player);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent evt) {
        final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(evt.player);
        if (armorAbilities != null) {
            armorAbilities.clearAllAbilities();
        }
    }
    
    @SubscribeEvent
    public void onLivingEquipmentChange(final LivingEquipmentChangeEvent evt) {
        if (!(evt.getEntityLiving() instanceof EntityPlayer) || evt.getSlot() == EntityEquipmentSlot.OFFHAND || evt.getSlot() == EntityEquipmentSlot.MAINHAND) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
        final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(player);
        if (armorAbilities == null) {
            return;
        }
        armorAbilities.clearAllAbilities();
        if (evt.getFrom().func_77973_b() instanceof TinkersArmor) {
            final ItemStack from = evt.getFrom();
            if (!ToolHelper.isBroken(from)) {
                final NBTTagList list = TagUtil.getTraitsTagList(from);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                    if (trait != null && trait instanceof IArmorTrait) {
                        ((IArmorTrait)trait).onArmorRemoved(from, player, evt.getSlot().func_188454_b());
                    }
                }
            }
        }
        if (evt.getTo().func_77973_b() instanceof TinkersArmor) {
            final ItemStack to = evt.getTo();
            if (!ToolHelper.isBroken(to)) {
                final NBTTagList list = TagUtil.getTraitsTagList(to);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                    if (trait != null && trait instanceof IArmorTrait) {
                        ((IArmorTrait)trait).onArmorEquipped(to, player, evt.getSlot().func_188454_b());
                    }
                }
            }
        }
        for (final ItemStack stack : player.func_184193_aE()) {
            if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                final NBTTagList list2 = TagUtil.getModifiersTagList(stack);
                for (int j = 0; j < list2.func_74745_c(); ++j) {
                    final NBTTagCompound compound = list2.func_150305_b(j);
                    final IModifier mod = TinkerRegistry.getModifier(compound.func_74779_i("identifier"));
                    if (mod != null && mod instanceof IArmorAbility) {
                        final ModifierNBT data = ModifierNBT.readTag(compound);
                        ArmorHelper.addArmorAbility(player, mod.getIdentifier(), ((IArmorAbility)mod).getAbilityLevel(data));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerJump(final LivingEvent.LivingJumpEvent evt) {
        if (evt.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            ((IArmorTrait)trait).onJumping(stack, player, evt);
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerPickUp(final EntityItemPickupEvent evt) {
        final EntityItem entityItem = evt.getItem();
        final EntityPlayer player = evt.getEntityPlayer();
        for (final ItemStack stack : player.func_184193_aE()) {
            if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                final NBTTagList list = TagUtil.getTraitsTagList(stack);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                    if (trait != null && trait instanceof IArmorTrait) {
                        ((IArmorTrait)trait).onItemPickup(stack, entityItem, evt);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerHeal(final LivingHealEvent evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer) {
            float newAmount;
            final float amount = newAmount = evt.getAmount();
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            newAmount = ((IArmorTrait)trait).onHeal(stack, player, amount, newAmount, evt);
                        }
                    }
                }
            }
            evt.setAmount(Math.max(0.0f, newAmount));
        }
    }
    
    @SubscribeEvent
    public void playerHurt(final LivingHurtEvent evt) {
        if (evt.getSource() instanceof EntityDamageSource && ((EntityDamageSource)evt.getSource()).func_180139_w()) {
            return;
        }
        if (evt.getEntity() instanceof EntityPlayer) {
            float newDamage;
            final float damage = newDamage = evt.getAmount();
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            newDamage = ((IArmorTrait)trait).onHurt(stack, player, evt.getSource(), damage, newDamage, evt);
                        }
                    }
                }
            }
            evt.setAmount(Math.max(newDamage, damage * 0.2f));
        }
    }
    
    @SubscribeEvent
    public void playerKnockback(final LivingKnockBackEvent evt) {
        if (evt.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            ((IArmorTrait)trait).onKnockback(stack, player, evt);
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerFall(final LivingFallEvent evt) {
        if (evt.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            ((IArmorTrait)trait).onFalling(stack, player, evt);
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerDamaged(final LivingDamageEvent evt) {
        if (evt.getSource() instanceof EntityDamageSource && ((EntityDamageSource)evt.getSource()).func_180139_w()) {
            return;
        }
        if (evt.getEntity() instanceof EntityPlayer) {
            float newDamage;
            final float damage = newDamage = evt.getAmount();
            final EntityPlayer player = (EntityPlayer)evt.getEntity();
            for (final ItemStack stack : player.func_184193_aE()) {
                if (stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack)) {
                    final NBTTagList list = TagUtil.getTraitsTagList(stack);
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                        if (trait != null && trait instanceof IArmorTrait) {
                            newDamage = ((IArmorTrait)trait).onDamaged(stack, player, evt.getSource(), damage, newDamage, evt);
                        }
                    }
                }
            }
            evt.setAmount(Math.max(newDamage, damage * 0.2f));
        }
    }
    
    @SubscribeEvent
    public void onRepair(final ArmoryEvent.OnRepair event) {
        final ItemStack armor = event.itemStack;
        final NBTTagList list = TagUtil.getTraitsTagList(armor);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
            if (trait != null) {
                trait.onRepair(armor, event.amount);
            }
        }
    }
}
