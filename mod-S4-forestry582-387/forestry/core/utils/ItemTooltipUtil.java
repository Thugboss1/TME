// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Collections;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemTooltipUtil
{
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final String unlocalizedName = stack.func_77977_a();
        final String tooltipKey = unlocalizedName + ".tooltip";
        if (Translator.canTranslateToLocal(tooltipKey)) {
            final String tooltipInfo = Translator.translateToLocal(tooltipKey);
            final Minecraft minecraft = Minecraft.func_71410_x();
            final List<String> tooltipInfoWrapped = minecraft.field_71466_p.func_78271_c(tooltipInfo, 150);
            tooltip.addAll(tooltipInfoWrapped);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void addShiftInformation(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextFormatting.ITALIC.toString() + '<' + Translator.translateToLocal("for.gui.tooltip.tmi") + '>');
    }
    
    @SideOnly(Side.CLIENT)
    public static List<String> getInformation(final ItemStack stack) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final boolean advancedTooltips = minecraft.field_71474_y.field_82882_x;
        return getInformation(stack, (EntityPlayer)minecraft.field_71439_g, (ITooltipFlag)(advancedTooltips ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
    }
    
    @SideOnly(Side.CLIENT)
    public static List<String> getInformation(final ItemStack stack, final EntityPlayer player, final ITooltipFlag flag) {
        if (stack.func_190926_b()) {
            return Collections.emptyList();
        }
        final List<String> tooltip = stack.func_82840_a(player, flag);
        for (int i = 0; i < tooltip.size(); ++i) {
            if (i == 0) {
                tooltip.set(i, stack.func_77953_t().field_77937_e + tooltip.get(i));
            }
            else {
                tooltip.set(i, TextFormatting.GRAY + tooltip.get(i));
            }
        }
        return tooltip;
    }
}
