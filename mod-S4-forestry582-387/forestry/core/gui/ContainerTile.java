// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.energy.EnergyManager;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.tiles.TilePowered;
import forestry.core.network.packets.PacketGuiEnergy;
import forestry.core.tiles.IPowerHandler;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketErrorUpdate;
import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerTile<T extends TileEntity> extends ContainerForestry
{
    protected final T tile;
    @Nullable
    private ImmutableSet<IErrorState> previousErrorStates;
    private int previousEnergyManagerData;
    private int previousWorkCounter;
    private int previousTicksPerWorkCycle;
    
    protected ContainerTile(final T tile) {
        this.previousEnergyManagerData = 0;
        this.previousWorkCounter = 0;
        this.previousTicksPerWorkCycle = 0;
        this.tile = tile;
    }
    
    protected ContainerTile(final T tileForestry, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        this(tileForestry);
        this.addPlayerInventory(playerInventory, xInv, yInv);
    }
    
    @Override
    protected final boolean canAccess(final EntityPlayer player) {
        return true;
    }
    
    public final boolean func_75145_c(final EntityPlayer entityplayer) {
        return TileUtil.isUsableByPlayer(entityplayer, this.tile);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.tile instanceof IErrorLogicSource) {
            final IErrorLogicSource errorLogicSource = (IErrorLogicSource)this.tile;
            final ImmutableSet<IErrorState> errorStates = errorLogicSource.getErrorLogic().getErrorStates();
            if (this.previousErrorStates == null || !errorStates.equals((Object)this.previousErrorStates)) {
                final PacketErrorUpdate packet = new PacketErrorUpdate(this.tile, errorLogicSource);
                this.sendPacketToListeners(packet);
            }
            this.previousErrorStates = errorStates;
        }
        if (this.tile instanceof IPowerHandler) {
            final EnergyManager energyManager = ((IPowerHandler)this.tile).getEnergyManager();
            final int energyManagerData = energyManager.getEnergyStored();
            if (energyManagerData != this.previousEnergyManagerData) {
                final PacketGuiEnergy packet2 = new PacketGuiEnergy(this.field_75152_c, energyManagerData);
                this.sendPacketToListeners(packet2);
                this.previousEnergyManagerData = energyManagerData;
            }
        }
        if (this.tile instanceof TilePowered) {
            boolean guiNeedsUpdate = false;
            final TilePowered tilePowered = (TilePowered)this.tile;
            final int workCounter = tilePowered.getWorkCounter();
            if (workCounter != this.previousWorkCounter) {
                guiNeedsUpdate = true;
                this.previousWorkCounter = workCounter;
            }
            final int ticksPerWorkCycle = tilePowered.getTicksPerWorkCycle();
            if (ticksPerWorkCycle != this.previousTicksPerWorkCycle) {
                guiNeedsUpdate = true;
                this.previousTicksPerWorkCycle = ticksPerWorkCycle;
            }
            if (guiNeedsUpdate) {
                final PacketGuiUpdate packet3 = new PacketGuiUpdate((T)tilePowered);
                this.sendPacketToListeners(packet3);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onGuiEnergy(final int energyStored) {
        if (this.tile instanceof IPowerHandler) {
            final EnergyManager energyManager = ((IPowerHandler)this.tile).getEnergyManager();
            energyManager.setEnergyStored(energyStored);
        }
    }
}
