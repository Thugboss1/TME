// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui;

import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.api.climate.IClimateTransformer;
import net.minecraft.inventory.IContainerListener;
import java.util.List;
import net.minecraft.inventory.Container;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotLiquidIn;
import forestry.core.climate.ClimateStateHelper;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.gui.ContainerLiquidTanksHelper;
import forestry.api.climate.IClimateState;
import forestry.core.gui.IGuiSelectable;
import forestry.core.gui.IContainerLiquidTanks;
import forestry.climatology.tiles.TileHabitatFormer;
import forestry.core.gui.ContainerTile;

public class ContainerHabitatFormer extends ContainerTile<TileHabitatFormer> implements IContainerLiquidTanks, IGuiSelectable
{
    static final int REQUEST_ID_CIRCLE = 0;
    static final int REQUEST_ID_RANGE = 1;
    private IClimateState previousState;
    private IClimateState previousTarget;
    private IClimateState previousDefault;
    private int previousRange;
    private boolean previousCircular;
    private final ContainerLiquidTanksHelper<TileHabitatFormer> helper;
    
    public ContainerHabitatFormer(final InventoryPlayer playerInventory, final TileHabitatFormer tile) {
        super(tile, playerInventory, 8, 151);
        this.previousState = ClimateStateHelper.INSTANCE.absent();
        this.previousTarget = ClimateStateHelper.INSTANCE.absent();
        this.previousDefault = ClimateStateHelper.INSTANCE.absent();
        this.helper = new ContainerLiquidTanksHelper<TileHabitatFormer>(tile);
        this.func_75146_a(new SlotLiquidIn((T)tile, 0, 129, 38));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        boolean guiNeedsUpdate = false;
        final IClimateTransformer transformer = ((TileHabitatFormer)this.tile).getTransformer();
        final IClimateState state = transformer.getCurrent();
        if (!this.previousState.equals(state)) {
            this.previousState = state;
            guiNeedsUpdate = true;
        }
        final IClimateState target = transformer.getTarget();
        if (!this.previousTarget.equals(target)) {
            this.previousTarget = target;
            guiNeedsUpdate = true;
        }
        final IClimateState defaultState = transformer.getDefault();
        if (!this.previousDefault.equals(defaultState)) {
            this.previousDefault = defaultState;
            guiNeedsUpdate = true;
        }
        final int range = transformer.getRange();
        if (range != this.previousRange) {
            this.previousRange = range;
            guiNeedsUpdate = true;
        }
        final boolean circular = transformer.isCircular();
        if (circular != this.previousCircular) {
            this.previousCircular = circular;
            guiNeedsUpdate = true;
        }
        if (guiNeedsUpdate) {
            final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
            this.sendPacketToListeners(packet);
        }
        ((TileHabitatFormer)this.tile).getTankManager().sendTankUpdate(this, this.field_75149_d);
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        final IClimateTransformer transformer = ((TileHabitatFormer)this.tile).getTransformer();
        switch (primary) {
            case 0: {
                transformer.setCircular(secondary == 1);
                break;
            }
            case 1: {
                transformer.setRange(secondary);
                break;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handlePipetteClickClient(final int slot, final EntityPlayer player) {
        this.helper.handlePipetteClickClient(slot, player);
    }
    
    @Override
    public void handlePipetteClick(final int slot, final EntityPlayerMP player) {
        this.helper.handlePipetteClick(slot, player);
    }
    
    public void func_75132_a(final IContainerListener crafting) {
        super.func_75132_a(crafting);
        ((TileHabitatFormer)this.tile).getTankManager().containerAdded(this, crafting);
    }
    
    public void func_75134_a(final EntityPlayer entityPlayer) {
        super.func_75134_a(entityPlayer);
        ((TileHabitatFormer)this.tile).getTankManager().containerRemoved(this);
    }
    
    @Override
    public IFluidTank getTank(final int slot) {
        return ((TileHabitatFormer)this.tile).getTankManager().getTank(slot);
    }
}
