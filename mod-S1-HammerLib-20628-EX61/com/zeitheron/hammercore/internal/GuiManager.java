// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal;

import java.util.ArrayList;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.gui.IGuiCallback;
import java.util.List;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiManager implements IGuiHandler
{
    private static final List<IGuiCallback> callbacks;
    private static final int lastUsedBuiltintId = 2;
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID == 0) {
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            final TileSyncable syncable = WorldUtil.cast(te, TileSyncable.class);
            if (syncable != null) {
                return syncable.getServerGuiElement(player);
            }
        }
        if (GuiManager.callbacks.size() + 2 > ID) {
            final IGuiCallback c = GuiManager.callbacks.get(ID - 2);
            if (c != null) {
                return c.getServerGuiElement(player, world, new BlockPos(x, y, z));
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID == 0) {
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            final TileSyncable syncable = WorldUtil.cast(te, TileSyncable.class);
            if (syncable != null) {
                return syncable.getClientGuiElement(player);
            }
        }
        if (GuiManager.callbacks.size() + 2 > ID) {
            final IGuiCallback c = GuiManager.callbacks.get(ID - 2);
            if (c != null) {
                return c.getClientGuiElement(player, world, new BlockPos(x, y, z));
            }
        }
        return null;
    }
    
    public static void openGui(final EntityPlayer player, final TileSyncable tile) {
        if (player != null && tile != null && !player.field_70170_p.field_72995_K && tile.hasGui()) {
            FMLNetworkHandler.openGui(player, (Object)HammerCore.instance, 0, player.field_70170_p, tile.func_174877_v().func_177958_n(), tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p());
        }
    }
    
    public static void registerGuiCallback(final IGuiCallback callback) {
        callback.setGuiID(GuiManager.callbacks.size());
        GuiManager.callbacks.add(callback);
    }
    
    public static void openGuiCallback(final int callbackID, final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)HammerCore.instance, 2 + callbackID, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public static void openGuiCallback(final IGuiCallback callbackID, final EntityPlayer player, final World world, final BlockPos pos) {
        openGuiCallback(callbackID.getGuiID(), player, world, pos);
    }
    
    public static void openGuiCallback(final int callbackID, final EntityPlayer player, final WorldLocation loc) {
        openGuiCallback(callbackID, player, loc.getWorld(), loc.getPos());
    }
    
    public static void openGuiCallback(final IGuiCallback callbackID, final EntityPlayer player, final WorldLocation loc) {
        openGuiCallback(callbackID.getGuiID(), player, loc.getWorld(), loc.getPos());
    }
    
    static {
        callbacks = new ArrayList<IGuiCallback>(64);
    }
}
