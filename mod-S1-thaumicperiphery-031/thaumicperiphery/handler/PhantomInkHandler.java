// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import vazkii.botania.common.item.equipment.bauble.ItemBauble;
import thaumicperiphery.ThaumicPeriphery;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicperiphery", value = { Side.CLIENT })
public class PhantomInkHandler
{
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onTooltip(final ItemTooltipEvent event) {
        final ItemStack stack = event.getItemStack();
        if (ThaumicPeriphery.botaniaLoaded && stack.func_77942_o() && stack.func_77978_p().func_74764_b("phantomInk")) {
            if (stack.func_77973_b() instanceof ItemBauble) {
                return;
            }
            event.getToolTip().add(1, I18n.func_135052_a("botaniamisc.hasPhantomInk", new Object[0]).replaceAll("&", "§"));
        }
    }
}
