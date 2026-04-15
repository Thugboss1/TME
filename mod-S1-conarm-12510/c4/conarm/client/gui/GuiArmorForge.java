// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import c4.conarm.common.tileentities.TileArmorStation;
import c4.conarm.common.tileentities.TileArmorForge;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiArmorForge extends GuiArmorStation
{
    public GuiArmorForge(final InventoryPlayer player, final World world, final BlockPos pos, final TileArmorForge tile) {
        super(player, world, pos, tile);
        this.metal();
    }
}
