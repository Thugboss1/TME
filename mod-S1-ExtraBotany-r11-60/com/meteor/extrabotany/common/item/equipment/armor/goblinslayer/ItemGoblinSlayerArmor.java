// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.goblinslayer;

import net.minecraft.client.resources.I18n;
import java.util.List;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.client.model.ModelArmorGoblinSlayerNew;
import net.minecraft.client.model.ModelBiped;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid.ItemCosmeticMaidArmor;

public class ItemGoblinSlayerArmor extends ItemCosmeticMaidArmor
{
    public static final String TAG_DAY = "isday";
    private static ItemStack[] armorset;
    
    public ItemGoblinSlayerArmor(final EntityEquipmentSlot type, final String name) {
        super(type, name, ExtraBotanyAPI.goblinslayerArmorMaterial);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, (ModelBiped)new ModelArmorGoblinSlayerNew(slot));
        return this.models.get(slot);
    }
    
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.1f : 0.0f;
    }
    
    @Override
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return "extrabotany:textures/model/armor_goblinslayernew.png";
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player) && world.func_72935_r()) {
            ItemNBTHelper.setBoolean(stack, "isday", true);
        }
        else {
            ItemNBTHelper.setBoolean(stack, "isday", false);
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot.toString()).hashCode(), 0L);
        final boolean night = ItemNBTHelper.getBoolean(stack, "isday", false);
        if (slot == this.field_77881_a) {
            attrib.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(uuid, "GoblinSlayer modifier " + this.type, night ? 0.5 : 0.0, 1));
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "GoblinSlayer modifier " + this.type, night ? 0.03999999910593033 : 0.0, 1));
        }
        return attrib;
    }
    
    @Override
    public ItemStack[] getArmorSetStacks() {
        if (ItemGoblinSlayerArmor.armorset == null) {
            ItemGoblinSlayerArmor.armorset = new ItemStack[] { new ItemStack(ModItems.gshelm), new ItemStack(ModItems.gschest), new ItemStack(ModItems.gsleg), new ItemStack(ModItems.gsboot) };
        }
        return ItemGoblinSlayerArmor.armorset;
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
                return stack.func_77973_b() == ModItems.gshelm;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.gschest;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.gsleg;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.gsboot;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.goblinslayer.desc0", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.goblinslayer.desc1", new Object[0]), list);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getArmorSetName() {
        return I18n.func_135052_a("extrabotany.armorset.goblinslayer.name", new Object[0]);
    }
}
