// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.terrasteel;

import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.model.armor.ModelArmorTerrasteel;
import net.minecraft.client.model.ModelBiped;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.equipment.armor.manasteel.ItemManasteelArmor;

public class ItemTerrasteelArmor extends ItemManasteelArmor
{
    private static ItemStack[] armorset;
    
    public ItemTerrasteelArmor(final EntityEquipmentSlot type, final String name) {
        super(type, name, BotaniaAPI.terrasteelArmorMaterial);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, new ModelArmorTerrasteel(slot));
        return this.models.get(slot);
    }
    
    @Override
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return ConfigHandler.enableArmorModels ? "botania:textures/model/armor_terrasteel.png" : ((slot == EntityEquipmentSlot.CHEST) ? "botania:textures/model/terrasteel_1.png" : "botania:textures/model/terrasteel_0.png");
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77667_c(stack) + slot.toString()).hashCode(), 0L);
        if (slot == this.field_77881_a) {
            multimap.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(uuid, "Terrasteel modifier " + this.type, this.field_77879_b / 20.0, 0));
        }
        return multimap;
    }
    
    @Override
    public ItemStack[] getArmorSetStacks() {
        if (ItemTerrasteelArmor.armorset == null) {
            ItemTerrasteelArmor.armorset = new ItemStack[] { new ItemStack(ModItems.terrasteelHelm), new ItemStack(ModItems.terrasteelChest), new ItemStack(ModItems.terrasteelLegs), new ItemStack(ModItems.terrasteelBoots) };
        }
        return ItemTerrasteelArmor.armorset;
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
                return stack.func_77973_b() == ModItems.terrasteelHelm || stack.func_77973_b() == ModItems.terrasteelHelmRevealing;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.terrasteelChest;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.terrasteelLegs;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.terrasteelBoots;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getArmorSetName() {
        return I18n.func_135052_a("botania.armorset.terrasteel.name", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.terrasteel.desc0", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.terrasteel.desc1", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.terrasteel.desc2", new Object[0]), list);
    }
}
