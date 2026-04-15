// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.HammerCore;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.client.particle.Particle;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.proxy.ParticleProxy_Client;
import com.zeitheron.hammercore.client.particle.ParticleDiggingState;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.api.handlers.IHandlerProvider;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.Entity;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import com.zeitheron.hammercore.net.props.NetPropertyAbstract;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;
import java.security.SecureRandom;
import com.zeitheron.hammercore.net.props.IPropertyChangeHandler;

public abstract class MultipartSignature implements IPropertyChangeHandler
{
    protected static final SecureRandom RANDOM;
    protected boolean reRenderRequired;
    protected TileMultipart owner;
    protected World world;
    protected BlockPos pos;
    protected IBlockState state;
    int changes;
    final List<NetPropertyAbstract> properties;
    
    public MultipartSignature() {
        this.reRenderRequired = false;
        this.changes = 0;
        this.properties = new ArrayList<NetPropertyAbstract>();
    }
    
    public final void setOwner(final TileMultipart owner) {
        this.owner = owner;
    }
    
    public final TileMultipart getOwner() {
        return this.owner;
    }
    
    public final void requestSync() {
        if (this.owner != null) {
            this.owner.sendChangesToNearby();
        }
    }
    
    public final IBlockState getState() {
        return this.state;
    }
    
    public final void setState(final IBlockState state) {
        this.state = state;
    }
    
    public final void setWorld(final World worldIn) {
        this.world = worldIn;
    }
    
    public final void setPos(final BlockPos posIn) {
        this.pos = posIn;
    }
    
    public ItemStack getPickBlock(final EntityPlayer player) {
        return ItemStack.field_190927_a;
    }
    
    public SoundType getSoundType(final EntityPlayer player) {
        if (this.getState() != null) {
            return this.getState().func_177230_c().getSoundType(this.getState(), this.world, this.pos, (Entity)player);
        }
        return SoundType.field_185851_d;
    }
    
    protected float getMultipartHardness(final EntityPlayer player) {
        return (this.getState() != null) ? this.getState().func_185887_b(this.world, this.pos) : 0.0f;
    }
    
    public float getHardness(final EntityPlayer player) {
        final float hardness = this.getMultipartHardness(player);
        if (hardness < 0.0f || this.getState() == null) {
            return 0.0f;
        }
        if (!ForgeHooks.canHarvestBlock(this.getState().func_177230_c(), player, (IBlockAccess)this.world, this.pos)) {
            return player.getDigSpeed(this.getState(), this.pos) / hardness / 100.0f;
        }
        return player.getDigSpeed(this.getState(), this.pos) / hardness / 30.0f;
    }
    
    public IHandlerProvider getProvider(final EnumFacing toFace) {
        IHandlerProvider provider = this.owner;
        if (this.world != null && this.world.func_175667_e(this.pos.func_177972_a(toFace))) {
            provider = WorldUtil.cast(this.world, IHandlerProvider.class);
        }
        return (provider != null) ? provider : this.owner;
    }
    
    public int getWeakPower(final EnumFacing side) {
        return 0;
    }
    
