// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import vazkii.botania.client.core.proxy.ClientProxy;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.GuiScreen;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania", value = { Side.CLIENT })
public class CorporeaInputHandler
{
    public static Supplier<ItemStack> jeiPanelSupplier;
    public static Predicate<GuiScreen> supportedGuiFilter;
    
    @SubscribeEvent
    public static void buttonPressed(final GuiScreenEvent.KeyboardInputEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e == null || !CorporeaInputHandler.supportedGuiFilter.test(mc.field_71462_r) || Keyboard.getEventKey() != ClientProxy.CORPOREA_REQUEST.func_151463_i() || !Keyboard.getEventKeyState() || Keyboard.isRepeatEvent() || TileCorporeaIndex.InputHandler.getNearbyIndexes((EntityPlayer)mc.field_71439_g).isEmpty()) {
            return;
        }
        final ItemStack stack = getStackUnderMouse();
        if (stack != null && !stack.func_190926_b()) {
            int count = 1;
            final int max = stack.func_77976_d();
            if (GuiScreen.func_146272_n()) {
                count = max;
                if (GuiScreen.func_146271_m()) {
                    count /= 4;
                }
            }
            else if (GuiScreen.func_146271_m()) {
                count = max / 2;
            }
            if (count > 0) {
                final String name = CorporeaHelper.stripControlCodes(stack.func_82833_r());
                final String full = count + " " + name;
                mc.field_71456_v.func_146158_b().func_146239_a(full);
                mc.field_71439_g.func_71165_d(full);
                event.setCanceled(true);
            }
        }
    }
    
    private static ItemStack getStackUnderMouse() {
        final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
        if (screen instanceof GuiContainer) {
            final Slot slotUnderMouse = ((GuiContainer)screen).getSlotUnderMouse();
            if (slotUnderMouse != null) {
                return slotUnderMouse.func_75211_c();
            }
        }
        return CorporeaInputHandler.jeiPanelSupplier.get();
    }
    
    static {
        CorporeaInputHandler.jeiPanelSupplier = (() -> ItemStack.field_190927_a);
        CorporeaInputHandler.supportedGuiFilter = (gui -> gui instanceof GuiContainer);
    }
}
