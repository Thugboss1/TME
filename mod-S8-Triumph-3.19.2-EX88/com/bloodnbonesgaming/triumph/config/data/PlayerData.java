// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.advancements.critereon.EntityPredicate;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.advancements.critereon.DistancePredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/PlayerData", classExplaination = "These are the functions which can be called on an PlayerData object.")
public class PlayerData extends EntityData
{
    private String gamestage;
    private ItemPredicate mainhand;
    private ItemPredicate offhand;
    private ItemPredicate feet;
    private ItemPredicate legs;
    private ItemPredicate chest;
    private ItemPredicate head;
    private InventoryData inventory;
    private String UUID;
    
    public PlayerData() {
        this.gamestage = null;
        this.mainhand = ItemPredicate.field_192495_a;
        this.offhand = ItemPredicate.field_192495_a;
        this.feet = ItemPredicate.field_192495_a;
        this.legs = ItemPredicate.field_192495_a;
        this.chest = ItemPredicate.field_192495_a;
        this.head = ItemPredicate.field_192495_a;
        this.inventory = new InventoryData();
        this.UUID = null;
    }
    
    @Override
    public PlayerPredicate buildPredicate() throws Exception {
        final InventoryPredicate inventory = this.inventory.buildPredicate();
        final DistancePredicate distance = this.distance.buildDistancePredicate();
        final LocationPredicateExtended location = this.locationData.buildLocationPredicate();
        if (this.entityType == null && distance == DistancePredicate.field_193423_a && location == LocationPredicateExtended.ANY && this.scoreboard == ScoreBoardPredicate.ANY && this.name == null && this.gamestage == null && this.mainhand == ItemPredicate.field_192495_a && this.offhand == ItemPredicate.field_192495_a && this.feet == ItemPredicate.field_192495_a && this.legs == ItemPredicate.field_192495_a && this.chest == ItemPredicate.field_192495_a && this.head == ItemPredicate.field_192495_a && inventory == InventoryPredicate.ANY && this.UUID == null) {
            return PlayerPredicate.ANY;
        }
        return new PlayerPredicate(this.entityType, this.distance.buildDistancePredicate(), this.locationData.buildLocationPredicate(), MobEffectsPredicate.field_193473_a, NBTPredicate.field_193479_a, this.scoreboard, this.name, this.gamestage, this.mainhand, this.offhand, this.feet, this.legs, this.chest, this.head, this.UUID, this.inventory.buildPredicate());
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "gamestage", notes = "Sets the required gamestage for the player.")
    public void setGamestage(final String stage) {
        this.gamestage = stage;
    }
    
    @ScriptMethodDocumentation(args = "String, ItemBlockData", usage = "slot, item", notes = "Sets the required item for the provided equipment slot. Slot options are \"mainhand\", \"offhand\", \"feet\", \"legs\", \"chest\", \"head\".")
    public void setEquipmentSlot(final String slot, final ItemBlockData data) throws Exception {
        final String lowerCase = slot.toLowerCase();
        switch (lowerCase) {
            case "mainhand": {
                this.mainhand = data.buildItemPredicate();
                break;
            }
            case "offhand": {
                this.offhand = data.buildItemPredicate();
                break;
            }
            case "feet": {
                this.feet = data.buildItemPredicate();
                break;
            }
            case "legs": {
                this.legs = data.buildItemPredicate();
                break;
            }
            case "chest": {
                this.chest = data.buildItemPredicate();
                break;
            }
            case "head": {
                this.head = data.buildItemPredicate();
                break;
            }
            default: {
                throw new Exception(slot + " is not an equipment slot!");
            }
        }
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "slot", notes = "Requires the provided slot be empty. Slot options are \"mainhand\", \"offhand\", \"feet\", \"legs\", \"chest\", \"head\".")
    public void setEquipmentSlotEmpty(final String slot) throws Exception {
        final String lowerCase = slot.toLowerCase();
        switch (lowerCase) {
            case "mainhand": {
                this.mainhand = null;
                break;
            }
            case "offhand": {
                this.offhand = null;
                break;
            }
            case "feet": {
                this.feet = null;
                break;
            }
            case "legs": {
                this.legs = null;
                break;
            }
            case "chest": {
                this.chest = null;
                break;
            }
            case "head": {
                this.head = null;
                break;
            }
            default: {
                throw new Exception(slot + " is not an equipment slot!");
            }
        }
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the InventoryData object for the player")
    public InventoryData getInventoryData() {
        return this.inventory;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "UUID", notes = "Sets the required UUID for the player.")
    public void setUUID(final String UUID) {
        this.UUID = UUID;
    }
}
