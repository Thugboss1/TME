// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.multiblock;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nonnull;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import slimeknights.mantle.tileentity.MantleTileEntity;

public class MultiServantLogic extends MantleTileEntity implements IServantLogic
{
    boolean hasMaster;
    BlockPos master;
    Block masterBlock;
    IBlockState state;
    
    public boolean canUpdate() {
        return false;
    }
    
    public boolean getHasMaster() {
        return this.hasMaster;
    }
    
    public boolean hasValidMaster() {
        if (!this.hasMaster) {
            return false;
        }
        if (this.field_145850_b.func_180495_p(this.master).func_177230_c() == this.masterBlock && this.field_145850_b.func_180495_p(this.master) == this.state) {
            return true;
        }
        this.hasMaster = false;
        this.master = null;
        return false;
    }
    
    @Override
    public BlockPos getMasterPosition() {
        return this.master;
    }
    
    public void overrideMaster(final BlockPos pos) {
        this.hasMaster = true;
        this.master = pos;
        this.state = this.field_145850_b.func_180495_p(this.master);
        this.masterBlock = this.state.func_177230_c();
        this.markDirtyFast();
    }
    
    public void removeMaster() {
        this.hasMaster = false;
        this.master = null;
        this.masterBlock = null;
        this.state = null;
        this.markDirtyFast();
    }
    
    @Override
    public boolean setPotentialMaster(final IMasterLogic master, final World w, final BlockPos pos) {
        return !this.hasMaster;
    }
    
    @Deprecated
    public boolean verifyMaster(final IMasterLogic logic, final BlockPos pos) {
        return this.master.equals((Object)pos) && this.field_145850_b.func_180495_p(pos) == this.state && this.field_145850_b.func_180495_p(pos).func_177230_c() == this.masterBlock;
    }
    
    @Override
    public boolean verifyMaster(final IMasterLogic logic, final World world, final BlockPos pos) {
        if (this.hasMaster) {
            return this.hasValidMaster();
        }
        this.overrideMaster(pos);
        return true;
    }
    
    @Override
    public void invalidateMaster(final IMasterLogic master, final World w, final BlockPos pos) {
        this.removeMaster();
    }
    
    @Override
    public void notifyMasterOfChange() {
        if (this.hasValidMaster()) {
            final IMasterLogic logic = (IMasterLogic)this.field_145850_b.func_175625_s(this.master);
            logic.notifyChange(this, this.field_174879_c);
        }
    }
    
    public void readCustomNBT(final NBTTagCompound tags) {
        this.hasMaster = tags.func_74767_n("hasMaster");
        if (this.hasMaster) {
            final int xCenter = tags.func_74762_e("xCenter");
            final int yCenter = tags.func_74762_e("yCenter");
            final int zCenter = tags.func_74762_e("zCenter");
            this.master = new BlockPos(xCenter, yCenter, zCenter);
            this.masterBlock = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(tags.func_74779_i("MasterBlockName")));
            this.state = Block.func_176220_d(tags.func_74762_e("masterState"));
        }
    }
    
    public NBTTagCompound writeCustomNBT(final NBTTagCompound tags) {
        tags.func_74757_a("hasMaster", this.hasMaster);
        if (this.hasMaster) {
            tags.func_74768_a("xCenter", this.master.func_177958_n());
            tags.func_74768_a("yCenter", this.master.func_177956_o());
            tags.func_74768_a("zCenter", this.master.func_177952_p());
            tags.func_74778_a("MasterBlockName", ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)this.masterBlock).toString());
            tags.func_74768_a("masterState", Block.func_176210_f(this.state));
        }
        return tags;
    }
    
    public void func_145839_a(final NBTTagCompound tags) {
        super.func_145839_a(tags);
        this.readCustomNBT(tags);
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(NBTTagCompound tags) {
        tags = super.func_189515_b(tags);
        return this.writeCustomNBT(tags);
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeCustomNBT(tag);
        return tag;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        this.readCustomNBT(packet.func_148857_g());
        this.field_145850_b.func_175679_n(this.field_174879_c);
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
    }
    
    @Nonnull
    public World func_145831_w() {
        return this.field_145850_b;
    }
    
    @Deprecated
    public boolean setMaster(final BlockPos pos) {
        if (!this.hasMaster || this.field_145850_b.func_180495_p(this.master) != this.state || this.field_145850_b.func_180495_p(this.master).func_177230_c() != this.masterBlock) {
            this.overrideMaster(pos);
            return true;
        }
        return false;
    }
}
