// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileMinChest extends XUTile implements IDynamicHandler
{
    IItemHandler HANDLER;
    
    public TileMinChest() {
        this.HANDLER = this.registerNBT("item", (IItemHandler)new SingleStackHandler() {
            @Override
            protected void onContentsChanged() {
                TileMinChest.this.func_70296_d();
            }
        });
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerMiniChest(this, player);
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.HANDLER;
    }
    
    public static class ContainerMiniChest extends DynamicContainerTile
    {
        public ContainerMiniChest(final TileMinChest tile, final EntityPlayer player) {
            super(tile);
            this.addTitle(XU2Entries.miniChest.newStack().func_82833_r());
            this.crop();
            this.addWidget(new WidgetSlotItemHandler(tile.HANDLER, 0, 76, this.height + 4));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
