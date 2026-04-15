// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.DistancePredicate;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.critereon.ItemPredicate;

public class PlayerPredicate extends EntityPredicateExtended
{
    public static final PlayerPredicate ANY;
    private final String gamestage;
    private final ItemPredicate mainhand;
    private final ItemPredicate offhand;
    private final ItemPredicate feet;
    private final ItemPredicate legs;
    private final ItemPredicate chest;
    private final ItemPredicate head;
    private final String UUID;
    private final InventoryPredicate inventory;
    
    public PlayerPredicate(final ResourceLocation type, final DistancePredicate distance, final LocationPredicate location, final MobEffectsPredicate effects, final NBTPredicate nbt, final ScoreBoardPredicate score, @Nullable final String name, @Nullable final String gamestage, @Nullable final ItemPredicate mainhand, @Nullable final ItemPredicate offhand, @Nullable final ItemPredicate feet, @Nullable final ItemPredicate legs, @Nullable final ItemPredicate chest, @Nullable final ItemPredicate head, @Nullable final String UUID, final InventoryPredicate inventory) {
        super(type, distance, location, effects, nbt, score, name);
        this.gamestage = gamestage;
        this.mainhand = mainhand;
        this.offhand = offhand;
        this.feet = feet;
        this.legs = legs;
        this.chest = chest;
        this.head = head;
        this.UUID = UUID;
        this.inventory = inventory;
    }
    
    @Override
    public boolean func_192482_a(final EntityPlayerMP player, final Entity entity) {
        return this == PlayerPredicate.ANY || (this.inventory.test(player.field_71071_by) && (this.UUID == null || player.func_110124_au().toString().equals(this.UUID)) && (this.gamestage == null || GameStageHelper.hasStage((EntityPlayer)player, this.gamestage)) && (this.mainhand != null || player.func_184582_a(EntityEquipmentSlot.MAINHAND) == ItemStack.field_190927_a) && (this.mainhand == null || this.mainhand.func_192493_a(player.func_184582_a(EntityEquipmentSlot.MAINHAND))) && (this.offhand != null || player.func_184582_a(EntityEquipmentSlot.OFFHAND) == ItemStack.field_190927_a) && (this.offhand == null || this.offhand.func_192493_a(player.func_184582_a(EntityEquipmentSlot.OFFHAND))) && (this.feet != null || player.func_184582_a(EntityEquipmentSlot.FEET) == ItemStack.field_190927_a) && (this.feet == null || this.feet.func_192493_a(player.func_184582_a(EntityEquipmentSlot.FEET))) && (this.legs != null || player.func_184582_a(EntityEquipmentSlot.LEGS) == ItemStack.field_190927_a) && (this.legs == null || this.legs.func_192493_a(player.func_184582_a(EntityEquipmentSlot.LEGS))) && (this.chest != null || player.func_184582_a(EntityEquipmentSlot.CHEST) == ItemStack.field_190927_a) && (this.chest == null || this.chest.func_192493_a(player.func_184582_a(EntityEquipmentSlot.CHEST))) && (this.head != null || player.func_184582_a(EntityEquipmentSlot.HEAD) == ItemStack.field_190927_a) && (this.head == null || this.head.func_192493_a(player.func_184582_a(EntityEquipmentSlot.HEAD))) && super.func_192482_a(player, entity));
    }
    
    static {
        ANY = new PlayerPredicate(null, DistancePredicate.field_193423_a, LocationPredicate.field_193455_a, MobEffectsPredicate.field_193473_a, NBTPredicate.field_193479_a, ScoreBoardPredicate.ANY, null, null, new ItemPredicate(), new ItemPredicate(), new ItemPredicate(), new ItemPredicate(), new ItemPredicate(), new ItemPredicate(), null, InventoryPredicate.ANY);
    }
}
