// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.elementium;

import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.model.armor.ModelArmorElementium;
import net.minecraft.client.model.ModelBiped;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IPixieSpawner;
import vazkii.botania.common.item.equipment.armor.manasteel.ItemManasteelArmor;

public abstract class ItemElementiumArmor extends ItemManasteelArmor implements IPixieSpawner
{
    static ItemStack[] armorset;
    
    public ItemElementiumArmor(final EntityEquipmentSlot type, final String name) {
        super(type, name, BotaniaAPI.elementiumArmorMaterial);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, new ModelArmorElementium(slot));
        return this.models.get(slot);
    }
    
    @Override
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return ConfigHandler.enableArmorModels ? "botania:textures/model/armor_elementium.png" : ((slot == EntityEquipmentSlot.LEGS) ? "botania:textures/model/elementium_1.png" : "botania:textures/model/elementium_0.png");
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 7) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @Override
    public ItemStack[] getArmorSetStacks() {
        if (ItemElementiumArmor.armorset == null) {
            ItemElementiumArmor.armorset = new ItemStack[] { new ItemStack(ModItems.elementiumHelm), new ItemStack(ModItems.elementiumChest), new ItemStack(ModItems.elementiumLegs), new ItemStack(ModItems.elementiumBoots) };
        }
        return ItemElementiumArmor.armorset;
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
                return stack.func_77973_b() == ModItems.elementiumHelm || stack.func_77973_b() == ModItems.elementiumHelmRevealing;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.elementiumChest;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.elementiumLegs;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.elementiumBoots;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getArmorSetName() {
        return I18n.func_135052_a("botania.armorset.elementium.name", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        super.addArmorSetDescription(stack, list);
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.elementium.desc", new Object[0]), list);
    }
}
