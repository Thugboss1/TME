// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import li.cil.scannable.common.config.Settings;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public abstract class AbstractItemScannerModule extends Item
{
    AbstractItemScannerModule() {
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, (List)tooltip, flag);
        if (!Settings.useEnergy()) {
            return;
        }
        if (stack.func_190926_b()) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        final int cost = ItemScanner.getModuleEnergyCost((EntityPlayer)mc.field_71439_g, stack);
        if (cost <= 0) {
            return;
        }
        tooltip.add(I18n.func_135052_a("tooltip.scannable.module.energy_cost", new Object[] { cost }));
    }
}