    public int getStrongPower(final EnumFacing side) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void addHitEffects(final World worldObj, final RayTraceResult target, final ParticleManager manager) {
        final IBlockState state = this.getState();
        if (state != null && state.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
            final int i = this.pos.func_177958_n();
            final int j = this.pos.func_177956_o();
            final int k = this.pos.func_177952_p();
            final float f = 0.1f;
            final AxisAlignedBB axisalignedbb = this.getBoundingBox();
            double d0 = i + MultipartSignature.RANDOM.nextDouble() * (axisalignedbb.field_72336_d - axisalignedbb.field_72340_a - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72340_a;
            double d2 = j + MultipartSignature.RANDOM.nextDouble() * (axisalignedbb.field_72337_e - axisalignedbb.field_72338_b - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72338_b;
            double d3 = k + MultipartSignature.RANDOM.nextDouble() * (axisalignedbb.field_72334_f - axisalignedbb.field_72339_c - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72339_c;
            final EnumFacing side = target.field_178784_b;
            if (side == EnumFacing.DOWN) {
                d2 = j + axisalignedbb.field_72338_b - 0.10000000149011612;
            }
            if (side == EnumFacing.UP) {
                d2 = j + axisalignedbb.field_72337_e + 0.10000000149011612;
            }
            if (side == EnumFacing.NORTH) {
                d3 = k + axisalignedbb.field_72339_c - 0.10000000149011612;
            }
            if (side == EnumFacing.SOUTH) {
                d3 = k + axisalignedbb.field_72334_f + 0.10000000149011612;
            }
            if (side == EnumFacing.WEST) {
                d0 = i + axisalignedbb.field_72340_a - 0.10000000149011612;
            }
            if (side == EnumFacing.EAST) {
                d0 = i + axisalignedbb.field_72336_d + 0.10000000149011612;
            }
            ParticleProxy_Client.queueParticleSpawn(new ParticleDiggingState(worldObj, d0, d2, d3, 0.0, 0.0, 0.0, state).func_174846_a(this.pos).func_70543_e(0.2f).func_70541_f(0.6f));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final int i = 4;
        if (this.getState() != null) {
            for (int j = 0; j < i; ++j) {
                for (int k = 0; k < i; ++k) {
                    for (int l = 0; l < i; ++l) {
                        final double d0 = (j + 0.5) / 4.0;
                        final double d2 = (k + 0.5) / 4.0;
                        final double d3 = (l + 0.5) / 4.0;
                        ParticleProxy_Client.queueParticleSpawn((Particle)new ParticleDiggingState(world, pos.func_177958_n() + d0, pos.func_177956_o() + d2, pos.func_177952_p() + d3, d0 - 0.5, d2 - 0.5, d3 - 0.5, this.getState()).func_174846_a(pos));
                    }
                }
            }
        }
    }
    
    public boolean isReplaceable() {
        return false;
    }
    
    public boolean canPlaceInto(final TileMultipart tmp) {
        return tmp != null && tmp.canPlace_def(this);
    }
    
    public boolean canConnectRedstone(final EnumFacing side) {
        return false;
    }
    
    public boolean onSignatureActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public int getLightLevel() {
        return 0;
    }
    
    public final NBTTagCompound writeNBT(final NBTTagCompound nbt) {
        final NBTTagList props = new NBTTagList();
        for (final NetPropertyAbstract prop : this.properties) {
            final NBTTagCompound tag = new NBTTagCompound();
            prop.writeToNBT(tag);
            tag.func_74778_a("Class", prop.getClass().getName());
            tag.func_74768_a("Id", this.properties.indexOf(prop));
            props.func_74742_a((NBTBase)tag);
        }
        nbt.func_74782_a("Properties", (NBTBase)props);
        final NBTTagCompound tag2 = new NBTTagCompound();
        this.writeToNBT(tag2);
        nbt.func_74782_a("Tags", (NBTBase)tag2);
        return nbt;
    }
    
    public final void readNBT(final NBTTagCompound nbt) {
        final NBTTagList props = nbt.func_150295_c("Properties", 10);
        for (int i = 0; i < props.func_74745_c(); ++i) {
            try {
                final NBTTagCompound tag = props.func_150305_b(i);
                final int id = tag.func_74762_e("Id");
                if (this.properties.size() > id) {
                    final NetPropertyAbstract prop = this.properties.get(id);
                    prop.readFromNBT(tag);
                }
            }
            catch (final Throwable t) {}
        }
        this.readFromNBT(nbt.func_74775_l("Tags"));
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
    }
    
    public abstract AxisAlignedBB getBoundingBox();
    
    public boolean doesMindCollision(final AxisAlignedBB otherAABB, final AxisAlignedBB collisionAABB) {
        return true;
    }
    
    public static MultipartSignature createAndLoadSignature(final NBTTagCompound nbt, final TileMultipart tmp) {
        try {
            final MultipartSignature signature = (MultipartSignature)Class.forName(nbt.func_74779_i("class")).newInstance();
            signature.setOwner(tmp);
            signature.setWorld(tmp.func_145831_w());
            signature.setPos(tmp.func_174877_v());
            signature.readSignature(nbt);
            return signature;
        }
        catch (final Throwable err) {
            HammerCore.LOG.error("Failed to load signature for " + nbt.func_74779_i("class") + "! This is a bug!");
            err.printStackTrace();
            return null;
        }
    }
    
    public void onRemoved(final boolean spawnDrop) {
        if (spawnDrop && !this.world.field_72995_K && this.state != null) {
            for (final ItemStack stack : this.state.func_177230_c().getDrops((IBlockAccess)this.world, this.pos, this.state, 0)) {
                WorldUtil.spawnItemStack(this.world, this.pos, stack);
            }
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
    }
    
    public final NBTTagCompound writeSignature(final NBTTagCompound nbt) {
        nbt.func_74778_a("class", this.getClass().getName());
        if (this.state != null) {
            nbt.func_74778_a("block", this.state.func_177230_c().getRegistryName().toString());
            nbt.func_74768_a("meta", this.state.func_177230_c().func_176201_c(this.state));
        }
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeToNBT(tag);
        nbt.func_74782_a("nbt", (NBTBase)tag);
        return nbt;
    }
    
    public final void readSignature(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("block", 8) && nbt.func_150297_b("meta", 3)) {
            this.state = ((Block)GameRegistry.findRegistry((Class)Block.class).getValue(new ResourceLocation(nbt.func_74779_i("block")))).func_176203_a(nbt.func_74762_e("meta"));
        }
        this.pos = new BlockPos(nbt.func_74762_e("x"), nbt.func_74762_e("y"), nbt.func_74762_e("z"));
        this.readFromNBT(nbt.func_74775_l("nbt"));
    }
    
    @Override
    public int registerProperty(final NetPropertyAbstract prop) {
        if (this.properties.contains(prop)) {
            return this.properties.indexOf(prop);
        }
        this.properties.add(prop);
        return this.properties.size() - 1;
    }
    
    @Override
    public void load(final int id, final NBTTagCompound nbt) {
        if (id >= 0 && id < this.properties.size()) {
            this.properties.get(id).readFromNBT(nbt);
        }
    }
    
    @Override
    public void notifyOfChange(final NetPropertyAbstract prop) {
    }
    
    @Override
    public void sendChangesToNearby() {
        this.requestSync();
    }
    
    static {
        RANDOM = new SecureRandom();
    }
}
