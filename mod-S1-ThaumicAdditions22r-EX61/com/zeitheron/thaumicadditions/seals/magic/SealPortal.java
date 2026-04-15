// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals.magic;

import net.minecraft.client.resources.I18n;
import com.zeitheron.thaumicadditions.api.seals.SealCombination;
import java.util.HashSet;
import com.zeitheron.hammercore.api.lighting.ColoredLight;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import java.util.ConcurrentModificationException;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.thaumicadditions.client.seal.PortalRenderer;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.seals.SealChunkLoader;
import com.google.common.base.Objects;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import com.zeitheron.hammercore.utils.TeleporterDimPos;
import com.zeitheron.thaumicadditions.utils.TP;
import com.zeitheron.thaumicadditions.net.PacketReorientPlayer;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.thaumicadditions.net.PacketTP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.world.World;
import com.zeitheron.thaumicadditions.entity.EntitySealViewer;
import net.minecraft.item.ItemStack;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Map;
import java.util.Set;
import com.zeitheron.hammercore.api.lighting.impl.IGlowingEntity;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;

public class SealPortal extends SealInstance implements IGlowingEntity
{
    public static Set<Long> CHUNKS;
    public static final Map<Side, Map<String, Map<Aspect, Map<Integer, List<Long>>>>> NETWORKS;
    public Object txRender;
    public ItemStack target;
    public EntitySealViewer viewer;
    public int cooldown;
    public int holeSize;
    public int targetHoleSize;
    public Long bound;
    public Long lastbound;
    
    public static List<Long> getNetwork(final Aspect item, final World world, final String player) {
        final Side s = world.field_72995_K ? Side.CLIENT : Side.SERVER;
        Map<String, Map<Aspect, Map<Integer, List<Long>>>> NT = SealPortal.NETWORKS.get(s);
        if (NT == null) {
            SealPortal.NETWORKS.put(s, NT = new HashMap<String, Map<Aspect, Map<Integer, List<Long>>>>());
        }
        Map<Aspect, Map<Integer, List<Long>>> lnets = NT.get(player);
        if (lnets == null) {
            NT.put(player, lnets = new HashMap<Aspect, Map<Integer, List<Long>>>());
        }
        Map<Integer, List<Long>> nets = lnets.get(item);
        if (nets == null) {
            lnets.put(item, nets = new HashMap<Integer, List<Long>>());
        }
        List<Long> parts = nets.get(world.field_73011_w.getDimension());
        if (parts == null) {
            nets.put(world.field_73011_w.getDimension(), parts = new ArrayList<Long>());
        }
        return parts;
    }
    
    public SealPortal(final TileSeal seal) {
        super(seal);
    }
    
    @SideOnly(Side.CLIENT)
    public void acceptChunks() {
        if (this.bound == null) {
            return;
        }
        final World w = this.seal.func_145831_w();
        if (!w.field_72995_K) {
            return;
        }
        final BlockPos rp = BlockPos.func_177969_a((long)this.bound);
        final ChunkProviderClient cpc = (ChunkProviderClient)w.func_72863_F();
        if (rp != null && this.holeSize > 0) {
            final int cx = rp.func_177958_n() >> 4;
            final int cz = rp.func_177952_p() >> 4;
            if (!cpc.func_191062_e(cx, cz) || cpc.func_186025_d(cx, cz).func_76621_g()) {
                cpc.func_73158_c(cx, cz);
                SealPortal.CHUNKS.add(ChunkPos.func_77272_a(cx, cz));
            }
        }
    }
    
