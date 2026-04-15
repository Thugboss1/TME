// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import com.brandon3055.brandonscore.lib.datamanager.IDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.data.MCDataOutput;
import java.util.function.Consumer;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import com.brandon3055.brandonscore.lib.datamanager.TileDataOptions;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.TileDataManager;
import com.brandon3055.brandonscore.api.IDataRetainingTile;
import com.brandon3055.brandonscore.lib.datamanager.IDataManagerProvider;
import net.minecraft.tileentity.TileEntity;

public class TileBCBase extends TileEntity implements IDataManagerProvider, IDataRetainingTile
{
    protected boolean shouldRefreshOnState;
    protected TileDataManager<TileBCBase> dataManager;
    
    public TileBCBase() {
        this.shouldRefreshOnState = true;
        this.dataManager = new TileDataManager<TileBCBase>(this);
    }
    
    public TileDataManager getDataManager() {
        return this.dataManager;
    }
    
    public <M extends IManagedData> TileDataOptions<M> register(final String name, final M managedData) {
        return this.dataManager.register(name, managedData);
    }
    
    public void update() {
        if (!this.field_145850_b.field_72995_K) {
            this.dataManager.detectAndSendChanges();
        }
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.dataManager.writeSyncNBT(compound);
        this.writeExtraNBT(compound);
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, compound);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = super.func_189517_E_();
        this.dataManager.writeSyncNBT(compound);
        this.writeExtraNBT(compound);
        return compound;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.dataManager.readSyncNBT(pkt.func_148857_g());
        this.readExtraNBT(pkt.func_148857_g());
    }
    
    public void sendPacketToServer(final Consumer<MCDataOutput> writer, final int id) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 1);
        packet.writePos(this.field_174879_c);
        packet.writeByte((int)(byte)id);
        writer.accept((MCDataOutput)packet);
        packet.sendToServer();
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
    }
    
    public PacketCustom sendPacketToClient(final Consumer<MCDataOutput> writer, final int id) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 2);
        packet.writePos(this.field_174879_c);
        packet.writeByte((int)(byte)id);
        writer.accept((MCDataOutput)packet);
        return packet;
    }
    
    public void sendPacketToClient(final EntityPlayerMP player, final Consumer<MCDataOutput> writer, final int id) {
        this.sendPacketToClient(writer, id).sendToPlayer((EntityPlayer)player);
    }
    
    public void sendPacketToClient(final NetworkRegistry.TargetPoint tp, final Consumer<MCDataOutput> writer, final int id) {
        this.sendPacketToClient(writer, id).sendPacketToAllAround(tp.x, tp.y, tp.z, tp.range, tp.dimension);
    }
    
    public void receivePacketFromServer(final MCDataInput data, final int id) {
    }
    
    public void updateBlock() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
        this.field_145850_b.func_184138_a(this.func_174877_v(), state, state, 3);
    }
    
    public void dirtyBlock() {
        final Chunk chunk = this.field_145850_b.func_175726_f(this.func_174877_v());
        chunk.func_177427_f(true);
    }
    
    public void setShouldRefreshOnBlockChange() {
        this.shouldRefreshOnState = false;
    }
    
    @Deprecated
    public IBlockState getState(final Block expectedBlock) {
        if (this.field_145850_b == null) {
            return expectedBlock.func_176223_P();
        }
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        return (state.func_177230_c() == expectedBlock) ? state : expectedBlock.func_176223_P();
    }
    
    public Block getBlockTypeSafe(final Block defaultBlock) {
        if (this.func_145838_q() != Blocks.field_150350_a) {
            return this.func_145838_q();
        }
        return defaultBlock;
    }
    
    @Deprecated
    public boolean verifyPlayerPermission(final EntityPlayer player) {
        final PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, EnumHand.MAIN_HAND, this.field_174879_c, EnumFacing.UP, player.func_70040_Z());
        MinecraftForge.EVENT_BUS.post((Event)event);
        return !event.isCanceled();
    }
    
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        this.dataManager.writeToStackNBT(tileCompound);
    }
    
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        this.dataManager.readFromStackNBT(tileCompound);
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
    }
    
    public final NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        this.dataManager.writeToNBT(compound);
        this.writeExtraNBT(compound);
        return compound;
    }
    
    public final void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.dataManager.readFromNBT(compound);
        this.readExtraNBT(compound);
        this.onTileLoaded();
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return this.shouldRefreshOnState ? (oldState != newSate) : (oldState.func_177230_c() != newSate.func_177230_c());
    }
    
    public void onTileLoaded() {
    }
}
