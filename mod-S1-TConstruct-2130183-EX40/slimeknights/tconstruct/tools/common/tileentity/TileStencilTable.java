// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.tileentity;

import net.minecraftforge.items.IItemHandlerModifiable;
import slimeknights.tconstruct.common.config.Config;
import slimeknights.tconstruct.tools.TinkerTools;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.tools.common.client.GuiStencilTable;
import net.minecraft.client.gui.inventory.GuiContainer;
import slimeknights.tconstruct.tools.common.inventory.ContainerStencilTable;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import slimeknights.tconstruct.shared.inventory.ConfigurableInvWrapperCapability;
import slimeknights.mantle.common.IInventoryGui;
import slimeknights.tconstruct.shared.tileentity.TileTable;

public class TileStencilTable extends TileTable implements IInventoryGui
{
    public TileStencilTable() {
        super("gui.stenciltable.name", 1);
        this.itemHandler = (IItemHandlerModifiable)new ConfigurableInvWrapperCapability((IInventory)this, false, false);
    }
    
    public Container createContainer(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (Container)new ContainerStencilTable(inventoryplayer, this);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer createGui(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiStencilTable(inventoryplayer, world, pos, this);
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack itemstack) {
        return itemstack.func_77973_b() == TinkerTools.pattern && (Config.reuseStencil || !itemstack.func_77942_o());
    }
}
