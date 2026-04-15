// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.crafting;

import java.io.IOException;
import thaumicenergistics.network.packets.PacketOpenGUI;
import thaumicenergistics.init.ModGUIs;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketCraftRequest;
import appeng.core.localization.GuiText;
import net.minecraft.client.gui.GuiButton;
import appeng.client.gui.widgets.GuiTabButton;
import thaumicenergistics.api.ThEApi;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import appeng.api.storage.ITerminalHost;
import appeng.client.gui.widgets.GuiNumberBox;
import thaumicenergistics.part.PartArcaneTerminal;
import net.minecraft.entity.player.EntityPlayer;
import appeng.client.gui.implementations.GuiCraftAmount;

public class GuiCraftAmountBridge extends GuiCraftAmount
{
    private EntityPlayer player;
    private PartArcaneTerminal part;
    private GuiNumberBox craftAmount;
    
    public GuiCraftAmountBridge(final EntityPlayer player, final PartArcaneTerminal part) {
        super(player.field_71071_by, (ITerminalHost)part);
        this.player = player;
        this.part = part;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.craftAmount = (GuiNumberBox)ReflectionHelper.getPrivateValue((Class)GuiCraftAmount.class, (Object)this, new String[] { "amountToCraft" });
        if (this.craftAmount == null) {
            throw new RuntimeException("Failed to get private value amountToCraft");
        }
        final ItemStack icon = ThEApi.instance().items().arcaneTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (!icon.func_190926_b()) {
            this.field_146292_n.add(new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, icon, icon.func_82833_r(), this.field_146296_j));
        }
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        if (btn.field_146126_j.equals(GuiText.Next.getLocal()) || btn.field_146126_j.equals(GuiText.Start.getLocal())) {
            PacketHandler.sendToServer((IMessage)new PacketCraftRequest(Integer.parseInt(this.craftAmount.func_146179_b()), func_146272_n()));
            return;
        }
        final String name = ThEApi.instance().lang().itemArcaneTerminal().getLocalizedKey(new Object[0]);
        if (btn instanceof GuiTabButton && ((GuiTabButton)btn).getMessage().equals(name)) {
            PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.ARCANE_TERMINAL, this.part.getLocation().getPos(), this.part.side));
            return;
        }
        super.func_146284_a(btn);
    }
}
