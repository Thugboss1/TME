// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.core.machines.inventory.InventorySlot;
import java.util.Iterator;
import binnie.core.machines.component.IInteraction;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import binnie.core.network.packet.PacketPayload;
import binnie.core.Binnie;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import binnie.core.machines.inventory.IInventorySlots;
import binnie.core.network.INetworkedEntity;
import binnie.core.machines.base.TileEntityMachineBase;

public class TileEntityMachine extends TileEntityMachineBase implements INetworkedEntity, IInventorySlots
{
    @Nullable
    private Machine machine;
    
    public TileEntityMachine(final MachinePackage pack) {
        this.setMachine(pack);
    }
    
    public TileEntityMachine() {
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.machine != null) {
            this.machine.onUpdate();
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbtTagCompound) {
        super.func_145839_a(nbtTagCompound);
        if (!nbtTagCompound.func_74764_b("sync")) {
            final String name = nbtTagCompound.func_74779_i("name");
            final String group = nbtTagCompound.func_74779_i("group");
            final MachinePackage pack = Binnie.MACHINE.getPackage(group, name);
            if (pack == null) {
                this.func_145843_s();
                return;
            }
            this.setMachine(pack);
            this.getMachine().readFromNBT(nbtTagCompound);
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTagCompound2) {
        final NBTTagCompound nbtTagCompound3 = super.func_189515_b(nbtTagCompound2);
        final String name = this.machine.getPackage().getUID();
        final String group = this.machine.getPackage().getGroup().getUID();
        nbtTagCompound3.func_74778_a("group", group);
        nbtTagCompound3.func_74778_a("name", name);
        this.getMachine().writeToNBT(nbtTagCompound3);
        return nbtTagCompound3;
    }
    
    @Override
    public void writeToPacket(final PacketPayload payload) {
        this.machine.writeToPacket(payload);
    }
    
    @Override
    public void readFromPacket(final PacketPayload payload) {
        this.machine.readFromPacket(payload);
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = super.func_189517_E_();
        final NBTTagCompound syncCompound = new NBTTagCompound();
        this.machine.syncToNBT(syncCompound);
        compound.func_74782_a("sync", (NBTBase)syncCompound);
        return compound;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        final NBTTagCompound syncCompound = tag.func_74775_l("sync");
        this.machine.syncFromNBT(syncCompound);
    }
    
    @Nullable
    public Machine getMachine() {
        return this.machine;
    }
    
    public void setMachine(final MachinePackage pack) {
        if (pack != null) {
            this.machine = new Machine(pack, this);
        }
    }
    
    public void onBlockDestroy() {
        if (this.getMachine() != null) {
            this.getMachine().onBlockDestroy();
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        for (final IInteraction.Invalidation c : this.getMachine().getInterfaces(IInteraction.Invalidation.class)) {
            c.onInvalidation();
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        for (final IInteraction.ChunkUnload c : this.getMachine().getInterfaces(IInteraction.ChunkUnload.class)) {
            c.onChunkUnload();
        }
    }
    
    @Nullable
    @Override
    public InventorySlot getSlot(final int index) {
        final Machine machine = this.getMachine();
        if (machine == null) {
            return null;
        }
        if (!machine.hasComponent(ComponentInventorySlots.class)) {
            return null;
        }
        final ComponentInventorySlots inventorySlots = machine.getComponent(ComponentInventorySlots.class);
        return inventorySlots.getSlot(index);
    }
}
