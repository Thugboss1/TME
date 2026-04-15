// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.manaweave;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import vazkii.botania.client.core.proxy.ClientProxy;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.model.armor.ModelArmorManaweave;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.equipment.armor.manasteel.ItemManasteelArmor;

public class ItemManaweaveArmor extends ItemManasteelArmor
{
    private static ItemStack[] armorset;
    
    public ItemManaweaveArmor(final EntityEquipmentSlot type, final String name) {
        super(type, name, BotaniaAPI.manaweaveArmorMaterial);
        this.func_185043_a(new ResourceLocation("botania", "holiday"), (stack, worldIn, entityIn) -> ClientProxy.jingleTheBells ? 1.0f : 0.0f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, new ModelArmorManaweave(slot));
        return this.models.get(slot);
    }
    
    @Override
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return ConfigHandler.enableArmorModels ? (ClientProxy.jingleTheBells ? "botania:textures/model/armor_manaweave_holiday.png" : "botania:textures/model/armor_manaweave.png") : ((slot == EntityEquipmentSlot.LEGS) ? "botania:textures/model/manaweave_1.png" : "botania:textures/model/manaweave_0.png");
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public String func_77667_c(final ItemStack stack) {
        String name = super.func_77667_c(stack);
        if (ClientProxy.jingleTheBells) {
            name = name.replaceAll("manaweave", "santaweave");
        }
        return name;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 22) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @Override
    public ItemStack[] getArmorSetStacks() {
        if (ItemManaweaveArmor.armorset == null) {
            ItemManaweaveArmor.armorset = new ItemStack[] { new ItemStack(ModItems.manaweaveHelm), new ItemStack(ModItems.manaweaveChest), new ItemStack(ModItems.manaweaveLegs), new ItemStack(ModItems.manaweaveBoots) };
        }
        return ItemManaweaveArmor.armorset;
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
                return stack.func_77973_b() == ModItems.manaweaveHelm;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.manaweaveChest;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.manaweaveLegs;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.manaweaveBoots;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getArmorSetName() {
        return I18n.func_135052_a("botania.armorset.manaweave.name", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformationAfterShift(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        if (ClientProxy.jingleTheBells) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.santaweaveInfo", new Object[0]), list);
            this.addStringToTooltip("", list);
        }
        super.addInformationAfterShift(stack, world, list, flags);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.manaweave.desc0", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.manaweave.desc1", new Object[0]), list);
    }
}
