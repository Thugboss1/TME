// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.items;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.Container;
import forestry.core.gui.GuiNaturalistInventory;
import forestry.storage.gui.ContainerNaturalistBackpack;
import forestry.storage.inventory.ItemInventoryBackpackPaged;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import forestry.core.gui.IGuiHandlerItem;
import forestry.core.gui.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.storage.EnumBackpackType;
import forestry.api.storage.IBackpackDefinition;
import forestry.api.genetics.ISpeciesRoot;

public class ItemBackpackNaturalist extends ItemBackpack
{
    private final ISpeciesRoot speciesRoot;
    
    public ItemBackpackNaturalist(final ISpeciesRoot speciesRoot, final IBackpackDefinition definition) {
        super(definition, EnumBackpackType.NATURALIST);
        this.speciesRoot = speciesRoot;
    }
    
    @Override
    protected void openGui(final EntityPlayer entityplayer) {
        GuiHandler.openGui(entityplayer, this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int page) {
        final ItemInventoryBackpackPaged inventory = new ItemInventoryBackpackPaged(player, 125, heldItem, this);
        final ContainerNaturalistBackpack container = new ContainerNaturalistBackpack(player, inventory, page);
        return new GuiNaturalistInventory(this.speciesRoot, player, container, page, 5);
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int page) {
        final ItemInventoryBackpackPaged inventory = new ItemInventoryBackpackPaged(player, 125, heldItem, this);
        return new ContainerNaturalistBackpack(player, inventory, page);
    }
}
