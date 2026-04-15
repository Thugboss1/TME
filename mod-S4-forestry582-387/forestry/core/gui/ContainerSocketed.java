// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.circuits.ISocketable;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerSocketed<T extends TileEntity & ISocketable> extends ContainerTile<T> implements IContainerSocketed
{
    private final ContainerSocketedHelper<T> helper;
    
    protected ContainerSocketed(final T tile, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        super(tile, playerInventory, xInv, yInv);
        this.helper = new ContainerSocketedHelper<T>(tile);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleChipsetClick(final int slot) {
        this.helper.handleChipsetClick(slot);
    }
    
    @Override
    public void handleChipsetClickServer(final int slot, final EntityPlayerMP player, final ItemStack itemstack) {
        this.helper.handleChipsetClickServer(slot, player, itemstack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleSolderingIronClick(final int slot) {
        this.helper.handleSolderingIronClick(slot);
    }
    
    @Override
    public void handleSolderingIronClickServer(final int slot, final EntityPlayerMP player, final ItemStack itemstack) {
        this.helper.handleSolderingIronClickServer(slot, player, itemstack);
    }
}
