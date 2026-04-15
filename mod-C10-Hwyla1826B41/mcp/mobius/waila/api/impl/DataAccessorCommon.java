// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import net.minecraft.util.EnumFacing;
import mcp.mobius.waila.utils.NBTUtil;
import mcp.mobius.waila.utils.ModIdentification;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaCommonAccessor;

public class DataAccessorCommon implements IWailaCommonAccessor, IWailaDataAccessor, IWailaEntityAccessor
{
    public static DataAccessorCommon instance;
    public World world;
    public EntityPlayer player;
    public RayTraceResult mop;
    public Vec3d renderingvec;
    public Block block;
    public IBlockState state;
    public BlockPos pos;
    public int blockID;
    public String blockResource;
    public int metadata;
    public TileEntity tileEntity;
    public Entity entity;
    public NBTTagCompound remoteNbt;
    public long timeLastUpdate;
    public double partialFrame;
    public ItemStack stack;
    
    public DataAccessorCommon() {
        this.renderingvec = null;
        this.block = Blocks.field_150350_a;
        this.state = Blocks.field_150350_a.func_176223_P();
        this.pos = BlockPos.field_177992_a;
        this.blockID = -1;
        this.blockResource = Blocks.field_150350_a.getRegistryName().toString();
        this.metadata = -1;
        this.remoteNbt = null;
        this.timeLastUpdate = System.currentTimeMillis();
        this.stack = ItemStack.field_190927_a;
    }
    
    public void set(final World _world, final EntityPlayer _player, final RayTraceResult _mop) {
        this.set(_world, _player, _mop, null, 0.0);
    }
    
    public void set(final World _world, final EntityPlayer _player, final RayTraceResult _mop, final Entity viewEntity, final double partialTicks) {
        this.world = _world;
        this.player = _player;
        this.mop = _mop;
        if (this.mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            this.pos = _mop.func_178782_a();
            this.state = this.world.func_180495_p(this.pos);
            this.block = this.state.func_177230_c();
            this.metadata = this.state.func_177230_c().func_176201_c(this.state);
            this.tileEntity = this.world.func_175625_s(this.pos);
            this.entity = null;
            this.blockID = Block.func_149682_b(this.block);
            this.blockResource = this.block.getRegistryName().toString();
            this.stack = this.block.getPickBlock(this.state, this.mop, this.world, this.pos, this.player);
            if (this.stack == null) {
                throw new NullPointerException(this.block.getRegistryName() + " from mod " + ModIdentification.findModContainer(this.block.getRegistryName().func_110624_b()).getName() + " returned a null ItemStack in getPickBlock(...). Please report this to them.");
            }
        }
        else if (this.mop.field_72313_a == RayTraceResult.Type.ENTITY) {
            this.pos = new BlockPos(_mop.field_72308_g);
            this.state = Blocks.field_150350_a.func_176223_P();
            this.block = Blocks.field_150350_a;
            this.blockID = -1;
            this.metadata = -1;
            this.tileEntity = null;
            this.stack = ItemStack.field_190927_a;
            this.entity = _mop.field_72308_g;
        }
        if (viewEntity != null) {
            final double px = viewEntity.field_70142_S + (viewEntity.field_70165_t - viewEntity.field_70142_S) * partialTicks;
            final double py = viewEntity.field_70137_T + (viewEntity.field_70163_u - viewEntity.field_70137_T) * partialTicks;
            final double pz = viewEntity.field_70136_U + (viewEntity.field_70161_v - viewEntity.field_70136_U) * partialTicks;
            this.renderingvec = new Vec3d(this.pos.func_177958_n() - px, this.pos.func_177956_o() - py, this.pos.func_177952_p() - pz);
            this.partialFrame = partialTicks;
        }
    }
    
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public Block getBlock() {
        return this.block;
    }
    
    @Override
    public int getBlockID() {
        return this.blockID;
    }
    
    @Override
    public int getMetadata() {
        return this.metadata;
    }
    
    @Override
    public IBlockState getBlockState() {
        return this.state;
    }
    
    @Override
    public TileEntity getTileEntity() {
        return this.tileEntity;
    }
    
    @Override
    public Entity getEntity() {
        return this.entity;
    }
    
    @Override
    public BlockPos getPosition() {
        return this.pos;
    }
    
    @Override
    public RayTraceResult getMOP() {
        return this.mop;
    }
    
    @Override
    public Vec3d getRenderingPosition() {
        return this.renderingvec;
    }
    
    @Override
    public NBTTagCompound getNBTData() {
        if (this.tileEntity != null && this.isTagCorrectTileEntity(this.remoteNbt)) {
            return this.remoteNbt;
        }
        if (this.entity != null && this.isTagCorrectEntity(this.remoteNbt)) {
            return this.remoteNbt;
        }
        if (this.tileEntity != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            try {
                this.tileEntity.func_189515_b(tag);
            }
            catch (final Exception ex) {}
            return tag;
        }
        if (this.entity != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            this.entity.func_189511_e(tag);
            return tag;
        }
        return new NBTTagCompound();
    }
    
    public void setNBTData(final NBTTagCompound tag) {
        this.remoteNbt = tag;
    }
    
    private boolean isTagCorrectTileEntity(final NBTTagCompound tag) {
        if (tag == null || !tag.func_74764_b("WailaX")) {
            this.timeLastUpdate = System.currentTimeMillis() - 250L;
            return false;
        }
        final int x = tag.func_74762_e("WailaX");
        final int y = tag.func_74762_e("WailaY");
        final int z = tag.func_74762_e("WailaZ");
        if (x == this.mop.func_178782_a().func_177958_n() && y == this.mop.func_178782_a().func_177956_o() && z == this.mop.func_178782_a().func_177952_p()) {
            return true;
        }
        this.timeLastUpdate = System.currentTimeMillis() - 250L;
        return false;
    }
    
    private boolean isTagCorrectEntity(final NBTTagCompound tag) {
        if (tag == null || !tag.func_74764_b("WailaEntityID")) {
            this.timeLastUpdate = System.currentTimeMillis() - 250L;
            return false;
        }
        final int id = tag.func_74762_e("WailaEntityID");
        if (id == this.entity.func_145782_y()) {
            return true;
        }
        this.timeLastUpdate = System.currentTimeMillis() - 250L;
        return false;
    }
    
    @Override
    public int getNBTInteger(final NBTTagCompound tag, final String keyname) {
        return NBTUtil.getNBTInteger(tag, keyname);
    }
    
    @Override
    public double getPartialFrame() {
        return this.partialFrame;
    }
    
    @Override
    public EnumFacing getSide() {
        return this.getMOP().field_178784_b;
    }
    
    @Override
    public ItemStack getStack() {
        return this.stack;
    }
    
    public boolean isTimeElapsed(final long time) {
        return System.currentTimeMillis() - this.timeLastUpdate >= time;
    }
    
    public void resetTimer() {
        this.timeLastUpdate = System.currentTimeMillis();
    }
    
    @Override
    public String getBlockQualifiedName() {
        return this.blockResource;
    }
    
    static {
        DataAccessorCommon.instance = new DataAccessorCommon();
    }
}
