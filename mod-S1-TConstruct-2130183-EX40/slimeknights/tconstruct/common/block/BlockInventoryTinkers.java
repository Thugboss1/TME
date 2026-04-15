// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.common.block;

import slimeknights.tconstruct.TConstruct;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import slimeknights.mantle.block.BlockInventory;

public abstract class BlockInventoryTinkers extends BlockInventory
{
    protected BlockInventoryTinkers(final Material material) {
        super(material);
    }
    
    protected boolean openGui(final EntityPlayer player, final World world, final BlockPos pos) {
        player.openGui((Object)TConstruct.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return true;
    }
}
