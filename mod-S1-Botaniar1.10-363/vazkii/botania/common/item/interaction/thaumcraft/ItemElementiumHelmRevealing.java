// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.interaction.thaumcraft;

import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import thaumcraft.api.items.IRevealer;
import thaumcraft.api.items.IGoggles;
import vazkii.botania.common.item.equipment.armor.elementium.ItemElementiumHelm;

@Optional.InterfaceList({ @Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.items.IGoggles", striprefs = true), @Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.items.IRevealer", striprefs = true) })
public class ItemElementiumHelmRevealing extends ItemElementiumHelm implements IGoggles, IRevealer
{
    public ItemElementiumHelmRevealing() {
        super("elementiumHelmReveal");
    }
    
    public boolean showNodes(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean showIngamePopups(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return ConfigHandler.enableArmorModels ? "botania:textures/model/armor_elementium.png" : "botania:textures/model/elementium_2.png";
    }
}
