// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import com.google.common.cache.CacheBuilder;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import thecodex6824.thaumicaugmentation.common.network.PacketTerraformerWork;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.google.common.math.DoubleMath;
import thaumcraft.api.aura.AuraHelper;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.concurrent.ExecutionException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Biomes;
import java.util.Map;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Deque;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thaumcraft.api.ThaumcraftApiHelper;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeUtil;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.ChunkPos;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.SimpleImpetusConsumer;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aspects.Aspect;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.world.biome.Biome;
import com.google.common.cache.Cache;
import thaumcraft.api.aspects.IEssentiaTransport;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import thaumcraft.api.casters.IInteractWithCaster;
import net.minecraft.tileentity.TileEntity;

public class TileArcaneTerraformer extends TileEntity implements IInteractWithCaster, ITickable, IBreakCallback, IEssentiaTransport
{
    protected static final int MAX_ESSENTIA = 30;
    protected static final Cache<Biome, Object2IntOpenHashMap<Aspect>> BIOME_COSTS;
    protected static final EnumFacing[] VALID_SIDES;
    protected ItemStackHandler inventory;
    protected SimpleImpetusConsumer consumer;
    protected int radius;
    protected ResourceLocation activeBiome;
    protected BlockPos.MutableBlockPos currentPos;
    protected int blocksChecked;
    protected boolean impetusPaid;
    protected boolean essentiaPaid;
    protected boolean visPaid;
    protected Object2IntOpenHashMap<Aspect> essentia;
    protected HashSet<ChunkPos> chunks;
    protected boolean circle;
    protected int ticks;
    
