// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemArmorTooltip extends ItemArmor
{
    public ItemArmorTooltip(final ItemArmor.ArmorMaterial armorMaterial, final int renderIndex, final EntityEquipmentSlot equipmentSlot) {
        super(armorMaterial, renderIndex, equipmentSlot);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        ItemTooltip.addOptionalTooltip(stack, tooltip);
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
}
