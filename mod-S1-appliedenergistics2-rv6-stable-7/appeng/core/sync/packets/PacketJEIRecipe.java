// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.util.prioritylist.IPartitionList;
import appeng.api.storage.IMEMonitor;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import appeng.util.inv.WrapperInvItemHandler;
import appeng.util.helpers.ItemHandlerUtil;
import appeng.util.inv.IInventoryDestination;
import appeng.util.inv.AdaptorItemHandler;
import appeng.api.config.Actionable;
import net.minecraft.world.World;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.util.Platform;
import appeng.util.item.AEItemStack;
import appeng.api.config.SecurityPermissions;
import appeng.items.storage.ItemViewCell;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGridCache;
import appeng.api.networking.storage.IStorageGrid;
import appeng.helpers.IContainerCraftingPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import appeng.core.sync.AppEngPacket;

public class PacketJEIRecipe extends AppEngPacket
{
    private ItemStack[][] recipe;
    
    public PacketJEIRecipe(final ByteBuf stream) throws IOException {
        final ByteArrayInputStream bytes = this.getPacketByteArray(stream);
        bytes.skip(stream.readerIndex());
        final NBTTagCompound comp = CompressedStreamTools.func_74796_a((InputStream)bytes);
        if (comp != null) {
            this.recipe = new ItemStack[9][];
            for (int x = 0; x < this.recipe.length; ++x) {
                final NBTTagList list = comp.func_150295_c("#" + x, 10);
                if (list.func_74745_c() > 0) {
                    this.recipe[x] = new ItemStack[list.func_74745_c()];
                    for (int y = 0; y < list.func_74745_c(); ++y) {
                        this.recipe[x][y] = new ItemStack(list.func_150305_b(y));
                    }
                }
            }
        }
    }
    
    public PacketJEIRecipe(final NBTTagCompound recipe) throws IOException {
        final ByteBuf data = Unpooled.buffer();
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        final DataOutputStream outputStream = new DataOutputStream(bytes);
        data.writeInt(this.getPacketID());
        CompressedStreamTools.func_74799_a(recipe, (OutputStream)outputStream);
        data.writeBytes(bytes.toByteArray());
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final EntityPlayerMP pmp = (EntityPlayerMP)player;
        final Container con = pmp.field_71070_bA;
        if (!(con instanceof IContainerCraftingPacket)) {
            return;
        }
        final IContainerCraftingPacket cct = (IContainerCraftingPacket)con;
        final IGridNode node = cct.getNetworkNode();
        if (node == null) {
            return;
        }
        final IGrid grid = node.getGrid();
        if (grid == null) {
            return;
        }
        final IStorageGrid inv = grid.getCache(IStorageGrid.class);
        final IEnergyGrid energy = grid.getCache(IEnergyGrid.class);
        final ISecurityGrid security = grid.getCache(ISecurityGrid.class);
        final ICraftingGrid crafting = grid.getCache(ICraftingGrid.class);
        final IItemHandler craftMatrix = cct.getInventoryByName("crafting");
        final IItemHandler playerInventory = cct.getInventoryByName("player");
        if (inv != null && this.recipe != null && security != null) {
            final IMEMonitor<IAEItemStack> storage = inv.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            final IPartitionList<IAEItemStack> filter = ItemViewCell.createFilter(cct.getViewCells());
            for (int x = 0; x < craftMatrix.getSlots(); ++x) {
                ItemStack currentItem = craftMatrix.getStackInSlot(x);
                if (!currentItem.func_190926_b()) {
                    final ItemStack newItem = this.canUseInSlot(x, currentItem);
                    if (newItem != currentItem && security.hasPermission(player, SecurityPermissions.INJECT)) {
                        final IAEItemStack in = AEItemStack.fromItemStack(currentItem);
                        final IAEItemStack out = cct.useRealItems() ? Platform.poweredInsert(energy, storage, in, cct.getActionSource()) : null;
                        if (out != null) {
                            currentItem = out.createItemStack();
                        }
                        else {
                            currentItem = ItemStack.field_190927_a;
                        }
                    }
                }
                if (currentItem.func_190926_b() && this.recipe[x] != null) {
                    for (int y = 0; y < this.recipe[x].length && currentItem.func_190926_b(); ++y) {
                        final IAEItemStack request = AEItemStack.fromItemStack(this.recipe[x][y]);
                        if (request != null) {
                            if ((filter == null || filter.isListed(request)) && security.hasPermission(player, SecurityPermissions.EXTRACT)) {
                                request.setStackSize(1L);
                                IAEItemStack out;
                                if (cct.useRealItems()) {
                                    out = Platform.poweredExtraction(energy, storage, request, cct.getActionSource());
                                }
                                else if (!crafting.getCraftingFor(request, null, 0, null).isEmpty()) {
                                    out = request;
                                }
                                else {
                                    out = storage.extractItems(request, Actionable.SIMULATE, cct.getActionSource());
                                }
                                if (out != null) {
                                    currentItem = out.createItemStack();
                                }
                            }
                            if (currentItem.func_190926_b()) {
                                final AdaptorItemHandler ad = new AdaptorItemHandler(playerInventory);
                                if (cct.useRealItems()) {
                                    currentItem = ad.removeItems(1, this.recipe[x][y], null);
                                }
                                else {
                                    currentItem = ad.simulateRemove(1, this.recipe[x][y], null);
                                }
                            }
                        }
                    }
                }
                ItemHandlerUtil.setStackInSlot(craftMatrix, x, currentItem);
            }
            con.func_75130_a((IInventory)new WrapperInvItemHandler(craftMatrix));
        }
    }
    
    private ItemStack canUseInSlot(final int slot, final ItemStack is) {
        if (this.recipe[slot] != null) {
            for (final ItemStack option : this.recipe[slot]) {
                if (is.func_77969_a(option)) {
                    return is;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
}
