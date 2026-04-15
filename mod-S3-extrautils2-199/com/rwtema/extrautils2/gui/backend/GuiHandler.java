// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketClientToServer;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    private static final TIntObjectHashMap<IDynamicHandler> customDynamicGuiMap;
    
    public static int register(final String name, final IDynamicHandler handler) {
        final int id = name.hashCode() | Integer.MIN_VALUE;
        if (GuiHandler.customDynamicGuiMap.containsKey(id)) {
            throw new RuntimeException("Duplicate id: " + id + " - " + GuiHandler.customDynamicGuiMap.get(id) + " - (adding " + handler + ")");
        }
        GuiHandler.customDynamicGuiMap.put(id, (Object)handler);
        return id;
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (GuiHandler.customDynamicGuiMap.containsKey(ID)) {
            return ((IDynamicHandler)GuiHandler.customDynamicGuiMap.get(ID)).getDynamicContainer(ID, player, world, x, y, z);
        }
        if (ID == -1) {
            final ItemStack heldItem = player.func_184614_ca();
            if (StackHelper.isNull(heldItem)) {
                return null;
            }
            final Item item = heldItem.func_77973_b();
            if (item instanceof IGuiHandler) {
                return ((IGuiHandler)item).getServerGuiElement(ID, player, world, x, y, z);
            }
            if (item instanceof IDynamicHandler) {
                return ((IDynamicHandler)item).getDynamicContainer(ID, player, world, x, y, z);
            }
        }
        else {
            final BlockPos pos = new BlockPos(x, y, z);
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof IGuiHandler) {
                return ((IGuiHandler)tileEntity).getServerGuiElement(ID, player, world, x, y, z);
            }
            if (tileEntity instanceof IDynamicHandler) {
                return ((IDynamicHandler)tileEntity).getDynamicContainer(ID, player, world, x, y, z);
            }
            final IBlockState state = world.func_180495_p(pos);
            if (state instanceof IGuiHandler) {
                return ((IGuiHandler)state).getServerGuiElement(ID, player, world, x, y, z);
            }
            if (state instanceof IDynamicHandler) {
                return ((IDynamicHandler)state).getDynamicContainer(ID, player, world, x, y, z);
            }
            final Block block = state.func_177230_c();
            if (block instanceof IGuiHandler) {
                return ((IGuiHandler)block).getServerGuiElement(ID, player, world, x, y, z);
            }
            if (block instanceof IDynamicHandler) {
                return ((IDynamicHandler)block).getDynamicContainer(ID, player, world, x, y, z);
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (GuiHandler.customDynamicGuiMap.containsKey(ID)) {
            return new DynamicGui(((IDynamicHandler)GuiHandler.customDynamicGuiMap.get(ID)).getDynamicContainer(ID, player, world, x, y, z));
        }
        if (ID == -1) {
            final ItemStack heldItem = player.func_184614_ca();
            if (StackHelper.isNull(heldItem)) {
                return null;
            }
            final Item item = heldItem.func_77973_b();
            if (item instanceof IGuiHandler) {
                return ((IGuiHandler)item).getClientGuiElement(ID, player, world, x, y, z);
            }
            if (item instanceof IDynamicHandler) {
                return new DynamicGui(((IDynamicHandler)item).getDynamicContainer(ID, player, world, x, y, z));
            }
        }
        else {
            final BlockPos pos = new BlockPos(x, y, z);
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof IGuiHandler) {
                return ((IGuiHandler)tileEntity).getClientGuiElement(ID, player, world, x, y, z);
            }
            if (tileEntity instanceof IDynamicHandler) {
                return new DynamicGui(((IDynamicHandler)tileEntity).getDynamicContainer(ID, player, world, x, y, z));
            }
            final IBlockState state = world.func_180495_p(pos);
            if (state instanceof IGuiHandler) {
                return ((IGuiHandler)state).getClientGuiElement(ID, player, world, x, y, z);
            }
            if (state instanceof IDynamicHandler) {
                return new DynamicGui(((IDynamicHandler)state).getDynamicContainer(ID, player, world, x, y, z));
            }
            final Block block = state.func_177230_c();
            if (block instanceof IGuiHandler) {
                return ((IGuiHandler)block).getClientGuiElement(ID, player, world, x, y, z);
            }
            if (block instanceof IDynamicHandler) {
                return new DynamicGui(((IDynamicHandler)block).getDynamicContainer(ID, player, world, x, y, z));
            }
        }
        return null;
    }
    
    static {
        customDynamicGuiMap = new TIntObjectHashMap();
    }
    
    @NetworkHandler.XUPacket
    public static class PacketOpenGui extends XUPacketClientToServer
    {
        int id;
        private EntityPlayer player;
        
        public PacketOpenGui() {
        }
        
        public PacketOpenGui(final int id) {
            this.id = id;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeInt(this.id);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.id = this.readInt();
            this.player = player;
        }
        
        @Override
        public Runnable doStuffServer() {
            return new Runnable() {
                @Override
                public void run() {
                    PacketOpenGui.this.player.openGui((Object)ExtraUtils2.instance, PacketOpenGui.this.id, PacketOpenGui.this.player.field_70170_p, 0, 0, 0);
                }
            };
        }
    }
}
