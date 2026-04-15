// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import binnie.core.network.packet.MessageSyncTile;
import binnie.core.network.BinnieCorePacketID;
import binnie.core.network.packet.MessageBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.machines.component.IRender;
import binnie.core.machines.component.IInteraction;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.network.packet.PacketPayload;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import java.util.Map;
import binnie.core.machines.network.INetwork;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;
import binnie.core.network.INetworkedEntity;

public class Machine implements INetworkedEntity, INbtReadable, INbtWritable, INetwork.TilePacketSync, IMachine, INetwork.GuiNBT
{
    private final MachinePackage machinePackage;
    private final Map<Class<?>, List<MachineComponent>> componentInterfaceMap;
    private final Map<Class<?>, MachineComponent> componentMap;
    private final TileEntity tile;
    private boolean queuedInventoryUpdate;
    @Nullable
    private GameProfile owner;
    
    public Machine(final MachinePackage pack, final TileEntity tile) {
        this.componentInterfaceMap = new LinkedHashMap<Class<?>, List<MachineComponent>>();
        this.componentMap = new LinkedHashMap<Class<?>, MachineComponent>();
        this.queuedInventoryUpdate = false;
        this.owner = null;
        this.tile = tile;
        pack.createMachine(this);
        this.machinePackage = pack;
    }
    
    @Nullable
    public static IMachine getMachine(@Nullable final Object inventory) {
        if (inventory instanceof IMachine) {
            return (IMachine)inventory;
        }
        if (inventory instanceof TileEntityMachine) {
            return ((TileEntityMachine)inventory).getMachine();
        }
        if (inventory instanceof MachineComponent) {
            return ((MachineComponent)inventory).getMachine();
        }
        return null;
    }
    
    @Nullable
    public static <T> T getInterface(final Class<T> interfac, @Nullable final Object inventory) {
        final IMachine machine = getMachine(inventory);
        if (machine != null) {
            return machine.getInterface(interfac);
        }
        if (interfac.isInstance(inventory)) {
            return interfac.cast(inventory);
        }
        return null;
    }
    
    public void addComponent(final MachineComponent component) {
        Preconditions.checkNotNull((Object)component, (Object)"Can't have a null machine component!");
        component.setMachine(this);
        this.componentMap.put(component.getClass(), component);
        for (final Class<?> inter : component.getComponentInterfaces()) {
            if (!this.componentInterfaceMap.containsKey(inter)) {
                this.componentInterfaceMap.put(inter, new ArrayList<MachineComponent>());
            }
            this.componentInterfaceMap.get(inter).add(component);
        }
    }
    
    public Collection<MachineComponent> getComponents() {
        return this.componentMap.values();
    }
    
    public <T extends MachineComponent> T getComponent(final Class<T> componentClass) {
        if (this.hasComponent(componentClass)) {
            return componentClass.cast(this.componentMap.get(componentClass));
        }
        throw new IllegalArgumentException("No component found for " + componentClass);
    }
    
    @Nullable
    public <T> T getInterface(final Class<T> interfaceClass) {
        if (this.hasInterface(interfaceClass)) {
            return this.getInterfaces(interfaceClass).get(0);
        }
        if (interfaceClass.isInstance(this.getPackage())) {
            return interfaceClass.cast(this.getPackage());
        }
        for (final MachineComponent component : this.getComponents()) {
            if (interfaceClass.isInstance(component)) {
                return interfaceClass.cast(component);
            }
        }
        return null;
    }
    
    public <T> List<T> getInterfaces(final Class<T> interfaceClass) {
        final List<T> interfaces = new ArrayList<T>();
        if (!this.hasInterface(interfaceClass)) {
            return interfaces;
        }
        for (final MachineComponent component : this.componentInterfaceMap.get(interfaceClass)) {
            interfaces.add(interfaceClass.cast(component));
        }
        return interfaces;
    }
    
    public boolean hasInterface(final Class<?> interfaceClass) {
        return this.componentInterfaceMap.containsKey(interfaceClass);
    }
    
    public boolean hasComponent(final Class<?> componentClass) {
        return this.componentMap.containsKey(componentClass);
    }
    
    public TileEntity getTileEntity() {
        return this.tile;
    }
    
