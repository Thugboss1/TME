// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client;

import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.tools.ToolCore;
import java.util.Set;
import slimeknights.tconstruct.tools.common.tileentity.TileToolStation;
import slimeknights.tconstruct.tools.common.tileentity.TileToolForge;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiToolForge extends GuiToolStation
{
    public GuiToolForge(final InventoryPlayer playerInv, final World world, final BlockPos pos, final TileToolForge tile) {
        super(playerInv, world, pos, tile);
        this.metal();
    }
    
    @Override
    public Set<ToolCore> getBuildableItems() {
        return TinkerRegistry.getToolForgeCrafting();
    }
}