    @Override
    public void onEntityCollisionWithSeal(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (entityIn instanceof EntitySealViewer) {
            return;
        }
        if (entityIn.func_174813_aQ().func_72326_a(state.func_185900_c((IBlockAccess)worldIn, pos).func_186670_a(pos).func_186662_g(0.4)) && this.cooldown <= 0 && this.bound != null) {
            final WorldLocation loc = new WorldLocation(worldIn, BlockPos.func_177969_a((long)this.bound));
            final TileSeal tile = (TileSeal)loc.getTileOfType((Class)TileSeal.class);
            if (tile != null) {
                final EnumFacing towards = tile.orientation;
                final BlockPos tp = tile.func_174877_v().func_177972_a(towards);
                final double x = tp.func_177958_n() + 0.5;
                double y = tp.func_177956_o() - 1;
                final double z = tp.func_177952_p() + 0.5;
                final BlockPos target = new BlockPos(x, y, z);
                if (!tile.func_145831_w().func_175623_d(target)) {
                    ++y;
                }
                float yaw = entityIn.field_70177_z;
                switch (towards.ordinal()) {
                    case 2: {
                        yaw = 180.0f;
                        break;
                    }
                    case 3: {
                        yaw = 0.0f;
                        break;
                    }
                    case 4: {
                        yaw = 90.0f;
                        break;
                    }
                    case 5: {
                        yaw = 270.0f;
                        break;
                    }
                }
                entityIn.field_70177_z = yaw;
                if (!worldIn.field_72995_K) {
                    if (entityIn instanceof EntityPlayer) {
                        if (entityIn instanceof EntityPlayerMP) {
                            final EntityPlayerMP mp = (EntityPlayerMP)entityIn;
                            final PacketTP tpp = new PacketTP();
                            tpp.target = new Vec3d(x, y, z);
                            HCNet.INSTANCE.sendTo((IPacket)tpp, mp);
                            final PacketReorientPlayer prp = new PacketReorientPlayer();
                            prp.yaw = yaw;
                            HCNet.INSTANCE.sendTo((IPacket)prp, mp);
                        }
                        else {
                            TP.teleport((EntityPlayer)entityIn, x, y, z);
                        }
                    }
                    else {
                        TeleporterDimPos.of(x, y, z, worldIn.field_73011_w.getDimension()).teleport(entityIn);
                    }
                }
                final SealInstance combo = tile.instance;
                if (combo instanceof SealPortal) {
                    final SealPortal portal = (SealPortal)combo;
                    portal.cooldown = 60;
                    portal.holeSize = 0;
                }
                this.cooldown = 60;
                this.holeSize = 0;
                SoundUtil.playSoundEffect(this.seal.getLocation(), "minecraft:entity.endermen.teleport", 1.0f, 1.0f, SoundCategory.BLOCKS);
                SoundUtil.playSoundEffect(tile.getLocation(), "minecraft:entity.endermen.teleport", 1.0f, 1.0f, SoundCategory.BLOCKS);
                this.seal.sync();
                tile.sync();
            }
        }
    }
    
