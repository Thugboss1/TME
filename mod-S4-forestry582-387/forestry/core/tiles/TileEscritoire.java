// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.gui.ContainerEscritoire;
import net.minecraft.inventory.Container;
import forestry.core.gui.GuiEscritoire;
import net.minecraft.client.gui.inventory.GuiContainer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketItemStackDisplay;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import java.util.Iterator;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IIndividual;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.api.genetics.AlleleManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.inventory.InventoryEscritoire;
import net.minecraft.item.ItemStack;
import forestry.core.network.IStreamableGui;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import net.minecraft.inventory.ISidedInventory;

public class TileEscritoire extends TileBase implements ISidedInventory, ISlotPickupWatcher, IStreamableGui, IItemStackDisplay
{
    private final EscritoireGame game;
    private ItemStack individualOnDisplayClient;
    
    public TileEscritoire() {
        this.game = new EscritoireGame();
        this.individualOnDisplayClient = ItemStack.field_190927_a;
        this.setInternalInventory(new InventoryEscritoire(this));
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.game.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.game.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public EscritoireGame getGame() {
        return this.game;
    }
    
    public void choose(final GameProfile gameProfile, final int index) {
        this.game.choose(index);
        this.processTurnResult(gameProfile);
    }
    
    private void processTurnResult(final GameProfile gameProfile) {
        if (this.getGame().getStatus() != EscritoireGame.Status.SUCCESS) {
            return;
        }
        final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(this.func_70301_a(0));
        if (individual == null) {
            return;
        }
        final IAlleleSpecies species = individual.getGenome().getPrimary();
        for (final ItemStack itemstack : species.getResearchBounty(this.field_145850_b, gameProfile, individual, this.game.getBountyLevel())) {
            InventoryUtil.addStack((IInventory)this.getInternalInventory(), itemstack, 1, 6, true);
        }
    }
    
    private boolean areProbeSlotsFilled() {
        int filledSlots = 0;
        final int required = this.game.getSampleSize(5);
        for (int i = 7; i < 7 + required; ++i) {
            if (!this.func_70301_a(i).func_190926_b()) {
                ++filledSlots;
            }
        }
        return filledSlots >= required;
    }
    
    public void probe() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final ItemStack analyze = this.func_70301_a(0);
        if (!analyze.func_190926_b() && this.areProbeSlotsFilled()) {
            this.game.probe(analyze, (IInventory)this, 7, 5);
        }
    }
    
    public void writeGuiData(final PacketBufferForestry data) {
        this.game.writeData(data);
    }
    
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.game.readData(data);
    }
    
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        final ItemStack displayStack = this.getIndividualOnDisplay();
        data.func_150788_a(displayStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.individualOnDisplayClient = data.func_150791_c();
    }
    
    public void onTake(final int slotIndex, final EntityPlayer player) {
        if (slotIndex == 0) {
            this.game.reset();
            final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this, this.getIndividualOnDisplay());
            NetworkUtil.sendNetworkPacket(packet, this.field_174879_c, this.field_145850_b);
        }
    }
    
    public void func_70299_a(final int slotIndex, final ItemStack itemstack) {
        super.func_70299_a(slotIndex, itemstack);
        if (slotIndex == 0) {
            final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this, this.getIndividualOnDisplay());
            NetworkUtil.sendNetworkPacket(packet, this.field_174879_c, this.field_145850_b);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiEscritoire(player, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerEscritoire(player, this);
    }
    
    public void handleItemStackForDisplay(final ItemStack itemStack) {
        if (!ItemStack.func_77989_b(itemStack, this.individualOnDisplayClient)) {
            this.individualOnDisplayClient = itemStack;
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
    }
    
    public ItemStack getIndividualOnDisplay() {
        if (this.field_145850_b.field_72995_K) {
            return this.individualOnDisplayClient;
        }
        return this.func_70301_a(0);
    }
}
