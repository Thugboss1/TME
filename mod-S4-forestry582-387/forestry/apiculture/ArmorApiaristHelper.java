// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.apiculture.ApicultureCapabilities;
import forestry.api.apiculture.IArmorApiarist;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IArmorApiaristHelper;

public class ArmorApiaristHelper implements IArmorApiaristHelper
{
    @Override
    public boolean isArmorApiarist(final ItemStack stack, final EntityLivingBase entity, final String cause, final boolean doProtect) {
        if (stack.func_190926_b()) {
            return false;
        }
        final Item item = stack.func_77973_b();
        IArmorApiarist armorApiarist;
        if (item instanceof IArmorApiarist) {
            armorApiarist = (IArmorApiarist)item;
        }
        else {
            if (!stack.hasCapability((Capability)ApicultureCapabilities.ARMOR_APIARIST, (EnumFacing)null)) {
                return false;
            }
            armorApiarist = (IArmorApiarist)stack.getCapability((Capability)ApicultureCapabilities.ARMOR_APIARIST, (EnumFacing)null);
        }
        return armorApiarist != null && armorApiarist.protectEntity(entity, stack, cause, doProtect);
    }
    
    @Override
    public int wearsItems(final EntityLivingBase entity, final String cause, final boolean doProtect) {
        int count = 0;
        for (final ItemStack armorItem : entity.func_184209_aF()) {
            if (this.isArmorApiarist(armorItem, entity, cause, doProtect)) {
                ++count;
            }
        }
        return count;
    }
}