    @Override
    public void writeToPacket(final PacketPayload payload) {
        for (final MachineComponent component : this.getComponents()) {
            if (component instanceof INetworkedEntity) {
                ((INetworkedEntity)component).writeToPacket(payload);
            }
        }
    }
    
    @Override
    public void readFromPacket(final PacketPayload payload) {
        for (final MachineComponent component : this.getComponents()) {
            if (component instanceof INetworkedEntity) {
                ((INetworkedEntity)component).readFromPacket(payload);
            }
        }
    }
    
    public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final List<IInteraction.RightClick> interfaces = this.getInterfaces(IInteraction.RightClick.class);
        for (final IInteraction.RightClick component : interfaces) {
            component.onRightClick(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
        }
    }
    
    public void markDirty() {
        this.queuedInventoryUpdate = true;
    }
    
    public void onUpdate() {
        if (!this.getWorld().field_72995_K) {
            for (final MachineComponent component : this.getComponents()) {
                component.onUpdate();
            }
        }
        else {
            this.updateClient();
        }
        if (this.queuedInventoryUpdate) {
            for (final MachineComponent component : this.getComponents()) {
                component.onInventoryUpdate();
            }
            final TileEntity tileEntity = this.getTileEntity();
            this.getWorld().func_175646_b(tileEntity.func_174877_v(), tileEntity);
            this.queuedInventoryUpdate = false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void updateClient() {
        for (final IRender.DisplayTick renders : this.getInterfaces(IRender.DisplayTick.class)) {
            renders.onDisplayTick(this.getWorld(), this.getTileEntity().func_174877_v(), this.getWorld().field_73012_v);
        }
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        for (final MachineComponent component : this.getComponents()) {
            component.readFromNBT(nbttagcompound);
        }
        this.owner = NBTUtil.func_152459_a(nbttagcompound.func_74775_l("owner"));
        this.markDirty();
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        for (final MachineComponent component : this.getComponents()) {
            component.writeToNBT(nbttagcompound);
        }
        if (this.owner != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            NBTUtil.func_180708_a(nbt, this.owner);
            nbttagcompound.func_74782_a("owner", (NBTBase)nbt);
        }
        return nbttagcompound;
    }
    
    public MachinePackage getPackage() {
        return this.machinePackage;
    }
    
    public MachineUtil getMachineUtil() {
        return new MachineUtil(this);
    }
    
    public World getWorld() {
        return this.getTileEntity().func_145831_w();
    }
    
    public void onBlockDestroy() {
        for (final MachineComponent component : this.getComponents()) {
            component.onDestruction();
        }
    }
    
    @Nullable
    public GameProfile getOwner() {
        return this.owner;
    }
    
    public void setOwner(final GameProfile owner) {
        this.owner = owner;
    }
    
    @Nullable
    public MessageBase getRefreshPacket() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.syncToNBT(nbt);
        if (nbt.func_82582_d()) {
            return null;
        }
        return new MessageSyncTile(BinnieCorePacketID.TILE_DESCRIPTION_SYNC.ordinal(), this.getTileEntity(), nbt);
    }
    
    public void syncToNBT(final NBTTagCompound nbt) {
        for (final INetwork.TilePacketSync comp : this.getInterfaces(INetwork.TilePacketSync.class)) {
            comp.syncToNBT(nbt);
        }
    }
    
    public void syncFromNBT(final NBTTagCompound nbt) {
        for (final INetwork.TilePacketSync comp : this.getInterfaces(INetwork.TilePacketSync.class)) {
            comp.syncFromNBT(nbt);
        }
    }
    
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        for (final INetwork.ReceiveGuiNBT receive : this.getInterfaces(INetwork.ReceiveGuiNBT.class)) {
            receive.receiveGuiNBTOnServer(player, name, nbt);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        for (final INetwork.ReceiveGuiNBT receive : this.getInterfaces(INetwork.ReceiveGuiNBT.class)) {
            receive.receiveGuiNBTOnClient(player, name, nbt);
        }
    }
    
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        for (final INetwork.SendGuiNBT send : this.getInterfaces(INetwork.SendGuiNBT.class)) {
            send.sendGuiNBTToClient(data);
        }
    }
}
