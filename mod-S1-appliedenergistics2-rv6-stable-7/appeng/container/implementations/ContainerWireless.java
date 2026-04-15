// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.core.AEConfig;
import net.minecraft.inventory.Slot;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.container.slot.SlotRestrictedInput;
import appeng.tile.networking.TileWireless;
import appeng.container.AEBaseContainer;

public class ContainerWireless extends AEBaseContainer
{
    private final TileWireless wirelessTerminal;
    private final SlotRestrictedInput boosterSlot;
    @GuiSync(1)
    public long range;
    @GuiSync(2)
    public long drain;
    
    public ContainerWireless(final InventoryPlayer ip, final TileWireless te) {
        super(ip, te, null);
        this.range = 0L;
        this.drain = 0L;
        this.wirelessTerminal = te;
        this.func_75146_a(this.boosterSlot = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.RANGE_BOOSTER, this.wirelessTerminal.getInternalInventory(), 0, 80, 47, this.getInventoryPlayer()));
        this.bindPlayerInventory(ip, 0, 84);
    }
    
    @Override
    public void func_75142_b() {
        final int boosters = this.boosterSlot.func_75211_c().func_190926_b() ? 0 : this.boosterSlot.func_75211_c().func_190916_E();
        this.setRange((long)(10.0 * AEConfig.instance().wireless_getMaxRange(boosters)));
        this.setDrain((long)(100.0 * AEConfig.instance().wireless_getPowerDrain(boosters)));
        super.func_75142_b();
    }
    
    public long getRange() {
        return this.range;
    }
    
    private void setRange(final long range) {
        this.range = range;
    }
    
    public long getDrain() {
        return this.drain;
    }
    
    private void setDrain(final long drain) {
        this.drain = drain;
    }
}
