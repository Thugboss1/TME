// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client.module;

import slimeknights.tconstruct.library.client.Icons;
import java.io.IOException;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import slimeknights.tconstruct.tools.common.network.PartCrafterSelectionPacket;
import net.minecraft.item.Item;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import slimeknights.tconstruct.tools.common.client.GuiButtonItem;
import slimeknights.tconstruct.library.client.CustomTextureCreator;
import slimeknights.tconstruct.library.tinkering.MaterialItem;
import slimeknights.tconstruct.library.tools.Pattern;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.client.gui.GuiMultiModule;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.client.GuiPartBuilder;
import net.minecraft.inventory.IInventory;

public class GuiButtonsPartCrafter extends GuiSideButtons
{
    private final IInventory patternChest;
    
    public GuiButtonsPartCrafter(final GuiPartBuilder parent, final Container container, final IInventory patternChest) {
        super(parent, container, 4, false);
        this.patternChest = patternChest;
    }
    
    public void updatePosition(final int parentX, final int parentY, final int parentSizeX, final int parentSizeY) {
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
        int index = 0;
        final List<ItemStack> patterns = Lists.newArrayList((Iterable)TinkerRegistry.getStencilTableCrafting());
        final ListIterator<ItemStack> iter = patterns.listIterator();
        while (iter.hasNext()) {
            final ItemStack pattern = iter.next();
            boolean found = false;
            for (int i = 0; i < this.patternChest.func_70302_i_(); ++i) {
                if (ItemStack.func_77989_b(pattern, this.patternChest.func_70301_a(i))) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                found = ItemStack.func_77989_b(pattern, this.parent.field_147002_h.func_75139_a(2).func_75211_c());
            }
            if (!found) {
                iter.remove();
            }
        }
        this.field_146292_n.clear();
        this.buttonCount = 0;
        for (final ItemStack stencil : patterns) {
            final Item part = Pattern.getPartFromTag(stencil);
            if (part != null) {
                if (!(part instanceof MaterialItem)) {
                    continue;
                }
                final ItemStack icon = ((MaterialItem)part).getItemstackWithMaterial(CustomTextureCreator.guiMaterial);
                final GuiButtonItem<ItemStack> button = new GuiButtonItem<ItemStack>(index++, -1, -1, icon, stencil);
                this.shiftButton(button, 0, 18);
                this.addSideButton(button);
            }
        }
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof GuiButtonItem) {
            final ItemStack pattern = (ItemStack)((GuiButtonItem)button).data;
            TinkerNetwork.sendToServer((AbstractPacket)new PartCrafterSelectionPacket(pattern));
        }
    }
    
    protected void shiftButton(final GuiButtonItem<ItemStack> button, final int xd, final int yd) {
        button.setGraphics(Icons.ICON_Button.shift(xd, yd), Icons.ICON_ButtonHover.shift(xd, yd), Icons.ICON_ButtonPressed.shift(xd, yd), Icons.ICON);
    }
}
