// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import appeng.core.localization.GuiText;
import appeng.api.config.FuzzyMode;
import appeng.api.config.StorageFilter;
import appeng.api.config.AccessRestriction;
import appeng.api.config.ActionItems;
import appeng.api.config.Settings;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.container.implementations.ContainerStorageBus;
import appeng.parts.misc.PartStorageBus;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.client.gui.widgets.GuiImgButton;

public class GuiStorageBus extends GuiUpgradeable
{
    private GuiImgButton rwMode;
    private GuiImgButton storageFilter;
    private GuiTabButton priority;
    private GuiImgButton partition;
    private GuiImgButton clear;
    
    public GuiStorageBus(final InventoryPlayer inventoryPlayer, final PartStorageBus te) {
        super(new ContainerStorageBus(inventoryPlayer, te));
        this.field_147000_g = 251;
    }
    
    @Override
    protected void addButtons() {
        this.clear = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.ACTIONS, ActionItems.CLOSE);
        this.partition = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 28, Settings.ACTIONS, ActionItems.WRENCH);
        this.rwMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 48, Settings.ACCESS, AccessRestriction.READ_WRITE);
        this.storageFilter = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 68, Settings.STORAGE_FILTER, StorageFilter.EXTRACTABLE_ONLY);
        this.fuzzyMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 88, Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.field_146292_n.add(this.priority = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, 66, GuiText.Priority.getLocal(), this.field_146296_j));
        this.field_146292_n.add(this.storageFilter);
        this.field_146292_n.add(this.fuzzyMode);
        this.field_146292_n.add(this.rwMode);
        this.field_146292_n.add(this.partition);
        this.field_146292_n.add(this.clear);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.StorageBus.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        if (this.fuzzyMode != null) {
            this.fuzzyMode.set(this.cvb.getFuzzyMode());
        }
        if (this.storageFilter != null) {
            this.storageFilter.set(((ContainerStorageBus)this.cvb).getStorageFilter());
        }
        if (this.rwMode != null) {
            this.rwMode.set(((ContainerStorageBus)this.cvb).getReadWriteMode());
        }
    }
    
    @Override
    protected String getBackground() {
        return "guis/storagebus.png";
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        try {
            if (btn == this.partition) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("StorageBus.Action", "Partition"));
            }
            else if (btn == this.clear) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("StorageBus.Action", "Clear"));
            }
            else if (btn == this.priority) {
                NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
            }
            else if (btn == this.rwMode) {
                NetworkHandler.instance().sendToServer(new PacketConfigButton(this.rwMode.getSetting(), backwards));
            }
            else if (btn == this.storageFilter) {
                NetworkHandler.instance().sendToServer(new PacketConfigButton(this.storageFilter.getSetting(), backwards));
            }
        }
        catch (final IOException e) {
            AELog.debug(e);
        }
    }
}
