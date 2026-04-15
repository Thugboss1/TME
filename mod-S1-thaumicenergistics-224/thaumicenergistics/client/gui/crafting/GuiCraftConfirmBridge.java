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
import appeng.core.localization.GuiText;
import java.util.function.Predicate;
import java.util.Objects;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import thaumicenergistics.part.PartArcaneTerminal;
import appeng.client.gui.implementations.GuiCraftConfirm;

public class GuiCraftConfirmBridge extends GuiCraftConfirm
{
    private PartArcaneTerminal part;
    
    public GuiCraftConfirmBridge(final InventoryPlayer inventoryPlayer, final PartArcaneTerminal part) {
        super(inventoryPlayer, (ITerminalHost)part);
        this.part = part;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.removeIf(Objects::isNull);
        this.field_146292_n.add(new GuiButton(0, this.field_147003_i + 6, this.field_147009_r + this.field_147000_g - 25, 50, 20, GuiText.Cancel.getLocal()));
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        if (btn.field_146126_j.equals(GuiText.Cancel.getLocal())) {
            PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.ARCANE_TERMINAL, this.part.getLocation().getPos(), this.part.side));
            return;
        }
        super.func_146284_a(btn);
        if (btn.field_146126_j.equals(GuiText.Start.getLocal())) {
            PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.ARCANE_TERMINAL, this.part.getLocation().getPos(), this.part.side));
        }
    }
}
