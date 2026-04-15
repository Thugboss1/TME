// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.ClientRunnable;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TileClock extends TilePower implements ITickable
{
    public static final long DAY_LENGTH = 24000L;
    public NBTSerializable.NBTBoolean powered;
    public NBTSerializable.NBTBoolean moving;
    public NBTSerializable.Int targetTime;
    public XUEnergyStorage energy;
    int SPEED;
    
    public TileClock() {
        this.powered = this.registerNBT("powered", new NBTSerializable.NBTBoolean(false));
        this.moving = this.registerNBT("moving", new NBTSerializable.NBTBoolean(false));
        this.targetTime = this.registerNBT("target_time", new NBTSerializable.Int(-1));
        this.energy = this.registerNBT("energy", new XUEnergyStorage(1000000));
        this.SPEED = 288;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public float getPower() {
        return 0.0f;
    }
    
    public void func_73660_a() {
        if (this.moving.value) {}
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        this.powered.writeToPacket(packet);
        this.moving.writeToPacket(packet);
        this.targetTime.writeToPacket(packet);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.powered.readFromPacket(packet);
        this.moving.readFromPacket(packet);
        this.targetTime.readFromPacket(packet);
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        super.onNeighborBlockChange(worldIn, pos, state, neighborBlock);
        this.powered.value = (worldIn.func_175687_A(pos) > 0);
    }
    
    public static class TimeHandler
    {
        WeakHashMap<World, Ticker> data;
        
        public TimeHandler() {
            this.data = new WeakHashMap<World, Ticker>();
        }
        
        private class Ticker
        {
        }
    }
    
    @NetworkHandler.XUPacket
    public static class TimeHandlerPacket extends XUPacketServerToClient
    {
        @Override
        public void writeData() throws Exception {
        }
        
        @Override
        public void readData(final EntityPlayer player) {
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                }
            };
        }
    }
}
