// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class BlockGuiHandler implements IGuiHandler
{
    private final Int2ObjectOpenHashMap<BlockGuiSupplier> map;
    
    public BlockGuiHandler() {
        this.map = (Int2ObjectOpenHashMap<BlockGuiSupplier>)new Int2ObjectOpenHashMap();
    }
    
    public void add(final BlockGuiSupplier h) {
        this.map.put(h.id, (Object)h);
    }
    
    @Nullable
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockGuiSupplier supplier = (BlockGuiSupplier)this.map.get(ID);
        if (supplier != null) {
            final TileEntity tileEntity = world.func_175625_s(new BlockPos(x, y, z));
            if (tileEntity != null) {
                return supplier.getContainer(player, tileEntity);
            }
        }
        return null;
    }
    
    @Nullable
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockGuiSupplier supplier = (BlockGuiSupplier)this.map.get(ID);
        if (supplier != null) {
            final TileEntity tileEntity = world.func_175625_s(new BlockPos(x, y, z));
            if (tileEntity != null) {
                final Container container = supplier.getContainer(player, tileEntity);
                return (container == null) ? null : supplier.getGui(container);
            }
        }
        return null;
    }
}
