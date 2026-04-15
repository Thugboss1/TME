// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.crafting;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketOpenGUI;
import thaumicenergistics.init.ModGUIs;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import thaumicenergistics.part.PartArcaneTerminal;
import appeng.container.implementations.ContainerCraftConfirm;

public class ContainerCraftConfirmBridge extends ContainerCraftConfirm
{
    private PartArcaneTerminal part;
    
    public ContainerCraftConfirmBridge(final InventoryPlayer ip, final PartArcaneTerminal te) {
        super(ip, (ITerminalHost)te);
        this.part = te;
    }
    
    public void startJob() {
        super.startJob();
        PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.ARCANE_TERMINAL, this.part.getLocation().getPos(), this.part.side));
    }
}
