// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.tileentity;

import net.minecraft.network.NetworkManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityCreative extends TileEntity
{
    private World tempWorld;
    
    public boolean isClientSide() {
        if (this.field_145850_b != null) {
            return this.field_145850_b.field_72995_K;
        }
        return this.tempWorld.field_72995_K;
    }
    
    protected void func_190201_b(final World worldIn) {
        this.tempWorld = worldIn;
    }
    
    public void deleteTempWorld() {
        this.tempWorld = null;
    }
    
    public void getDescriptionNBT(final NBTTagCompound nbt) {
    }
    
    @SideOnly(Side.CLIENT)
    public void receiveUpdatePacket(final NBTTagCompound nbt) {
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.getDescriptionNBT(nbt);
        return new SPacketUpdateTileEntity(this.field_174879_c, this.func_145832_p(), nbt);
    }
    
    public double getDistance(final BlockPos coord) {
        return Math.sqrt(this.field_174879_c.func_177951_i((Vec3i)coord));
    }
    
    @SideOnly(Side.CLIENT)
    public void updateRender() {
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
    
    public void updateBlock() {
        if (!this.field_145850_b.field_72995_K) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            this.field_145850_b.func_175646_b(this.func_174877_v(), (TileEntity)this);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.receiveUpdatePacket(pkt.func_148857_g());
        this.updateRender();
    }
}
