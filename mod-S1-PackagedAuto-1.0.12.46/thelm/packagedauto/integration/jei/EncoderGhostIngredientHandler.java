// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketSetItemStack;
import thelm.packagedauto.network.PacketHandler;
import net.minecraft.client.gui.GuiScreen;
import java.awt.Rectangle;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.client.gui.inventory.GuiContainer;
import thelm.packagedauto.slot.SlotFalseCopy;
import thelm.packagedauto.container.ContainerEncoder;
import java.util.List;
import thelm.packagedauto.client.gui.GuiEncoder;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class EncoderGhostIngredientHandler implements IGhostIngredientHandler<GuiEncoder>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final GuiEncoder gui, final I ingredient, final boolean doStart) {
        final ItemStack stack = wrapStack(ingredient);
        if (!stack.func_190926_b()) {
            return (List)((ContainerEncoder)gui.container).field_75151_b.stream().filter(s -> s instanceof SlotFalseCopy).map(s -> new SlotTarget(s, getSlotArea(gui, s))).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }
    
    public void onComplete() {
    }
    
    private static Rectangle getSlotArea(final GuiContainer gui, final Slot slot) {
        return new Rectangle(gui.getGuiLeft() + slot.field_75223_e, gui.getGuiTop() + slot.field_75221_f, 16, 16);
    }
    
    private static ItemStack wrapStack(final Object ingredient) {
        if (ingredient instanceof ItemStack) {
            return (ItemStack)ingredient;
        }
        return ItemStack.field_190927_a;
    }
    
    private static class SlotTarget<I> implements IGhostIngredientHandler.Target<I>
    {
        private final Slot slot;
        private final Rectangle area;
        
        private SlotTarget(final Slot slot, final Rectangle area) {
            this.slot = slot;
            this.area = area;
        }
        
        public Rectangle getArea() {
            return this.area;
        }
        
        public void accept(final I ingredient) {
            final ItemStack stack = wrapStack(ingredient);
            if (!stack.func_190926_b()) {
                PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSetItemStack((short)this.slot.field_75222_d, stack));
            }
        }
    }
}
