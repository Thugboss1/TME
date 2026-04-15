// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.capability;

import com.google.common.collect.Sets;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import mcp.mobius.waila.api.ITaggedList;
import com.google.common.base.Strings;
import mcp.mobius.waila.api.SpecialChars;
import net.minecraftforge.items.IItemHandlerModifiable;
import mcp.mobius.waila.utils.InventoryUtils;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.tileentity.TileEntityFurnace;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Set;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerInventory implements IWailaDataProvider
{
    static final IWailaDataProvider INSTANCE;
    private static final Set<String> INVENTORY_IGNORE;
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("capability.inventoryinfo") || accessor.getTileEntity() == null || accessor.getTileEntity().getClass() == TileEntityFurnace.class) {
            return currenttip;
        }
        if (accessor.getNBTData().func_74764_b("handler")) {
            final int handlerSize = accessor.getNBTData().func_74762_e("handlerSize");
            final ItemStackHandler itemHandler = new ItemStackHandler();
            itemHandler.setSize(handlerSize);
            InventoryUtils.populateInv((IItemHandlerModifiable)itemHandler, accessor.getNBTData().func_150295_c("handler", 10));
            String renderString = "";
            int drawnCount = 0;
            for (int i = 0; i < itemHandler.getSlots(); ++i) {
                final ItemStack stack = itemHandler.getStackInSlot(i);
                if (!stack.func_190926_b()) {
                    final String name = stack.func_77973_b().getRegistryName().toString();
                    if (drawnCount >= 5) {
                        currenttip.add(renderString);
                        renderString = "";
                        drawnCount = 0;
                    }
                    String nbt = "";
                    if (stack.func_77942_o()) {
                        nbt = stack.func_77978_p().toString();
                    }
                    renderString += SpecialChars.getRenderString("waila.stack", "1", name, String.valueOf(stack.func_190916_E()), String.valueOf(stack.func_77952_i()), nbt);
                    ++drawnCount;
                }
            }
            if (!Strings.isNullOrEmpty(renderString)) {
                ((ITaggedList)currenttip).add(renderString, "IItemHandler");
            }
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (te != null && !HUDHandlerInventory.INVENTORY_IGNORE.contains(tag.func_74779_i("id"))) {
            tag.func_82580_o("Items");
            if (te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                final IItemHandler itemHandler = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                tag.func_74782_a("handler", (NBTBase)InventoryUtils.invToNBT(itemHandler, player.func_70093_af() ? itemHandler.getSlots() : 5));
                tag.func_74768_a("handlerSize", player.func_70093_af() ? itemHandler.getSlots() : 5);
            }
            else if (te instanceof IInventory) {
                final IItemHandler itemHandler = (IItemHandler)new InvWrapper((IInventory)te);
                tag.func_74782_a("handler", (NBTBase)InventoryUtils.invToNBT(itemHandler, player.func_70093_af() ? itemHandler.getSlots() : 5));
                tag.func_74768_a("handlerSize", player.func_70093_af() ? itemHandler.getSlots() : 5);
            }
            else if (te instanceof TileEntityEnderChest) {
                final IItemHandler itemHandler = (IItemHandler)new InvWrapper((IInventory)player.func_71005_bN());
                tag.func_74782_a("handler", (NBTBase)InventoryUtils.invToNBT(itemHandler, player.func_70093_af() ? itemHandler.getSlots() : 5));
                tag.func_74768_a("handlerSize", player.func_70093_af() ? itemHandler.getSlots() : 5);
            }
        }
        return tag;
    }
    
    static {
        INSTANCE = new HUDHandlerInventory();
        INVENTORY_IGNORE = Sets.newHashSet((Object[])new String[] { "refinedstorage:disk_drive" });
    }
}
