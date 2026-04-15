// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.crafting;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerWorkbench;

public class ContainerCraftingHalo extends ContainerWorkbench
{
    public ContainerCraftingHalo(final InventoryPlayer playerInv, final World world) {
        super(playerInv, world, BlockPos.field_177992_a);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return true;
    }
}
