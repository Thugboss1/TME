// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.ISpeciesType;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.DefaultBeeListener;
import forestry.apiculture.gui.ContainerAlvearySieve;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.GuiAlvearySieve;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.core.inventory.IInventoryAdapter;
import forestry.apiculture.blocks.BlockAlvearyType;
import forestry.apiculture.inventory.InventoryAlvearySieve;
import forestry.api.apiculture.IBeeListener;
import forestry.api.multiblock.IAlvearyComponent;

public class TileAlvearySieve extends TileAlveary implements IAlvearyComponent.BeeListener
{
    private final IBeeListener beeListener;
    private final InventoryAlvearySieve inventory;
    
    public TileAlvearySieve() {
        super(BlockAlvearyType.SIEVE);
        this.inventory = new InventoryAlvearySieve(this);
        this.beeListener = new AlvearySieveBeeListener(this.inventory);
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return this.inventory;
    }
    
    public ISlotPickupWatcher getCrafter() {
        return this.inventory;
    }
    
    @Override
    public IBeeListener getBeeListener() {
        return this.beeListener;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiAlvearySieve(player.field_71071_by, this);
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerAlvearySieve(player.field_71071_by, this);
    }
    
    static class AlvearySieveBeeListener extends DefaultBeeListener
    {
        private final InventoryAlvearySieve inventory;
        
        public AlvearySieveBeeListener(final InventoryAlvearySieve inventory) {
            this.inventory = inventory;
        }
        
        @Override
        public boolean onPollenRetrieved(final IIndividual pollen) {
            if (!this.inventory.canStorePollen()) {
                return false;
            }
            final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(pollen);
            final ItemStack pollenStack = speciesRoot.getMemberStack(pollen, EnumGermlingType.POLLEN);
            if (!pollenStack.func_190926_b()) {
                this.inventory.storePollenStack(pollenStack);
                return true;
            }
            return false;
        }
    }
}
