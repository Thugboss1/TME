// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import forestry.core.ModuleCore;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import forestry.api.apiculture.ApicultureCapabilities;
import forestry.api.arboriculture.ArboricultureCapabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import net.minecraft.inventory.EntityEquipmentSlot;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemArmor;

public class ItemArmorApiarist extends ItemArmor implements IItemModelRegister
{
    public static final ItemArmor.ArmorMaterial APIARIST_ARMOR;
    
    public ItemArmorApiarist(final EntityEquipmentSlot equipmentSlotIn) {
        super(ItemArmorApiarist.APIARIST_ARMOR, 0, equipmentSlotIn);
        this.func_77637_a(Tabs.tabApiculture);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (stack != null && stack.func_77973_b() == ModuleApiculture.getItems().apiaristLegs) {
            return "forestry:textures/items/apiarist_armor_2.png";
        }
        return "forestry:textures/items/apiarist_armor_1.png";
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    public boolean func_82816_b_(final ItemStack itemstack) {
        return false;
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ICapabilityProvider() {
            public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
                if (capability == ArboricultureCapabilities.ARMOR_NATURALIST) {
                    return ItemArmorApiarist.this.field_77881_a == EntityEquipmentSlot.HEAD;
                }
                return capability == ApicultureCapabilities.ARMOR_APIARIST;
            }
            
            public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
                if (capability == ApicultureCapabilities.ARMOR_APIARIST) {
                    return (T)capability.getDefaultInstance();
                }
                if (capability == ArboricultureCapabilities.ARMOR_NATURALIST && ItemArmorApiarist.this.field_77881_a == EntityEquipmentSlot.HEAD) {
                    return (T)capability.getDefaultInstance();
                }
                return null;
            }
        };
    }
    
    static {
        APIARIST_ARMOR = EnumHelper.addArmorMaterial("APIARIST_ARMOR", "forestry:textures/items", 5, new int[] { 1, 2, 3, 1 }, 15, SoundEvents.field_187728_s, 0.0f).setRepairItem(ModuleCore.getItems().craftingMaterial.getWovenSilk());
    }
}
