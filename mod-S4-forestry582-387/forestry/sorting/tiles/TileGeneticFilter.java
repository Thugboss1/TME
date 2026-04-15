// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.tiles;

import forestry.api.genetics.GeneticCapabilities;
import forestry.sorting.inventory.ItemHandlerFilter;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import forestry.sorting.gui.GuiGeneticFilter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.IInventory;
import forestry.api.genetics.IFilterLogic;
import java.util.List;
import forestry.api.genetics.IFilterData;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import java.util.LinkedList;
import forestry.sorting.FilterData;
import forestry.api.genetics.AlleleManager;
import java.util.Collection;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import forestry.core.tiles.TileUtil;
import net.minecraft.item.ItemStack;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import forestry.sorting.gui.ContainerGeneticFilter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import forestry.sorting.inventory.InventoryFilter;
import forestry.api.core.ILocatable;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.AdjacentInventoryCache;
import forestry.sorting.FilterLogic;
import forestry.core.network.IStreamableGui;
import forestry.core.tiles.TileForestry;

public class TileGeneticFilter extends TileForestry implements IStreamableGui, IFilterContainer
{
    private static final int TRANSFER_DELAY = 5;
    private final FilterLogic logic;
    private final AdjacentInventoryCache inventoryCache;
    
    public TileGeneticFilter() {
        this.inventoryCache = new AdjacentInventoryCache(this, this.getTileCache());
        this.logic = new FilterLogic(this, (logic1, server, player) -> this.sendToPlayers(server, player));
        this.setInternalInventory(new InventoryFilter(this));
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74782_a("Logic", (NBTBase)this.logic.writeToNBT(new NBTTagCompound()));
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.logic.readFromNBT(data.func_74775_l("Logic"));
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.logic.writeGuiData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) {
        this.logic.readGuiData(data);
    }
    
    private void sendToPlayers(final WorldServer server, final EntityPlayer entityPlayer) {
        for (final EntityPlayer player : server.field_73010_i) {
            if (player != entityPlayer && player.field_71070_bA instanceof ContainerGeneticFilter && ((ContainerGeneticFilter)entityPlayer.field_71070_bA).hasSameTile((ContainerGeneticFilter)player.field_71070_bA)) {
                ((ContainerGeneticFilter)player.field_71070_bA).setGuiNeedsUpdate(true);
            }
        }
    }
    
    @Override
    protected void updateServerSide() {
        if (this.updateOnInterval(5)) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                ItemStack stack = this.func_70301_a(facing.func_176745_a());
                if (!stack.func_190926_b()) {
                    final ItemStack transferredStack = this.transferItem(stack, facing);
                    final int remaining = stack.func_190916_E() - transferredStack.func_190916_E();
                    if (remaining > 0) {
                        stack = stack.func_77946_l();
                        stack.func_190920_e(remaining);
                        ItemStackUtil.dropItemStackAsEntity(stack.func_77946_l(), this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o() + 0.5f, this.field_174879_c.func_177952_p());
                    }
                    this.func_70299_a(facing.func_176745_a(), ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public boolean isConnected(final EnumFacing facing) {
        if (this.inventoryCache.getAdjacentInventory(facing) != null) {
            return true;
        }
        final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
        return TileUtil.getInventoryFromTile(tileEntity, facing.func_176734_d()) != null;
    }
    
    private ItemStack transferItem(final ItemStack itemStack, final EnumFacing facing) {
        final IItemHandler itemHandler = this.inventoryCache.getAdjacentInventory(facing);
        if (itemHandler == null) {
            return ItemStack.field_190927_a;
        }
        ItemStack transferredStack = ItemHandlerHelper.insertItemStacked(itemHandler, itemStack.func_77946_l(), true);
        if (transferredStack.func_190916_E() == itemStack.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        transferredStack = ItemHandlerHelper.insertItemStacked(itemHandler, itemStack.func_77946_l(), false);
        if (transferredStack.func_190926_b()) {
            return itemStack;
        }
        final ItemStack copy = itemStack.func_77946_l();
        copy.func_190920_e(itemStack.func_190916_E() - transferredStack.func_190916_E());
        return copy;
    }
    
    public Collection<EnumFacing> getValidDirections(final ItemStack itemStack, final EnumFacing from) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(itemStack);
        IIndividual individual = null;
        ISpeciesType type = null;
        if (root != null) {
            individual = root.getMember(itemStack);
            type = root.getType(itemStack);
        }
        final IFilterData filterData = new FilterData(root, individual, type);
        final List<EnumFacing> validFacings = new LinkedList<EnumFacing>();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (facing != from) {
                if (this.isValidFacing(facing, itemStack, filterData)) {
                    validFacings.add(facing);
                }
            }
        }
        return validFacings;
    }
    
    private boolean isValidFacing(final EnumFacing facing, final ItemStack itemStack, final IFilterData filterData) {
        return this.inventoryCache.getAdjacentInventory(facing) != null && this.logic.isValid(facing, itemStack, filterData);
    }
    
    @Override
    public IFilterLogic getLogic() {
        return this.logic;
    }
    
    @Override
    public IInventory getBuffer() {
        return (IInventory)this;
    }
    
    @Override
    public TileEntity getTileEntity() {
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiGeneticFilter(this, player.field_71071_by);
    }
    
    @Nullable
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerGeneticFilter(this, player.field_71071_by);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && facing != null) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)new ItemHandlerFilter(this, facing));
        }
        if (capability == GeneticCapabilities.FILTER_LOGIC) {
            return (T)GeneticCapabilities.FILTER_LOGIC.cast((Object)this.logic);
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == GeneticCapabilities.FILTER_LOGIC || super.hasCapability(capability, facing);
    }
}
