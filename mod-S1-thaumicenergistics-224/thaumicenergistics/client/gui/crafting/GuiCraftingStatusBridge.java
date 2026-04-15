// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.crafting;

import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketOpenGUI;
import thaumicenergistics.init.ModGUIs;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.item.ItemStack;
import thaumicenergistics.api.ThEApi;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiTabButton;
import thaumicenergistics.part.PartArcaneTerminal;
import appeng.client.gui.implementations.GuiCraftingStatus;

public class GuiCraftingStatusBridge extends GuiCraftingStatus
{
    private PartArcaneTerminal part;
    private GuiTabButton backButton;
    
    public GuiCraftingStatusBridge(final InventoryPlayer inventoryPlayer, final PartArcaneTerminal part) {
        super(inventoryPlayer, (ITerminalHost)part);
        this.part = part;
        ReflectionHelper.setPrivateValue((Class)GuiCraftingStatus.class, (Object)this, (Object)ThEApi.instance().items().arcaneTerminal().maybeStack(1).orElse(ItemStack.field_190927_a), new String[] { "myIcon" });
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.backButton = (GuiTabButton)ReflectionHelper.getPrivateValue((Class)GuiCraftingStatus.class, (Object)this, new String[] { "originalGuiBtn" });
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        if (btn == this.backButton) {
            PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.ARCANE_TERMINAL, this.part.getLocation().getPos(), this.part.side));
            return;
        }
        super.func_146284_a(btn);
    }
}
