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
import slimeknights.tconstruct.tools.common.client.GuiCraftingStation;
import net.minecraft.client.gui.inventory.GuiContainer;
import slimeknights.tconstruct.tools.common.inventory.ContainerCraftingStation;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.tconstruct.tools.common.inventory.CraftingStationItemHandler;
import slimeknights.mantle.common.IInventoryGui;
import slimeknights.tconstruct.shared.tileentity.TileTable;

public class TileCraftingStation extends TileTable implements IInventoryGui
{
    public TileCraftingStation() {
        super("gui.craftingstation.name", 9);
        this.itemHandler = (IItemHandlerModifiable)new CraftingStationItemHandler(this, true, false);
    }
    
    public Container createContainer(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (Container)new ContainerCraftingStation(inventoryplayer, this);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer createGui(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiCraftingStation(inventoryplayer, world, pos, this);
    }
    
    @Override
    protected IExtendedBlockState setInventoryDisplay(final IExtendedBlockState state) {
        final PropertyTableItem.TableItems toDisplay = new PropertyTableItem.TableItems();
        final float s = 0.125f;
        final float o = 0.1875f;
        for (int i = 0; i < 9; ++i) {
            final ItemStack itemStack = this.func_70301_a(i);
            final PropertyTableItem.TableItem item = TileTable.getTableItem(itemStack, this.func_145831_w(), null);
            if (item != null) {
                item.x = o - i % 3 * o;
                item.z = o - i / 3 * o;
                item.y = -0.5f + s / 32.0f;
                item.s = s;
                if (itemStack.func_77973_b() instanceof ItemBlock && !(Block.func_149634_a(itemStack.func_77973_b()) instanceof BlockPane)) {
                    item.y = -(1.0f - item.s) / 2.0f;
                }
                toDisplay.items.add(item);
            }
        }
        return state.withProperty((IUnlistedProperty)BlockTable.INVENTORY, (Object)toDisplay);
    }
}
