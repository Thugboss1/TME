// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileLargishChest extends XUTile implements IDynamicHandler
{
    IItemHandler HANDLER;
    
    public TileLargishChest() {
        this.HANDLER = this.registerNBT("items", (IItemHandler)new ItemStackHandler(27));
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.HANDLER;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerLargishChest(this, player);
    }
    
    public static class ContainerLargishChest extends DynamicContainerTile
    {
        public ContainerLargishChest(final TileLargishChest tile, final EntityPlayer player) {
            super(tile);
            this.addTitle(tile);
            this.crop();
            for (int dy = 0; dy < 3; ++dy) {
                for (int dx = 0; dx < 9; ++dx) {
                    this.addWidget(new WidgetSlotItemHandler(tile.HANDLER, dy * 9 + dx, 4 + dx * 18, 18 + dy * 18));
                }
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
