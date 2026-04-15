// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.inventory.IContainerListener;
import java.util.List;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerLiquidTanks<T extends TileEntity & ILiquidTankTile> extends ContainerTile<T> implements IContainerLiquidTanks
{
    private final ContainerLiquidTanksHelper<T> helper;
    
    protected ContainerLiquidTanks(final T tile, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        super(tile, playerInventory, xInv, yInv);
        this.helper = new ContainerLiquidTanksHelper<T>(tile);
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
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        this.tile.getTankManager().sendTankUpdate(this, this.field_75149_d);
    }
    
    public void func_75132_a(final IContainerListener crafting) {
        super.func_75132_a(crafting);
        this.tile.getTankManager().containerAdded(this, crafting);
    }
    
    public void func_75134_a(final EntityPlayer entityPlayer) {
        super.func_75134_a(entityPlayer);
        this.tile.getTankManager().containerRemoved(this);
    }
    
    @Override
    public IFluidTank getTank(final int slot) {
        return this.tile.getTankManager().getTank(slot);
    }
}
