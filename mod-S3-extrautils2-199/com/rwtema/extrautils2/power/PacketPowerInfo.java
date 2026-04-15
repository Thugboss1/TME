// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.ClientRunnable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketBase;

@NetworkHandler.XUPacket
public class PacketPowerInfo extends XUPacketBase
{
    BlockPos pos;
    float energy;
    float efficiency;
    private EntityPlayer player;
    
    public PacketPowerInfo() {
        this.energy = -1.0f;
        this.efficiency = -1.0f;
    }
    
    public PacketPowerInfo(final BlockPos pos) {
        this.energy = -1.0f;
        this.efficiency = -1.0f;
        this.pos = pos;
    }
    
    public PacketPowerInfo(final float energy, final float efficiency, final BlockPos pos) {
        this.energy = -1.0f;
        this.efficiency = -1.0f;
        this.energy = energy;
        this.efficiency = efficiency;
        this.pos = pos;
    }
    
    @Override
    public void writeData() throws Exception {
        this.writeBlockPos(this.pos);
        this.writeFloat(this.energy);
        this.writeFloat(this.efficiency);
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        this.player = player;
        this.pos = this.readBlockPos();
        this.energy = this.readFloat();
        this.efficiency = this.readFloat();
    }
    
    @Override
    public Runnable doStuffServer() {
        return new Runnable() {
            @Override
            public void run() {
                if (!(PacketPowerInfo.this.player instanceof EntityPlayerMP)) {
                    return;
                }
                final TileEntity tile = PacketPowerInfo.this.player.field_70170_p.func_175625_s(PacketPowerInfo.this.pos);
                if (!(tile instanceof IPower)) {
                    return;
                }
                final int freq = Freq.getBasePlayerFreq((EntityPlayerMP)PacketPowerInfo.this.player);
                final IPower power = (IPower)tile;
                final int frequency = power.frequency();
                float v;
                float v2;
                if (PowerManager.areFreqOnSameGrid(freq, frequency)) {
                    v = PowerManager.getCurrentPower(power);
                    v2 = PowerManager.getEfficiency(power);
                }
                else {
                    v = Float.NaN;
                    v2 = 1.0f;
                }
                if (v == PacketPowerInfo.this.energy && v2 == PacketPowerInfo.this.efficiency) {
                    return;
                }
                NetworkHandler.sendPacketToPlayer(new PacketPowerInfo(v, v2, PacketPowerInfo.this.pos), PacketPowerInfo.this.player);
            }
        };
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Runnable doStuffClient() {
        return new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                if (ClientPower.currentPosition == PacketPowerInfo.this.pos || (ClientPower.currentPosition != null && ClientPower.currentPosition.equals((Object)PacketPowerInfo.this.pos))) {
                    ClientPower.currentPositionEnergy = PacketPowerInfo.this.energy;
                    ClientPower.currentPositionEfficiency = PacketPowerInfo.this.efficiency;
                }
            }
        };
    }
    
    @Override
    public boolean isValidSenderSide(final Side properSenderSide) {
        return true;
    }
}
