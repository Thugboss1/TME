// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public final class ItemScannerModuleBlockOreCommon extends AbstractItemScannerModuleBlock
{
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(I18n.func_135052_a("tooltip.scannable.module_ore_common", new Object[0]));
        super.func_77624_a(stack, world, tooltip, flag);
    }
}
