// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.tiles;

import forestry.mail.gui.ContainerTradeName;
import forestry.mail.gui.ContainerTrader;
import net.minecraft.inventory.Container;
import forestry.mail.gui.GuiTradeName;
import forestry.mail.gui.GuiTrader;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.common.Optional;
import forestry.mail.triggers.MailTriggers;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerExternal;
import java.util.Collection;
import com.google.common.base.Preconditions;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketTraderAddressResponse;
import forestry.api.mail.IStamps;
import net.minecraft.init.Items;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.inventory.IInventory;
import forestry.api.core.IErrorLogic;
import forestry.mail.TradeStation;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.mail.PostManager;
import forestry.core.gui.IGuiHandlerTile;
import forestry.core.gui.GuiHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.owner.IOwnerHandler;
import forestry.core.inventory.IInventoryAdapter;
import forestry.mail.inventory.InventoryTradeStation;
import forestry.mail.MailAddress;
import forestry.api.mail.IMailAddress;
import forestry.core.owner.OwnerHandler;
import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.TileBase;

public class TileTrader extends TileBase implements IOwnedTile
{
    private final OwnerHandler ownerHandler;
    private IMailAddress address;
    
    public TileTrader() {
        this.ownerHandler = new OwnerHandler();
        this.address = new MailAddress();
        this.setInternalInventory(new InventoryTradeStation());
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    @Override
    public void openGui(final EntityPlayer player, final ItemStack heldItem) {
        final short data = (short)(this.isLinked() ? 0 : 1);
        GuiHandler.openGui(player, this, data);
    }
    
    @Override
    public void onRemoval() {
        if (this.isLinked()) {
            PostManager.postRegistry.deleteTradeStation(this.field_145850_b, this.address);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        final NBTTagCompound nbt = new NBTTagCompound();
        this.address.writeToNBT(nbt);
        nbttagcompound.func_74782_a("address", (NBTBase)nbt);
        this.ownerHandler.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (nbttagcompound.func_74764_b("address")) {
            this.address = new MailAddress(nbttagcompound.func_74775_l("address"));
        }
        this.ownerHandler.readFromNBT(nbttagcompound);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.ownerHandler.writeData(data);
        final String addressName = this.address.getName();
        data.func_180714_a(addressName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.ownerHandler.readData(data);
        final String addressName = data.readString();
        if (!addressName.isEmpty()) {
            this.address = PostManager.postRegistry.getMailAddress(addressName);
        }
    }
    
    public void updateServerSide() {
        if (!this.isLinked() || !this.updateOnInterval(10)) {
            return;
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!this.hasPostageMin(3), EnumErrorCode.NO_STAMPS);
        errorLogic.setCondition(!this.hasPaperMin(2), EnumErrorCode.NO_PAPER);
        final IInventory inventory = (IInventory)this.getInternalInventory();
        final ItemStack tradeGood = inventory.func_70301_a(0);
        errorLogic.setCondition(tradeGood.func_190926_b(), EnumErrorCode.NO_TRADE);
        final boolean hasRequest = this.hasItemCount(1, 4, ItemStack.field_190927_a, 1);
        errorLogic.setCondition(!hasRequest, EnumErrorCode.NO_TRADE);
        if (!tradeGood.func_190926_b()) {
            final boolean hasSupplies = this.hasItemCount(30, 10, tradeGood, tradeGood.func_190916_E());
            errorLogic.setCondition(!hasSupplies, EnumErrorCode.NO_SUPPLIES);
        }
        if (inventory instanceof TradeStation && this.updateOnInterval(200)) {
            final boolean canReceivePayment = ((TradeStation)inventory).canReceivePayment();
            errorLogic.setCondition(!canReceivePayment, EnumErrorCode.NO_SPACE_INVENTORY);
        }
    }
    
    public boolean isLinked() {
        if (!this.address.isValid()) {
            return false;
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        return !errorLogic.contains(EnumErrorCode.NOT_ALPHANUMERIC) && !errorLogic.contains(EnumErrorCode.NOT_UNIQUE);
    }
    
    private boolean hasItemCount(final int startSlot, final int countSlots, final ItemStack item, final int itemCount) {
        int count = 0;
        final IInventory tradeInventory = (IInventory)this.getInternalInventory();
        for (int i = startSlot; i < startSlot + countSlots; ++i) {
            final ItemStack itemInSlot = tradeInventory.func_70301_a(i);
            if (!itemInSlot.func_190926_b()) {
                if (item.func_190926_b() || ItemStackUtil.isIdenticalItem(itemInSlot, item)) {
                    count += itemInSlot.func_190916_E();
                }
                if (count >= itemCount) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private float percentOccupied(final int startSlot, final int countSlots, final ItemStack item) {
        int count = 0;
        int total = 0;
        final IInventory tradeInventory = (IInventory)this.getInternalInventory();
        for (int i = startSlot; i < startSlot + countSlots; ++i) {
            final ItemStack itemInSlot = tradeInventory.func_70301_a(i);
            if (itemInSlot.func_190926_b()) {
                total += tradeInventory.func_70297_j_();
            }
            else {
                total += itemInSlot.func_77976_d();
                if (item.func_190926_b() || ItemStackUtil.isIdenticalItem(itemInSlot, item)) {
                    count += itemInSlot.func_190916_E();
                }
            }
        }
        return count / (float)total;
    }
    
    public boolean hasPaperMin(final int count) {
        return this.hasItemCount(5, 6, new ItemStack(Items.field_151121_aF), count);
    }
    
    public boolean hasInputBufMin(final float percentage) {
        final IInventory inventory = (IInventory)this.getInternalInventory();
        final ItemStack tradeGood = inventory.func_70301_a(0);
        return tradeGood.func_190926_b() || this.percentOccupied(30, 10, tradeGood) > percentage;
    }
    
    public boolean hasOutputBufMin(final float percentage) {
        return this.percentOccupied(15, 15, ItemStack.field_190927_a) > percentage;
    }
    
    public boolean hasPostageMin(final int postage) {
        int posted = 0;
        final IInventory tradeInventory = (IInventory)this.getInternalInventory();
        for (int i = 11; i < 15; ++i) {
            final ItemStack stamp = tradeInventory.func_70301_a(i);
            if (!stamp.func_190926_b() && stamp.func_77973_b() instanceof IStamps) {
                posted += ((IStamps)stamp.func_77973_b()).getPostage(stamp).getValue() * stamp.func_190916_E();
                if (posted >= postage) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public IMailAddress getAddress() {
        return this.address;
    }
    
    public void handleSetAddressRequest(final String addressName) {
        final IMailAddress address = PostManager.postRegistry.getMailAddress(addressName);
        this.setAddress(address);
        final IMailAddress newAddress = this.getAddress();
        final String newAddressName = newAddress.getName();
        if (newAddressName.equals(addressName)) {
            final PacketTraderAddressResponse packetResponse = new PacketTraderAddressResponse(this, addressName);
            NetworkUtil.sendNetworkPacket(packetResponse, this.field_174879_c, this.field_145850_b);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void handleSetAddressResponse(final String addressName) {
        final IMailAddress address = PostManager.postRegistry.getMailAddress(addressName);
        this.setAddress(address);
    }
    
    private void setAddress(final IMailAddress address) {
        Preconditions.checkNotNull((Object)address, (Object)"address must not be null");
        if (this.address.isValid() && this.address.equals(address)) {
            return;
        }
        if (!this.field_145850_b.field_72995_K) {
            final IErrorLogic errorLogic = this.getErrorLogic();
            final boolean hasValidTradeAddress = PostManager.postRegistry.isValidTradeAddress(this.field_145850_b, address);
            errorLogic.setCondition(!hasValidTradeAddress, EnumErrorCode.NOT_ALPHANUMERIC);
            final boolean hasUniqueTradeAddress = PostManager.postRegistry.isAvailableTradeAddress(this.field_145850_b, address);
            errorLogic.setCondition(!hasUniqueTradeAddress, EnumErrorCode.NOT_UNIQUE);
            if (hasValidTradeAddress & hasUniqueTradeAddress) {
                this.address = address;
                PostManager.postRegistry.getOrCreateTradeStation(this.field_145850_b, this.getOwnerHandler().getOwner(), address);
            }
        }
        else {
            this.address = address;
        }
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        if (this.field_145850_b.field_72995_K || !this.address.isValid()) {
            return super.getInternalInventory();
        }
        return (TradeStation)PostManager.postRegistry.getOrCreateTradeStation(this.field_145850_b, this.getOwnerHandler().getOwner(), this.address);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    @Override
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)MailTriggers.lowPaper64);
        triggers.add((ITriggerExternal)MailTriggers.lowPaper32);
        triggers.add((ITriggerExternal)MailTriggers.lowInput25);
        triggers.add((ITriggerExternal)MailTriggers.lowInput10);
        triggers.add((ITriggerExternal)MailTriggers.lowPostage40);
        triggers.add((ITriggerExternal)MailTriggers.lowPostage20);
        triggers.add((ITriggerExternal)MailTriggers.highBuffer90);
        triggers.add((ITriggerExternal)MailTriggers.highBuffer75);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        if (data == 0) {
            return new GuiTrader(player.field_71071_by, this);
        }
        return new GuiTradeName(this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        if (data == 0) {
            return new ContainerTrader(player.field_71071_by, this);
        }
        return new ContainerTradeName(this);
    }
}
