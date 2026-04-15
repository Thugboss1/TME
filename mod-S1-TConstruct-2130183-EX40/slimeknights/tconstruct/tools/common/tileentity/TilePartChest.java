// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.tileentity;

import slimeknights.tconstruct.library.tools.IToolPart;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.tools.common.client.GuiPartChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import slimeknights.tconstruct.tools.common.inventory.ContainerPartChest;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.mantle.common.IInventoryGui;

public class TilePartChest extends TileTinkerChest implements IInventoryGui
{
    public TilePartChest() {
        super("gui.partchest.name");
    }
    
    public Container createContainer(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (Container)new ContainerPartChest(inventoryplayer, this);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer createGui(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiPartChest(inventoryplayer, world, pos, this);
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack itemstack) {
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            if (ItemStack.func_179545_c(itemstack, this.func_70301_a(i)) && ItemStack.func_77970_a(itemstack, this.func_70301_a(i))) {
                return i == slot;
            }
        }
        return itemstack.func_77973_b() instanceof IToolPart;
    }
}
