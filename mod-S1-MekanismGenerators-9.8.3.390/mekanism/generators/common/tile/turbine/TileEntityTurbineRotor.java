// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.turbine;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.Mekanism;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import mekanism.common.multiblock.TileEntityInternalMultiblock;

public class TileEntityTurbineRotor extends TileEntityInternalMultiblock
{
    public int blades;
    private int position;
    public float rotationLower;
    public float rotationUpper;
    
    public TileEntityTurbineRotor() {
        this.blades = 0;
        this.position = -1;
    }
    
    public void onNeighborChange(final Block block) {
        if (!this.field_145850_b.field_72995_K) {
            this.updateRotors();
        }
    }
    
    public void updateRotors() {
        final TileEntityTurbineRotor rotor = this.nextRotor(this.func_174877_v().func_177977_b());
        if (rotor != null) {
            rotor.updateRotors();
        }
        else {
            this.scanRotors(0);
        }
    }
    
    private void scanRotors(final int index) {
        if (index != this.position) {
            this.position = index;
            this.sendUpdatePacket();
        }
        final TileEntityTurbineRotor rotor = this.nextRotor(this.func_174877_v().func_177984_a());
        if (rotor != null) {
            rotor.scanRotors(index + 1);
        }
    }
    
    public boolean addBlade() {
        TileEntityTurbineRotor next = this.nextRotor(this.func_174877_v().func_177977_b());
        if (next != null && next.blades < 2) {
            return next.addBlade();
        }
        if (this.blades < 2) {
            ++this.blades;
            this.sendUpdatePacket();
            return true;
        }
        next = this.nextRotor(this.func_174877_v().func_177984_a());
        return next != null && next.addBlade();
    }
    
    public boolean removeBlade() {
        TileEntityTurbineRotor next = this.nextRotor(this.func_174877_v().func_177984_a());
        if (next != null && next.blades > 0) {
            return next.removeBlade();
        }
        if (this.blades > 0) {
            --this.blades;
            this.sendUpdatePacket();
            return true;
        }
        next = this.nextRotor(this.func_174877_v().func_177977_b());
        return next != null && next.removeBlade();
    }
    
    public int getHousedBlades() {
        return this.blades;
    }
    
    public int getPosition() {
        return this.position;
    }
    
    private TileEntityTurbineRotor nextRotor(final BlockPos pos) {
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        if (tile instanceof TileEntityTurbineRotor) {
            return (TileEntityTurbineRotor)tile;
        }
        return null;
    }
    
    private void sendUpdatePacket() {
        Mekanism.packetHandler.sendUpdatePacket((TileEntity)this);
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final int prevBlades = this.blades;
            final int prevPosition = this.position;
            this.blades = dataStream.readInt();
            this.position = dataStream.readInt();
            if (prevBlades != this.blades || prevPosition != prevBlades) {
                this.rotationLower = 0.0f;
                this.rotationUpper = 0.0f;
            }
        }
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.blades);
        data.add((Object)this.position);
        return data;
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.blades = nbtTags.func_74762_e("blades");
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("blades", this.getHousedBlades());
        return nbtTags;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityTurbineRotor.INFINITE_EXTENT_AABB;
    }
    
    public void onUpdate() {
    }
    
    public void setMultiblock(final String id) {
        super.setMultiblock(id);
        this.sendUpdatePacket();
    }
}
