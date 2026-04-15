// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.combatmaid;

import java.util.List;
import net.minecraft.client.resources.I18n;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.client.model.ModelArmorCombatMaid;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.entity.SharedMonsterAttributes;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidArmor;

public class ItemCombatMaidArmor extends ItemCosmeticMaidArmor
{
    static ItemStack[] armorset;
    
    public ItemCombatMaidArmor(final EntityEquipmentSlot type, final String name) {
        super(type, name, ExtraBotanyAPI.orichalcosArmorMaterial);
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot.toString()).hashCode(), 0L);
        final boolean night = ItemNBTHelper.getBoolean(stack, "isnight", false);
        if (slot == this.field_77881_a) {
            attrib.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(uuid, "Combatmaid modifier " + this.type, this.getArmorDisplay(null, new ItemStack((Item)this), this.type.func_188454_b()) / 20.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(uuid, "Combatmaid modifier " + this.type, night ? 15.0 : 5.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "Combatmaid modifier " + this.type, night ? 0.30000001192092896 : 0.0, 1));
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Combatmaid modifier " + this.type, night ? 1.0 : 0.0, 1));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(uuid, "Combatmaid modifier " + this.type, night ? 0.20000000298023224 : 0.0, 1));
        }
        return attrib;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, (ModelBiped)new ModelArmorCombatMaid(slot));
        return this.models.get(slot);
    }
    
    @Override
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return "extrabotany:textures/model/armor_combatmaid.png";
    }
    
    @Override
    public ItemStack[] getArmorSetStacks() {
        if (ItemCombatMaidArmor.armorset == null) {
            ItemCombatMaidArmor.armorset = new ItemStack[] { new ItemStack(ModItems.cmhelm), new ItemStack(ModItems.cmchest), new ItemStack(ModItems.cmleg), new ItemStack(ModItems.cmboot) };
        }
        return ItemCombatMaidArmor.armorset;
    }
    
    @Override
    public boolean hasArmorSetItem(final EntityPlayer player, final int i) {
        if (player == null || player.field_71071_by == null || player.field_71071_by.field_70460_b == null) {
            return false;
        }
        final ItemStack stack = (ItemStack)player.field_71071_by.field_70460_b.get(3 - i);
        if (stack.func_190926_b()) {
            return false;
        }
        switch (i) {
            case 0: {
                return stack.func_77973_b() == ModItems.cmhelm || stack.func_77973_b() == ModItems.cmhelmrevealing;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.cmchest || stack.func_77973_b() == ModItems.cmchestdarkened;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.cmleg;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.cmboot;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getArmorSetName() {
        return I18n.func_135052_a("extrabotany.armorset.combatmaid.name", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.combatmaid.desc0", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.combatmaid.desc1", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.combatmaid.desc2", new Object[0]), list);
    }
}
