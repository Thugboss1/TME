// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.multipart;

import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.hammercore.api.handlers.ITileHandler;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Random;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ITickable;
import java.util.ArrayList;
import java.util.HashSet;
import com.zeitheron.hammercore.api.multipart.IRandomDisplayTick;
import java.util.List;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import com.zeitheron.hammercore.api.multipart.MultipartSignature;
import java.util.Set;
import com.zeitheron.hammercore.api.handlers.IHandlerProvider;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileMultipart extends TileSyncableTickable implements IHandlerProvider
{
    private Set<MultipartSignature> signatures;
    private Cuboid6[] lastBaked;
    private boolean hasSyncedOnce;
    private List<MultipartSignature> renderSignatures;
    private Set<IRandomDisplayTick> displayTickable;
    private int lastPlayerCount;
    private int ticksEmpty;
    int syncSignatureCount;
    
    public TileMultipart() {
        this.signatures = new HashSet<MultipartSignature>();
        this.lastBaked = null;
        this.hasSyncedOnce = false;
        this.renderSignatures = new ArrayList<MultipartSignature>();
        this.displayTickable = new HashSet<IRandomDisplayTick>();
        this.lastPlayerCount = 0;
        this.ticksEmpty = 0;
    }
    
    @Override
    public void tick() {
        for (final MultipartSignature signature : this.signatures()) {
            if (signature.getOwner() != this) {
                this.removeMultipart(signature, false);
                return;
            }
            signature.setWorld(this.field_145850_b);
            signature.setPos(this.field_174879_c);
            if (!(signature instanceof ITickable)) {
                continue;
            }
            ((ITickable)signature).func_73660_a();
        }
        if (!this.field_145850_b.field_72995_K && this.signatures().isEmpty()) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
        if (!this.field_145850_b.field_72995_K && this.ticksExisted > 40 && this.hasSyncedOnce) {
            final List<EntityPlayerMP> players = this.field_145850_b.func_72872_a((Class)EntityPlayerMP.class, new AxisAlignedBB(this.field_174879_c).func_72321_a(4.0, 4.0, 4.0));
            if (this.lastPlayerCount == -1 || this.lastPlayerCount != players.size()) {
                this.sync();
            }
            this.lastPlayerCount = players.size();
        }
        if (!this.hasSyncedOnce && !this.field_145850_b.field_72995_K) {
            this.ticksExisted = 0;
            this.hasSyncedOnce = true;
            this.lastPlayerCount = -1;
        }
        if (this.ticksExisted % 40 == 0) {
            this.lastBaked = null;
        }
    }
    
    @Override
    public void sync() {
        super.sync();
        this.lastBaked = this.bakeCuboids();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPreSync(final NBTTagCompound nbt) {
        this.syncSignatureCount = this.signatures.size();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onSynced() {
        if (this.syncSignatureCount != this.signatures.size()) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
            this.field_145850_b.markAndNotifyBlock(this.field_174879_c, this.field_145850_b.func_175726_f(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }
    
    public int getWeakPower(final EnumFacing side) {
        int power = 0;
        for (final MultipartSignature s : this.signatures()) {
            power = Math.max(s.getWeakPower(side), power);
        }
        return power;
    }
    
    public int getStrongPower(final EnumFacing side) {
        int power = 0;
        for (final MultipartSignature s : this.signatures()) {
            power = Math.max(s.getStrongPower(side), power);
        }
        return power;
    }
    
    public List<MultipartSignature> signatures() {
        return this.renderSignatures;
    }
    
    public boolean onBoxActivated(final int boxID, final Cuboid6 box, final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        for (final MultipartSignature s : this.signatures()) {
            if (s != null && box != null && s.getBoundingBox() != null && s.getBoundingBox().func_72326_a(box.aabb())) {
                return s.onSignatureActivated(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
            }
        }
        return false;
    }
    
    public int getLightLevel() {
        int max = 0;
        for (final MultipartSignature s : this.signatures()) {
            max = Math.max(max, s.getLightLevel());
        }
        return max;
    }
    
    public void randomDisplayTick(final Random rand) {
        for (final IRandomDisplayTick rdt : this.displayTickable) {
            rdt.randomDisplayTick(rand);
        }
    }
    
    @Override
    public void readNBT(final NBTTagCompound nbt) {
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            this.hasSyncedOnce = true;
        }
        this.lastBaked = null;
        this.signatures = new HashSet<MultipartSignature>();
        this.renderSignatures = new ArrayList<MultipartSignature>();
        this.displayTickable = new HashSet<IRandomDisplayTick>();
        final NBTTagList list = nbt.func_150295_c("signature", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.internal_addMultipart(MultipartSignature.createAndLoadSignature(list.func_150305_b(i), this));
        }
    }
    
    @Override
    public void writeNBT(final NBTTagCompound nbt) {
        final NBTTagList list = new NBTTagList();
        for (final MultipartSignature s : this.signatures()) {
            final NBTTagCompound tag = new NBTTagCompound();
            s.writeSignature(tag);
            list.func_74742_a((NBTBase)tag);
        }
        nbt.func_74782_a("signature", (NBTBase)list);
    }
    
    public int getNextSignatureIndex() {
        return this.signatures().size();
    }
    
    public boolean canPlace_def(final MultipartSignature signature) {
        final AxisAlignedBB aabb = signature.getBoundingBox();
        for (final MultipartSignature s : this.signatures()) {
            if (s.getBoundingBox() != null && s.getBoundingBox().func_72326_a(aabb) && !s.isReplaceable() && s.doesMindCollision(signature.getBoundingBox(), aabb.func_111270_a(signature.getBoundingBox()))) {
                return false;
            }
        }
        return true;
    }
    
    public boolean canPlace(final MultipartSignature signature) {
        return signature.canPlaceInto(this);
    }
    
    public boolean addMultipart(final MultipartSignature signature) {
        if (!this.canPlace(signature)) {
            return false;
        }
        this.internal_addMultipart(signature);
        return true;
    }
    
    private void internal_addMultipart(final MultipartSignature signature) {
        signature.setPos(this.field_174879_c);
        signature.setWorld(this.field_145850_b);
        signature.setOwner(this);
        final Set<MultipartSignature> signs_new = new HashSet<MultipartSignature>(this.signatures);
        signs_new.add(signature);
        this.signatures = signs_new;
        if (signature instanceof IRandomDisplayTick) {
            final Set<IRandomDisplayTick> ticks = new HashSet<IRandomDisplayTick>(this.displayTickable);
            ticks.add((IRandomDisplayTick)signature);
            this.displayTickable = ticks;
        }
        this.renderSignatures = new ArrayList<MultipartSignature>(signs_new);
        this.lastBaked = null;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.sync();
        }
    }
    
    public void removeMultipart(final MultipartSignature signature, final boolean spawnDrop) {
        if (!this.signatures.contains(signature)) {
            return;
        }
        signature.onRemoved(spawnDrop);
        final Set<MultipartSignature> signs_new = new HashSet<MultipartSignature>(this.signatures);
        signs_new.remove(signature);
        this.signatures = signs_new;
        this.renderSignatures = new ArrayList<MultipartSignature>(this.signatures);
        signature.setOwner(null);
        if (signature instanceof IRandomDisplayTick) {
            final Set<IRandomDisplayTick> ticks = new HashSet<IRandomDisplayTick>(this.displayTickable);
            ticks.remove(signature);
            this.displayTickable = ticks;
        }
        this.lastBaked = null;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.sync();
        }
    }
    
    public MultipartSignature getSignature(final Vec3d pos) {
        if (this.signatures().size() > 100) {
            this.field_145850_b.func_175655_b(this.func_174877_v(), false);
        }
        for (final MultipartSignature s : this.signatures()) {
            if (s.getBoundingBox() != null && s.getBoundingBox().func_189973_a(pos.func_72441_c(-1.0E-4, -1.0E-4, -1.0E-4), pos.func_72441_c(1.0E-4, 1.0E-4, 1.0E-4))) {
                return s;
            }
        }
        return null;
    }
    
    public Cuboid6[] getCuboids() {
        if (this.lastBaked == null) {
            this.lastBaked = this.bakeCuboids();
        }
        return this.lastBaked;
    }
    
    public Cuboid6[] bakeCuboids() {
        final List<Cuboid6> cubs = new ArrayList<Cuboid6>();
        for (final MultipartSignature signature : this.signatures()) {
            cubs.add(new Cuboid6(signature.getBoundingBox()));
        }
        return cubs.toArray(new Cuboid6[0]);
    }
    
    @Override
    public <T extends ITileHandler> T getHandler(final EnumFacing facing, final Class<T> handler, final Object... params) {
        for (final MultipartSignature signature : this.signatures()) {
            final IHandlerProvider provider = Cast.cast(signature, IHandlerProvider.class);
            if (provider != null) {
                final T h = provider.getHandler(facing, handler, params);
                if (handler != null) {
                    return h;
                }
                continue;
            }
        }
        return null;
    }
    
    @Override
    public <T extends ITileHandler> boolean hasHandler(final EnumFacing facing, final Class<T> handler, final Object... params) {
        for (final MultipartSignature signature : this.signatures()) {
            final IHandlerProvider provider = Cast.cast(signature, IHandlerProvider.class);
            if (provider != null && provider.hasHandler(facing, handler, params)) {
                return true;
            }
        }
        return false;
    }
}
