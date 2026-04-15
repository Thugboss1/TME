// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.api.arboriculture.ArboricultureCapabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.utils.ItemTooltipUtil;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import forestry.core.CreativeTabForestry;
import net.minecraft.inventory.EntityEquipmentSlot;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemArmor;

public class ItemArmorNaturalist extends ItemArmor implements IItemModelRegister
{
    public ItemArmorNaturalist() {
        super(ItemArmor.ArmorMaterial.LEATHER, 0, EntityEquipmentSlot.HEAD);
        this.func_77656_e(100);
        this.func_77637_a(CreativeTabForestry.tabForestry);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "forestry:textures/items/naturalist_armor_1.png";
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    public boolean func_82816_b_(final ItemStack itemstack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        ItemTooltipUtil.addInformation(stack, world, tooltip, advanced);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ICapabilityProvider() {
            public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
                return capability == ArboricultureCapabilities.ARMOR_NATURALIST && ItemArmorNaturalist.this.field_77881_a == EntityEquipmentSlot.HEAD;
            }
            
            public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
                if (capability == ArboricultureCapabilities.ARMOR_NATURALIST && ItemArmorNaturalist.this.field_77881_a == EntityEquipmentSlot.HEAD) {
                    return (T)capability.getDefaultInstance();
                }
                return null;
            }
        };
    }
}
