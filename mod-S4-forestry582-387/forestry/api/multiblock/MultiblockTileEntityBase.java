// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public abstract class MultiblockTileEntityBase<T extends IMultiblockLogic> extends TileEntity implements IMultiblockComponent
{
    private final T multiblockLogic;
    
    public MultiblockTileEntityBase(final T multiblockLogic) {
        this.multiblockLogic = multiblockLogic;
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public T getMultiblockLogic() {
        return this.multiblockLogic;
    }
    
    public abstract void onMachineAssembled(final IMultiblockController p0, final BlockPos p1, final BlockPos p2);
    
    public abstract void onMachineBroken();
    
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.multiblockLogic.readFromNBT(data);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound data) {
        data = super.func_189515_b(data);
        this.multiblockLogic.writeToNBT(data);
        return data;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.multiblockLogic.invalidate(this.field_145850_b, this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        this.multiblockLogic.onChunkUnload(this.field_145850_b, this);
    }
    
    public final void func_145829_t() {
        super.func_145829_t();
        this.multiblockLogic.validate(this.field_145850_b, this);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound updateTag = super.func_189517_E_();
        this.multiblockLogic.encodeDescriptionPacket(updateTag);
        this.encodeDescriptionPacket(updateTag);
        return updateTag;
    }
    
    @SideOnly(Side.CLIENT)
    public final void onDataPacket(final NetworkManager network, final SPacketUpdateTileEntity packet) {
        super.onDataPacket(network, packet);
        final NBTTagCompound nbtData = packet.func_148857_g();
        this.multiblockLogic.decodeDescriptionPacket(nbtData);
        this.decodeDescriptionPacket(nbtData);
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.multiblockLogic.decodeDescriptionPacket(tag);
        this.decodeDescriptionPacket(tag);
    }
    
    protected void encodeDescriptionPacket(final NBTTagCompound packetData) {
    }
    
    protected void decodeDescriptionPacket(final NBTTagCompound packetData) {
    }
}