    @Override
    public boolean onSealActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (hand != EnumHand.MAIN_HAND) {
            return false;
        }
        final List<Long> positions = getNetwork(this.seal.getSymbol(2), this.seal.func_145831_w(), this.seal.placer.get());
        while (positions.contains(null)) {
            positions.remove(null);
        }
        final Long oldbound = this.bound;
        int j = positions.indexOf(this.bound);
        int attempts = positions.size() + 2;
        boolean ok = false;
        while (attempts > 0) {
            j = ++j % positions.size();
            this.bound = positions.get(j);
            --attempts;
            if (positions.indexOf(this.bound) != -1 && this.bound != null && !Objects.equal((Object)this.bound, (Object)oldbound) && !Objects.equal((Object)pos.func_177986_g(), (Object)positions.get(j))) {
                ok = true;
                this.cooldown += 5;
                break;
            }
        }
        this.seal.sync();
        HCNet.swingArm(playerIn, hand);
        SoundUtil.playSoundEffect(this.seal.getLocation(), "thaumadditions:pclose", 1.0f, 1.0f, SoundCategory.BLOCKS);
        return true;
    }
    
    @Override
    public void onSealBreak() {
        if (this.viewer != null) {
            this.viewer.func_70106_y();
            this.viewer = null;
            SealChunkLoader.INSTANCE.relaxChunk(this.seal.func_145831_w().field_73011_w.getDimension(), this.seal.getLocation().getChunk().field_76635_g, this.seal.getLocation().getChunk().field_76647_h);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.cooldown = nbt.func_74762_e("Cooldown");
        this.target = new ItemStack(nbt.func_74775_l("Target"));
        this.targetHoleSize = nbt.func_74762_e("TargetHoleSize");
        if (nbt.func_150297_b("Bound", 4)) {
            this.bound = nbt.func_74763_f("Bound");
        }
        else {
            this.bound = null;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void render() {
        if (this.txRender != null) {
            try {
                ((PortalRenderer)this.txRender).doRender = true;
            }
            catch (final Throwable t) {}
        }
    }
    
    @Override
    public void tick() {
        if (this.seal.getLocation().getRedstone() > 0) {
            this.cooldown = 2;
        }
        if (this.cooldown > 0) {
            --this.cooldown;
            if (this.cooldown == 0) {
                this.seal.sendChangesToNearby();
            }
        }
        if (!Objects.equal((Object)this.lastbound, (Object)this.bound) && this.viewer != null) {
            this.viewer.func_70106_y();
            this.viewer = null;
        }
        this.lastbound = this.bound;
        final BlockPos pos = this.seal.func_174877_v();
        final EnumFacing face = this.seal.orientation;
        final float spreadNegX = (face.func_176740_k() != EnumFacing.Axis.X) ? 1.0f : ((face == EnumFacing.WEST) ? 0.5f : 0.0f);
        final float spreadNegY = (face.func_176740_k() != EnumFacing.Axis.Y) ? 1.0f : ((face == EnumFacing.DOWN) ? 0.5f : 0.0f);
        final float spreadNegZ = (face.func_176740_k() != EnumFacing.Axis.Z) ? 1.0f : ((face == EnumFacing.NORTH) ? 0.5f : 0.0f);
        final float spreadPosX = (face.func_176740_k() != EnumFacing.Axis.X) ? 1.0f : ((face == EnumFacing.EAST) ? 0.5f : 0.0f);
        final float spreadPosY = (face.func_176740_k() != EnumFacing.Axis.Y) ? 1.0f : ((face == EnumFacing.UP) ? 0.5f : 0.0f);
        final float spreadPosZ = (face.func_176740_k() != EnumFacing.Axis.Z) ? 1.0f : ((face == EnumFacing.SOUTH) ? 0.5f : 0.0f);
        final World w = this.seal.func_145831_w();
        final List<Entity> ents = this.seal.func_145831_w().func_175647_a((Class)Entity.class, new AxisAlignedBB((double)(pos.func_177958_n() - spreadNegX), (double)(pos.func_177956_o() - spreadNegY), (double)(pos.func_177952_p() - spreadNegZ), (double)(pos.func_177958_n() + spreadPosX + 1.0f), (double)(pos.func_177956_o() + spreadPosY + 1.0f), (double)(pos.func_177952_p() + spreadPosZ + 1.0f)), e -> !(e instanceof EntitySealViewer));
        final int prevHoleSize = this.holeSize;
        final int ths = this.targetHoleSize;
        if (!w.field_72995_K) {
            this.targetHoleSize = ((ents.isEmpty() || this.cooldown > 0) ? 0 : 5);
            if (ths != this.targetHoleSize) {
                this.seal.sendChangesToNearby();
            }
        }
        this.holeSize += Math.min(Math.max(-1, this.targetHoleSize - this.holeSize), 1);
        final List<Long> positions = getNetwork(this.seal.getSymbol(2), this.seal.func_145831_w(), this.seal.placer.get());
        while (positions.contains(null)) {
            positions.remove(null);
        }
        final long lpos = pos.func_177986_g();
        if (!positions.contains(lpos)) {
            positions.add(lpos);
        }
        for (int i = 0; i < positions.size(); ++i) {
            final BlockPos rp = BlockPos.func_177969_a((long)positions.get(i));
            final TileSeal seal = (TileSeal)Cast.cast((Object)w.func_175625_s(rp), (Class)TileSeal.class);
            if (seal == null || !(seal.instance instanceof SealPortal)) {
                positions.remove(i);
            }
        }
        if (prevHoleSize == 0 && this.holeSize > 0 && !w.field_72995_K) {
            SoundUtil.playSoundEffect(this.seal.getLocation(), "thaumadditions:popen", 1.0f, 1.0f, SoundCategory.BLOCKS);
        }
        if (prevHoleSize > 0 && this.holeSize == 0 && !w.field_72995_K) {
            SoundUtil.playSoundEffect(this.seal.getLocation(), "thaumadditions:pclose", 1.0f, 1.0f, SoundCategory.BLOCKS);
        }
        Label_0860: {
            if (this.bound != null && positions.indexOf(this.bound) != -1) {
                if (!Objects.equal((Object)this.bound, (Object)this.seal.func_174877_v().func_177986_g())) {
                    break Label_0860;
                }
            }
            try {
                for (final Long l : positions) {
                    if (l == null) {
                        continue;
                    }
                    final WorldLocation loc = new WorldLocation(this.seal.func_145831_w(), BlockPos.func_177969_a((long)l));
                    if (Objects.equal((Object)l, (Object)this.seal.func_174877_v().func_177986_g())) {
                        continue;
                    }
                    this.bound = l;
                    break;
                }
            }
            catch (final ConcurrentModificationException ex) {}
        }
        if (w.field_72995_K) {
            try {
                this.render();
            }
            catch (final Throwable t) {}
        }
        if (!w.field_72995_K) {
            SealChunkLoader.INSTANCE.forceChunk(this.seal.func_145831_w().field_73011_w.getDimension(), this.seal.getLocation().getChunk().field_76635_g, this.seal.getLocation().getChunk().field_76647_h);
        }
        if (!w.field_72995_K && this.bound != null) {
            final BlockPos rpos = BlockPos.func_177969_a((long)this.bound);
            final TileSeal seal2 = (TileSeal)Cast.cast((Object)w.func_175625_s(rpos), (Class)TileSeal.class);
            if (seal2 != null) {
                final SealPortal portal = (SealPortal)Cast.cast((Object)seal2.instance, (Class)SealPortal.class);
                final boolean changed = this.target == null || seal2.stack.get().func_77969_a(this.target);
                if (portal != null) {
                    this.target = seal2.stack.get();
                }
                if (changed) {
                    seal2.sendChangesToNearby();
                }
            }
            else {
                this.bound = null;
            }
        }
        if (w.field_72995_K && this.bound != null) {
            final BlockPos rp2 = BlockPos.func_177969_a((long)this.bound);
            final TileSeal remote = (TileSeal)Cast.cast((Object)w.func_175625_s(rp2), (Class)TileSeal.class);
            if (remote != null && this.viewer == null) {
                final SealPortal portal = (SealPortal)Cast.cast((Object)remote.instance, (Class)SealPortal.class);
                if (portal != null) {
                    w.func_72838_d((Entity)(this.viewer = new EntitySealViewer(w, remote.func_174877_v().func_177958_n(), remote.func_174877_v().func_177956_o(), remote.func_174877_v().func_177952_p(), remote.orientation)));
                }
            }
            else {
                this.acceptChunks();
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Cooldown", this.cooldown);
        nbt.func_74768_a("TargetHoleSize", this.targetHoleSize);
        if (this.target != null) {
            nbt.func_74782_a("Target", (NBTBase)this.target.serializeNBT());
        }
        if (this.bound != null) {
            nbt.func_74772_a("Bound", (long)this.bound);
        }
        return nbt;
    }
    
    public ColoredLight produceColoredLight(final float partialTicks) {
        final float rad = (this.targetHoleSize > 0) ? Math.min(this.holeSize + partialTicks, 5.0f) : Math.max(this.holeSize - partialTicks, 0.0f);
        return ColoredLight.builder().pos(this.seal.func_174877_v()).color(13434879, false).radius(rad).build();
    }
    
    static {
        SealPortal.CHUNKS = new HashSet<Long>();
        NETWORKS = new HashMap<Side, Map<String, Map<Aspect, Map<Integer, List<Long>>>>>();
    }
    
    public static class PortalSealCombination extends SealCombination
    {
        public PortalSealCombination() {
            super(null, null, null);
        }
        
        @Override
        public String getRender(final TileSeal seal, final int index) {
            return "com.zeitheron.thaumicadditions.client.seal.TARSealRenders.renderPortal";
        }
        
        @Override
        public boolean isValid(final TileSeal seal) {
            return seal.getSymbol(0) == Aspect.MAGIC && seal.getSymbol(1) == Aspect.AIR;
        }
        
        @Override
        public String toString() {
            return Aspect.MAGIC.getName() + ", " + Aspect.AIR.getName() + ", Any";
        }
        
        @Override
        public String getDescription(final TileSeal seal) {
            final Aspect a;
            if ((a = seal.getSymbol(2)) != null) {
                return I18n.func_135052_a("seal.thaumadditions:portalb", new Object[] { a.getName() });
            }
            return I18n.func_135052_a("seal.thaumadditions:portala", new Object[0]);
        }
    }
}
