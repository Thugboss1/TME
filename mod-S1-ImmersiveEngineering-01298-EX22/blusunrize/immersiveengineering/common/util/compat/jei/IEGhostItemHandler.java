// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageSetGhostSlots;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.awt.Rectangle;
import blusunrize.immersiveengineering.common.gui.ContainerIEBase;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.inventory.Slot;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import blusunrize.immersiveengineering.client.gui.GuiIEContainerBase;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class IEGhostItemHandler implements IGhostIngredientHandler<GuiIEContainerBase>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final GuiIEContainerBase gui, final I ingredient, final boolean doStart) {
        if (ingredient instanceof ItemStack) {
            final ImmutableList.Builder<IGhostIngredientHandler.Target<I>> builder = (ImmutableList.Builder<IGhostIngredientHandler.Target<I>>)ImmutableList.builder();
            for (final Slot s : gui.field_147002_h.field_75151_b) {
                if (s instanceof IESlot.Ghost) {
                    builder.add((Object)new GhostSlotTarget((IESlot.Ghost)s, gui));
                }
            }
            return (List<IGhostIngredientHandler.Target<I>>)builder.build();
        }
        return (List<IGhostIngredientHandler.Target<I>>)ImmutableList.of();
    }
    
    public void onComplete() {
    }
    
    private static class GhostSlotTarget implements IGhostIngredientHandler.Target<ItemStack>
    {
        final IESlot.Ghost slot;
        final GuiIEContainerBase gui;
        final ContainerIEBase<?> container;
        Rectangle area;
        int lastGuiLeft;
        int lastGuiTop;
        
        public GhostSlotTarget(final IESlot.Ghost slot, final GuiIEContainerBase gui) {
            this.slot = slot;
            this.container = (ContainerIEBase)gui.field_147002_h;
            this.gui = gui;
            this.initRectangle();
        }
        
        private void initRectangle() {
            this.area = new Rectangle(this.gui.getGuiLeft() + this.slot.field_75223_e, this.gui.getGuiTop() + this.slot.field_75221_f, 16, 16);
            this.lastGuiLeft = this.gui.getGuiLeft();
            this.lastGuiTop = this.gui.getGuiTop();
        }
        
        public Rectangle getArea() {
            if (this.lastGuiLeft != this.gui.getGuiLeft() || this.lastGuiTop != this.gui.getGuiTop()) {
                this.initRectangle();
            }
            return this.area;
        }
        
        public void accept(final ItemStack ingredient) {
            final Int2ObjectMap<ItemStack> change = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
            change.put(this.slot.field_75222_d, (Object)ingredient);
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageSetGhostSlots(change));
        }
    }
}
