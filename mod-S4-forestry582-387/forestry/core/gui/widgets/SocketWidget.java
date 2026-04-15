// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import forestry.core.circuits.ISolderingIron;
import forestry.core.circuits.ItemCircuitBoard;
import forestry.core.gui.IContainerSocketed;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import forestry.core.utils.ItemTooltipUtil;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.circuits.ISocketable;

public class SocketWidget extends Widget
{
    private final ISocketable tile;
    private final int slot;
    private final ToolTip toolTip;
    
    public SocketWidget(final WidgetManager manager, final int xPos, final int yPos, final ISocketable tile, final int slot) {
        super(manager, xPos, yPos);
        this.toolTip = new ToolTip(250) {
            @SideOnly(Side.CLIENT)
            @Override
            public void refresh() {
                SocketWidget.this.toolTip.clear();
                final ItemStack stack = SocketWidget.this.tile.getSocket(SocketWidget.this.slot);
                if (!stack.func_190926_b()) {
                    SocketWidget.this.toolTip.add(ItemTooltipUtil.getInformation(stack));
                    SocketWidget.this.toolTip.add(TextFormatting.ITALIC + Translator.translateToLocal("for.gui.socket.remove"));
                }
                else {
                    SocketWidget.this.toolTip.add(Translator.translateToLocal("for.gui.emptysocket"));
                }
            }
        };
        this.tile = tile;
        this.slot = slot;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        final ItemStack socketStack = this.tile.getSocket(this.slot);
        if (!socketStack.func_190926_b()) {
            Minecraft.func_71410_x().func_175599_af().func_175042_a(socketStack, startX + this.xPos, startY + this.yPos);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return this.toolTip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        final ItemStack itemstack = this.manager.minecraft.field_71439_g.field_71071_by.func_70445_o();
        if (itemstack.func_190926_b()) {
            return;
        }
        final Item held = itemstack.func_77973_b();
        final Container container = this.manager.gui.field_147002_h;
        if (!(container instanceof IContainerSocketed)) {
            return;
        }
        final IContainerSocketed containerSocketed = (IContainerSocketed)container;
        if (held instanceof ItemCircuitBoard) {
            containerSocketed.handleChipsetClick(this.slot);
        }
        else if (held instanceof ISolderingIron) {
            containerSocketed.handleSolderingIronClick(this.slot);
        }
    }
}
