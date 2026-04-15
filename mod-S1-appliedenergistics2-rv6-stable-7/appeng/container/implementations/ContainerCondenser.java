// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.Settings;
import appeng.util.Platform;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotOutput;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.config.CondenserOutput;
import appeng.container.guisync.GuiSync;
import appeng.tile.misc.TileCondenser;
import appeng.container.interfaces.IProgressProvider;
import appeng.container.AEBaseContainer;

public class ContainerCondenser extends AEBaseContainer implements IProgressProvider
{
    private final TileCondenser condenser;
    @GuiSync(0)
    public long requiredEnergy;
    @GuiSync(1)
    public long storedPower;
    @GuiSync(2)
    public CondenserOutput output;
    
    public ContainerCondenser(final InventoryPlayer ip, final TileCondenser condenser) {
        super(ip, condenser, null);
        this.requiredEnergy = 0L;
        this.storedPower = 0L;
        this.output = CondenserOutput.TRASH;
        this.condenser = condenser;
        final IItemHandler inv = condenser.getInternalInventory();
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.TRASH, inv, 0, 51, 52, ip));
        this.func_75146_a(new SlotOutput(inv, 1, 105, 52, -1));
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.STORAGE_COMPONENT, inv, 2, 101, 26, ip).setStackLimit(1));
        this.bindPlayerInventory(ip, 0, 115);
    }
    
    @Override
    public void func_75142_b() {
        if (Platform.isServer()) {
            final double maxStorage = this.condenser.getStorage();
            final double requiredEnergy = this.condenser.getRequiredPower();
            this.requiredEnergy = ((requiredEnergy == 0.0) ? ((long)(int)maxStorage) : ((long)(int)Math.min(requiredEnergy, maxStorage)));
            this.storedPower = (int)this.condenser.getStoredPower();
            this.setOutput((CondenserOutput)this.condenser.getConfigManager().getSetting(Settings.CONDENSER_OUTPUT));
        }
        super.func_75142_b();
    }
    
    @Override
    public int getCurrentProgress() {
        return (int)this.storedPower;
    }
    
    @Override
    public int getMaxProgress() {
        return (int)this.requiredEnergy;
    }
    
    public CondenserOutput getOutput() {
        return this.output;
    }
    
    private void setOutput(final CondenserOutput output) {
        this.output = output;
    }
}
