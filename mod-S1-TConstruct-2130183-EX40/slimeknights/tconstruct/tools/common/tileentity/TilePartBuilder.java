// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.tileentity;

import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.property.IUnlistedProperty;
import slimeknights.tconstruct.shared.block.BlockTable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPane;
import net.minecraft.item.ItemBlock;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.shared.block.PropertyTableItem;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.tools.common.client.GuiPartBuilder;
import net.minecraft.client.gui.inventory.GuiContainer;
import slimeknights.tconstruct.tools.common.inventory.ContainerPartBuilder;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import slimeknights.tconstruct.shared.inventory.ConfigurableInvWrapperCapability;
import slimeknights.mantle.common.IInventoryGui;
import slimeknights.tconstruct.shared.tileentity.TileTable;

public class TilePartBuilder extends TileTable implements IInventoryGui
{
    public TilePartBuilder() {
        super("gui.partbuilder.name", 4);
        this.itemHandler = (IItemHandlerModifiable)new ConfigurableInvWrapperCapability((IInventory)this, false, false);
    }
    
    public Container createContainer(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (Container)new ContainerPartBuilder(inventoryplayer, this);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer createGui(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiPartBuilder(inventoryplayer, world, pos, this);
    }
    
    @Override
    protected IExtendedBlockState setInventoryDisplay(final IExtendedBlockState state) {
        final PropertyTableItem.TableItems toDisplay = new PropertyTableItem.TableItems();
        final float c = 0.2125f;
        final float[] x = { c, -c, c, -c };
        final float[] y = { -c, -c, c, c };
        for (int i = 0; i < 4; ++i) {
            final ItemStack stackInSlot = this.func_70301_a(i);
            final PropertyTableItem.TableItem item = TileTable.getTableItem(stackInSlot, this.func_145831_w(), null);
            if (item != null) {
                final PropertyTableItem.TableItem tableItem = item;
                tableItem.x += x[i];
                final PropertyTableItem.TableItem tableItem2 = item;
                tableItem2.z += y[i];
                final PropertyTableItem.TableItem tableItem3 = item;
                tableItem3.s *= 0.46875f;
                if (stackInSlot.func_77973_b() instanceof ItemBlock && !(Block.func_149634_a(stackInSlot.func_77973_b()) instanceof BlockPane)) {
                    item.y = -(1.0f - item.s) / 2.0f;
                }
                toDisplay.items.add(item);
            }
        }
        return state.withProperty((IUnlistedProperty)BlockTable.INVENTORY, (Object)toDisplay);
    }
}