    public TileArcaneTerraformer() {
        this.inventory = new ItemStackHandler(1) {
            protected void onContentsChanged(final int slot) {
                TileArcaneTerraformer.this.func_70296_d();
                TileArcaneTerraformer.this.field_145850_b.func_184138_a(TileArcaneTerraformer.this.field_174879_c, TileArcaneTerraformer.this.field_145850_b.func_180495_p(TileArcaneTerraformer.this.field_174879_c), TileArcaneTerraformer.this.field_145850_b.func_180495_p(TileArcaneTerraformer.this.field_174879_c), 2);
            }
            
            public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
                return stack.hasCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.consumer = new SimpleImpetusConsumer(1, 0);
        this.radius = 16;
        this.currentPos = new BlockPos.MutableBlockPos(0, 0, 0);
        this.essentia = (Object2IntOpenHashMap<Aspect>)new Object2IntOpenHashMap(5);
        this.circle = true;
        this.chunks = new HashSet<ChunkPos>();
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    @Nullable
    public EnumFacing getSideForAspect(final Aspect aspect) {
        if (aspect == Aspect.EXCHANGE) {
            return EnumFacing.DOWN;
        }
        if (aspect == Aspect.FIRE) {
            return EnumFacing.WEST;
        }
        if (aspect == Aspect.AIR) {
            return EnumFacing.NORTH;
        }
        if (aspect == Aspect.WATER) {
            return EnumFacing.EAST;
        }
        if (aspect == Aspect.EARTH) {
            return EnumFacing.SOUTH;
        }
        return null;
    }
    
    @Nullable
    public Aspect getAspectForSide(final EnumFacing side) {
        return this.getAspectForSide(side.func_176745_a());
    }
    
    @Nullable
    public Aspect getAspectForSide(final int side) {
        switch (side) {
            case 0: {
                return Aspect.EXCHANGE;
            }
            case 2: {
                return Aspect.AIR;
            }
            case 3: {
                return Aspect.EARTH;
            }
            case 4: {
                return Aspect.FIRE;
            }
            case 5: {
                return Aspect.WATER;
            }
            default: {
                return null;
            }
        }
    }
    
    public int getRadius() {
        return this.radius;
    }
    
    public void setRadius(final int radius) {
        this.radius = Math.max(Math.min(radius, 32), 1);
        if (!this.field_145850_b.field_72995_K) {
            this.func_70296_d();
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
        }
    }
    
    public boolean isCircle() {
        return this.circle;
    }
    
    public void setCircle(final boolean circle) {
        this.circle = circle;
        if (!this.field_145850_b.field_72995_K) {
            this.func_70296_d();
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
        }
    }
    
    public boolean isRunning() {
        return this.activeBiome != null;
    }
    
    @Nullable
    public ResourceLocation getActiveBiome() {
        return this.activeBiome;
    }
    
    public boolean onCasterRightClick(final World world, final ItemStack stack, final EntityPlayer player, final BlockPos pos, final EnumFacing facing, final EnumHand hand) {
        if (!world.field_72995_K) {
            if (this.activeBiome == null) {
                final ItemStack inv = this.inventory.getStackInSlot(0);
                if (!inv.func_190926_b()) {
                    final IBiomeSelector selected = (IBiomeSelector)inv.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
                    if (selected != null) {
                        this.activeBiome = selected.getBiomeID();
                        this.currentPos.func_181079_c(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                        this.blocksChecked = 0;
                        this.chunks.clear();
                        this.func_70296_d();
                        world.func_184133_a((EntityPlayer)null, pos, SoundsTC.craftstart, SoundCategory.BLOCKS, 0.5f, 1.0f);
                        world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 2);
                    }
                }
            }
            else {
                this.endTerraforming(true);
            }
        }
        return true;
    }
    
    public void endTerraforming(final boolean fail) {
        if (this.activeBiome != null) {
            this.activeBiome = null;
            this.currentPos.func_181079_c(0, 0, 0);
            this.blocksChecked = 0;
            for (final ChunkPos c : this.chunks) {
                final BlockPos base = new BlockPos(c.func_180334_c(), this.field_174879_c.func_177956_o(), c.func_180333_d());
                BiomeUtil.generateNewAura(this.field_145850_b, base, true);
                for (final EnumFacing f : EnumFacing.field_176754_o) {
                    BiomeUtil.generateNewAura(this.field_145850_b, base.func_177967_a(f, 16), true);
                }
            }
            this.chunks.clear();
            this.func_70296_d();
            if (fail) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.craftfail, SoundCategory.BLOCKS, 0.5f, 1.0f);
            }
            else {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.wand, SoundCategory.BLOCKS, 0.5f, 1.0f);
            }
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0 && this.activeBiome != null) {
            final ItemStack inv = this.inventory.getStackInSlot(0);
            if (inv.func_190926_b() || !((IBiomeSelector)inv.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).getBiomeID().equals((Object)this.activeBiome)) {
                this.activeBiome = null;
                this.currentPos.func_181079_c(0, 0, 0);
                this.blocksChecked = 0;
                this.chunks.clear();
                this.func_70296_d();
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.craftfail, SoundCategory.BLOCKS, 0.5f, 1.0f);
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
            }
            else {
                for (final EnumFacing facing : TileArcaneTerraformer.VALID_SIDES) {
                    final Aspect aspect = this.getAspectForSide(facing);
                    if (this.essentia.getInt((Object)aspect) < 30) {
                        final TileEntity tile = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, facing);
                        if (tile != null) {
                            final IEssentiaTransport t = (IEssentiaTransport)tile;
                            if (t.canOutputTo(facing.func_176734_d()) && t.getEssentiaType(facing) == aspect && t.getEssentiaAmount(facing.func_176734_d()) > 0 && t.getSuctionAmount(facing.func_176734_d()) < this.getSuctionAmount(facing) && this.getSuctionAmount(facing) >= t.getMinimumSuction()) {
                                this.essentia.addTo((Object)aspect, t.takeEssentia(aspect, 1, facing.func_176734_d()));
                            }
                        }
                    }
                }
                boolean skipSet = false;
                while (true) {
                    skipSet = false;
                    if (!this.circle || (this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n()) * (this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n()) + (this.currentPos.func_177952_p() - this.field_174879_c.func_177952_p()) * (this.currentPos.func_177952_p() - this.field_174879_c.func_177952_p()) < this.radius * this.radius) {
                        if ((this.activeBiome.equals((Object)IBiomeSelector.RESET) && !BiomeUtil.isNaturalBiomePresent(this.field_145850_b, (BlockPos)this.currentPos)) || (!this.activeBiome.equals((Object)IBiomeSelector.RESET) && !BiomeUtil.areBiomesSame(this.field_145850_b, (BlockPos)this.currentPos, (Biome)Biome.field_185377_q.func_82594_a((Object)this.activeBiome)))) {
                            if (!this.impetusPaid) {
                                final long cost = TAConfig.terraformerImpetusCost.getValue();
                                ConsumeResult consume = this.consumer.consume(cost, true);
                                if (consume.energyConsumed == cost) {
                                    consume = this.consumer.consume(cost, false);
                                    NodeHelper.syncAllImpetusTransactions(consume.paths.keySet());
                                    for (final Map.Entry<Deque<IImpetusNode>, Long> entry : consume.paths.entrySet()) {
                                        NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                                    }
                                    this.impetusPaid = true;
                                    this.func_70296_d();
                                }
                            }
                            if (!this.essentiaPaid) {
                                final Biome biome = (Biome)(this.activeBiome.equals((Object)IBiomeSelector.RESET) ? BiomeUtil.getNaturalBiome(this.field_145850_b, (BlockPos)this.currentPos, Biomes.field_76772_c) : Biome.field_185377_q.func_82594_a((Object)this.activeBiome));
                                Object2IntOpenHashMap<Aspect> neededAspects = null;
                                try {
                                    neededAspects = (Object2IntOpenHashMap<Aspect>)TileArcaneTerraformer.BIOME_COSTS.get((Object)biome, () -> {
                                        final Object2IntOpenHashMap<Aspect> map = (Object2IntOpenHashMap<Aspect>)new Object2IntOpenHashMap();
                                        map.put((Object)Aspect.EXCHANGE, 1);
                                        BiomeDictionary.getTypes(biome).iterator();
                                        final Iterator iterator4;
                                        while (iterator4.hasNext()) {
                                            final BiomeDictionary.Type type = iterator4.next();
                                            final Aspect aspect2 = BiomeUtil.getAspectForType(type, Aspect.EXCHANGE);
                                            if (aspect2 != null) {
                                                if (aspect2 == Aspect.ORDER || aspect2 == Aspect.ENTROPY) {
                                                    map.addTo((Object)Aspect.EXCHANGE, 1);
                                                }
                                                else if (aspect2.isPrimal() || aspect2 == Aspect.EXCHANGE) {
                                                    map.addTo((Object)aspect2, 1);
                                                }
                                                else {
                                                    continue;
                                                }
                                            }
                                        }
                                        return map;
                                    });
                                }
                                catch (final ExecutionException ex) {
                                    ThaumicAugmentation.getLogger().error("An exception was somehow thrown when it really should not have!");
                                    throw new RuntimeException(ex);
                                }
                                boolean enoughEssentia = true;
                                for (final Object2IntMap.Entry<Aspect> entry2 : neededAspects.object2IntEntrySet()) {
                                    if (this.essentia.getInt(entry2.getKey()) < entry2.getIntValue()) {
                                        enoughEssentia = false;
                                        break;
                                    }
                                }
                                if (enoughEssentia) {
                                    for (final Object2IntMap.Entry<Aspect> entry2 : neededAspects.object2IntEntrySet()) {
                                        this.essentia.addTo(entry2.getKey(), -entry2.getIntValue());
                                    }
                                    this.essentiaPaid = true;
                                    this.func_70296_d();
                                }
                            }
                            if (!this.visPaid && DoubleMath.fuzzyEquals((double)AuraHelper.drainVis(this.field_145850_b, this.field_174879_c, 0.5f, true), 0.5, 1.0E-5)) {
                                AuraHelper.drainVis(this.field_145850_b, this.field_174879_c, 0.5f, false);
                                this.visPaid = true;
                                this.func_70296_d();
                            }
                        }
                        else {
                            this.impetusPaid = true;
                            this.essentiaPaid = true;
                            this.visPaid = true;
                            skipSet = true;
                            this.func_70296_d();
                        }
                    }
                    else {
                        this.impetusPaid = true;
                        this.essentiaPaid = true;
                        this.visPaid = true;
                        skipSet = true;
                        this.func_70296_d();
                    }
                    if (!this.impetusPaid || !this.essentiaPaid || !this.visPaid) {
                        break;
                    }
                    this.impetusPaid = false;
                    this.essentiaPaid = false;
                    this.visPaid = false;
                    if (!skipSet) {
                        if (this.activeBiome.equals((Object)IBiomeSelector.RESET)) {
                            BiomeUtil.resetBiome(this.field_145850_b, (BlockPos)this.currentPos);
                        }
                        else {
                            BiomeUtil.setBiome(this.field_145850_b, (BlockPos)this.currentPos, (Biome)Biome.field_185377_q.func_82594_a((Object)this.activeBiome));
                        }
                        this.chunks.add(new ChunkPos((BlockPos)this.currentPos));
                        final int y = this.field_145850_b.func_189649_b(this.currentPos.func_177958_n(), this.currentPos.func_177952_p());
                        final NetworkRegistry.TargetPoint track = new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.currentPos.func_177958_n(), (double)y, (double)this.currentPos.func_177952_p(), 64.0);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPARK, new double[] { this.currentPos.func_177958_n(), y, this.currentPos.func_177952_p(), 8.0, Aspect.EXCHANGE.getColor() }), track);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketTerraformerWork(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()), track);
                        this.field_145850_b.func_184133_a((EntityPlayer)null, (BlockPos)this.currentPos, SoundsTC.zap, SoundCategory.BLOCKS, 0.15f, 1.0f);
                        break;
                    }
                    if (Math.abs(this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n()) <= Math.abs(this.currentPos.func_177952_p() - this.field_174879_c.func_177952_p()) && (this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n() != this.currentPos.func_177952_p() - this.field_174879_c.func_177952_p() || this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n() >= 0)) {
                        this.currentPos.func_181079_c(this.currentPos.func_177958_n() + ((this.currentPos.func_177952_p() - this.field_174879_c.func_177952_p() >= 0) ? 1 : -1), this.currentPos.func_177956_o(), this.currentPos.func_177952_p());
                    }
                    else {
                        this.currentPos.func_181079_c(this.currentPos.func_177958_n(), this.currentPos.func_177956_o(), this.currentPos.func_177952_p() + ((this.currentPos.func_177958_n() - this.field_174879_c.func_177958_n() >= 0) ? -1 : 1));
                    }
                    ++this.blocksChecked;
                    if (this.blocksChecked >= (this.radius * 2 - 1) * (this.radius * 2 - 1) + 1) {
                        this.endTerraforming(false);
                        break;
                    }
                    this.func_70296_d();
                }
            }
        }
    }
    
    public boolean canInputFrom(final EnumFacing facing) {
        return facing != EnumFacing.UP && this.activeBiome != null;
    }
    
    public boolean canOutputTo(final EnumFacing facing) {
        return facing != EnumFacing.UP && this.activeBiome == null;
    }
    
    public int getEssentiaAmount(final EnumFacing facing) {
        return (facing == EnumFacing.UP) ? 0 : this.essentia.getInt((Object)this.getAspectForSide(facing));
    }
    
    public Aspect getEssentiaType(final EnumFacing facing) {
        return (facing == EnumFacing.UP) ? null : this.getAspectForSide(facing);
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing facing) {
        return (facing == EnumFacing.UP) ? 0 : 64;
    }
    
    public Aspect getSuctionType(final EnumFacing facing) {
        return (facing == EnumFacing.UP) ? null : this.getAspectForSide(facing);
    }
    
    public boolean isConnectable(final EnumFacing facing) {
        return facing != EnumFacing.UP;
    }
    
    public void setSuction(final Aspect aspect, final int amount) {
    }
    
    public int addEssentia(final Aspect aspect, final int amount, final EnumFacing facing) {
        if (aspect == this.getAspectForSide(facing)) {
            final int taken = Math.min(amount, 30 - this.essentia.getInt((Object)aspect));
            this.essentia.addTo((Object)aspect, taken);
            return taken;
        }
        return 0;
    }
    
    public int takeEssentia(final Aspect aspect, final int amount, final EnumFacing facing) {
        if (aspect == this.getAspectForSide(facing)) {
            final int taken = Math.min(this.essentia.getInt((Object)aspect), amount);
            this.essentia.addTo((Object)aspect, -taken);
            return taken;
        }
        return 0;
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        if (this.field_145850_b != null) {
            this.consumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
        }
    }
    
    public void func_145834_a(final World worldIn) {
        super.func_145834_a(worldIn);
        this.consumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
    }
    
    public void onLoad() {
        this.consumer.init(this.field_145850_b);
        ThaumicAugmentation.proxy.registerRenderableImpetusNode(this.consumer);
    }
    
    public void onBlockBroken() {
        if (!this.field_145850_b.field_72995_K) {
            NodeHelper.syncDestroyedImpetusNode(this.consumer);
        }
        this.consumer.destroy();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.consumer);
    }
    
    public void onChunkUnload() {
        this.consumer.unload();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.consumer);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74782_a("inventory", (NBTBase)this.inventory.serializeNBT());
        compound.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        compound.func_74768_a("radius", this.radius);
        compound.func_74757_a("circle", this.circle);
        if (this.activeBiome != null) {
            compound.func_74778_a("biome", this.activeBiome.toString());
            compound.func_74768_a("currentX", this.currentPos.func_177958_n());
            compound.func_74768_a("currentZ", this.currentPos.func_177952_p());
            compound.func_74768_a("checked", this.blocksChecked);
            compound.func_74757_a("impetusPaid", this.impetusPaid);
            compound.func_74757_a("essentiaPaid", this.essentiaPaid);
            compound.func_74757_a("visPaid", this.visPaid);
            final NBTTagList cList = new NBTTagList();
            for (final ChunkPos c : this.chunks) {
                cList.func_74742_a((NBTBase)new NBTTagIntArray(new int[] { c.field_77276_a, c.field_77275_b }));
            }
            compound.func_74782_a("chunks", (NBTBase)cList);
        }
        final int[] e = { this.essentia.getInt((Object)Aspect.EXCHANGE), this.essentia.getInt((Object)Aspect.AIR), this.essentia.getInt((Object)Aspect.EARTH), this.essentia.getInt((Object)Aspect.FIRE), this.essentia.getInt((Object)Aspect.WATER) };
        compound.func_74783_a("essentia", e);
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.inventory.deserializeNBT(compound.func_74775_l("inventory"));
        this.consumer.deserializeNBT(compound.func_74775_l("node"));
        this.radius = compound.func_74762_e("radius");
        this.circle = compound.func_74767_n("circle");
        if (compound.func_150297_b("biome", 8)) {
            this.activeBiome = new ResourceLocation(compound.func_74779_i("biome"));
            this.currentPos.func_181079_c(compound.func_74762_e("currentX"), this.field_174879_c.func_177956_o(), compound.func_74762_e("currentZ"));
            this.blocksChecked = compound.func_74762_e("checked");
            this.impetusPaid = compound.func_74767_n("impetusPaid");
            this.essentiaPaid = compound.func_74767_n("essentiaPaid");
            this.visPaid = compound.func_74767_n("visPaid");
            final NBTTagList cList = compound.func_150295_c("chunks", 11);
            for (final NBTBase tag : cList) {
                if (tag instanceof NBTTagIntArray) {
                    final NBTTagIntArray arr = (NBTTagIntArray)tag;
                    if (arr.func_150302_c().length != 2) {
                        continue;
                    }
                    this.chunks.add(new ChunkPos(arr.func_150302_c()[0], arr.func_150302_c()[1]));
                }
            }
        }
        final int[] e = compound.func_74759_k("essentia");
        if (e.length == 5) {
            this.essentia.put((Object)Aspect.EXCHANGE, e[0]);
            this.essentia.put((Object)Aspect.AIR, e[1]);
            this.essentia.put((Object)Aspect.EARTH, e[2]);
            this.essentia.put((Object)Aspect.FIRE, e[3]);
            this.essentia.put((Object)Aspect.WATER, e[4]);
        }
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        tag.func_74782_a("inventory", (NBTBase)this.inventory.serializeNBT());
        tag.func_74768_a("radius", this.radius);
        tag.func_74757_a("circle", this.circle);
        if (this.activeBiome != null) {
            tag.func_74778_a("biome", this.activeBiome.toString());
        }
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.consumer.init(this.field_145850_b);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("biome", (this.activeBiome != null) ? this.activeBiome.toString() : "");
        tag.func_74782_a("inventory", (NBTBase)this.inventory.serializeNBT());
        tag.func_74768_a("radius", this.radius);
        tag.func_74757_a("circle", this.circle);
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        if (this.field_145850_b.field_72995_K) {
            final String id = packet.func_148857_g().func_74779_i("biome");
            this.activeBiome = (id.isEmpty() ? null : new ResourceLocation(id));
            this.inventory.deserializeNBT(packet.func_148857_g().func_74775_l("inventory"));
            this.radius = packet.func_148857_g().func_74762_e("radius");
            this.circle = packet.func_148857_g().func_74767_n("circle");
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c.func_177984_a());
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == CapabilityImpetusNode.IMPETUS_NODE || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.inventory);
        }
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.consumer);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        BIOME_COSTS = CacheBuilder.newBuilder().softValues().concurrencyLevel(1).build();
        VALID_SIDES = new EnumFacing[] { EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST };
    }
}
