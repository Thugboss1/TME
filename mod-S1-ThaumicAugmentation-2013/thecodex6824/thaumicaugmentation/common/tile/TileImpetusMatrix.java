// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraftforge.common.model.animation.CapabilityAnimation;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.animation.Event;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IImpetusCellInfo;
import java.util.Map;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thaumcraft.api.aspects.Aspect;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import com.google.common.math.DoubleMath;
import thaumcraft.api.crafting.IInfusionStabiliserExt;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import thaumcraft.api.crafting.IInfusionStabiliser;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.concurrent.ThreadLocalRandom;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Deque;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.BufferedImpetusProsumer;
import java.text.DecimalFormat;
import thaumcraft.api.items.IGogglesDisplayExtended;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusMatrix extends TileEntity implements ITickable, IBreakCallback, IAnimatedTile, IGogglesDisplayExtended
{
    protected static final long CELL_CAPACITY = 500L;
    protected static final float MIN_STABILITY = -100.0f;
    protected static final float MAX_STABILITY = 25.0f;
    protected static final DecimalFormat STAB_FORMATTER;
    protected MatrixImpetusStorage buffer;
    protected BufferedImpetusProsumer prosumer;
    protected IAnimationStateMachine asm;
    protected float stability;
    protected float gain;
    protected int ticks;
    protected int lastResult;
    
    public TileImpetusMatrix() {
        this.buffer = new MatrixImpetusStorage();
        this.prosumer = new BufferedImpetusProsumer(1, 1, this.buffer) {
            @Override
            public long onTransaction(final Deque<IImpetusNode> path, final long energy, final boolean simulate) {
                if (!simulate) {
                    TileImpetusMatrix.this.func_70296_d();
                }
                return energy;
            }
        };
        this.ticks = ThreadLocalRandom.current().nextInt(20);
        this.asm = ThaumicAugmentation.proxy.loadASM(new ResourceLocation("thaumicaugmentation", "asms/block/impetus_matrix.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"cycle_length", (Object)new TimeValues.VariableValue(20.0f), (Object)"delay", (Object)new TimeValues.VariableValue((float)this.ticks)));
        this.lastResult = -1;
        this.gain = -1.0f;
    }
    
    protected float calculateStabilityGain() {
        final HashSet<BlockPos> positions = new HashSet<BlockPos>();
        final BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
        for (int x = -2; x < 3; ++x) {
            for (int z = -2; z < 3; ++z) {
                check.func_181079_c(x + this.field_174879_c.func_177958_n(), 0, z + this.field_174879_c.func_177952_p());
                for (int y = -3; y < 4; ++y) {
                    check.func_185336_p(y + this.field_174879_c.func_177956_o());
                    if (this.field_145850_b.func_175667_e((BlockPos)check) && this.field_145850_b.func_175667_e(new BlockPos(-x + this.field_174879_c.func_177958_n(), y + this.field_174879_c.func_177956_o(), -z + this.field_174879_c.func_177952_p()))) {
                        final Block b1 = this.field_145850_b.func_180495_p((BlockPos)check).func_177230_c();
                        if (b1 == Blocks.field_150465_bP || (b1 instanceof IInfusionStabiliser && ((IInfusionStabiliser)b1).canStabaliseInfusion(this.field_145850_b, (BlockPos)check))) {
                            positions.add(check.func_185334_h());
                        }
                    }
                }
            }
        }
        float result = 0.0f;
        final ArrayList<BlockPos> issues = new ArrayList<BlockPos>();
        final Object2IntOpenHashMap<Block> counts = (Object2IntOpenHashMap<Block>)new Object2IntOpenHashMap();
        final HashSet<BlockPos> visited = new HashSet<BlockPos>();
        final BlockPos.MutableBlockPos negative = new BlockPos.MutableBlockPos();
        for (final BlockPos positive : positions) {
            if (!visited.contains(positive)) {
                negative.func_181079_c(-(positive.func_177958_n() - this.field_174879_c.func_177958_n()) + this.field_174879_c.func_177958_n(), positive.func_177956_o(), -(positive.func_177952_p() - this.field_174879_c.func_177952_p()) + this.field_174879_c.func_177952_p());
                float stab1 = 0.0f;
                float stab2 = 0.0f;
                final Block b2 = this.field_145850_b.func_180495_p(positive).func_177230_c();
                final Block b3 = this.field_145850_b.func_180495_p((BlockPos)negative).func_177230_c();
                if (b2 instanceof IInfusionStabiliserExt) {
                    stab1 = ((IInfusionStabiliserExt)b2).getStabilizationAmount(this.field_145850_b, positive);
                }
                else if (b2 == Blocks.field_150465_bP || b2 instanceof IInfusionStabiliser) {
                    stab1 = 0.1f;
                }
                if (b3 instanceof IInfusionStabiliserExt) {
                    stab2 = ((IInfusionStabiliserExt)b3).getStabilizationAmount(this.field_145850_b, (BlockPos)negative);
                }
                else if (b3 == Blocks.field_150465_bP || b3 instanceof IInfusionStabiliser) {
                    stab2 = 0.1f;
                }
                if (b2 == b3 && b2 != null && stab1 > 0.0f && DoubleMath.fuzzyEquals((double)stab1, (double)stab2, 9.999999747378752E-6)) {
                    if (b2 instanceof IInfusionStabiliserExt && ((IInfusionStabiliserExt)b2).hasSymmetryPenalty(this.field_145850_b, positive, (BlockPos)negative)) {
                        result -= ((IInfusionStabiliserExt)b2).getSymmetryPenalty(this.field_145850_b, positive);
                        issues.add(positive);
                    }
                    else {
                        final int current = counts.getInt((Object)b2);
                        result += (float)((current > 0) ? (stab1 * Math.pow(0.75, current)) : stab1);
                        counts.addTo((Object)b2, 1);
                    }
                }
                else {
                    result -= Math.max(stab1, stab2);
                    issues.add(positive);
                    issues.add(negative.func_185334_h());
                }
                visited.add(positive);
                visited.add(negative.func_185334_h());
            }
        }
        for (final BlockPos p : issues) {
            if (this.field_145850_b.field_73012_v.nextInt(25) == 0) {
                TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPARK, new double[] { p.func_177958_n(), p.func_177956_o(), p.func_177952_p(), 5.0, Aspect.ELDRITCH.getColor() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)p.func_177958_n(), (double)p.func_177956_o(), (double)p.func_177952_p(), 64.0));
            }
        }
        return result;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.ticks % 10 == 0) {
            if (this.ticks % 20 == 0) {
                NodeHelper.validateOutputs(this.field_145850_b, this.prosumer);
                this.buffer.validateEnergy();
                final ConsumeResult result = this.prosumer.consume(this.getTotalCells() * 500L, false);
                if (result.energyConsumed > 0L) {
                    NodeHelper.syncAllImpetusTransactions(result.paths.keySet());
                    for (final Map.Entry<Deque<IImpetusNode>, Long> entry : result.paths.entrySet()) {
                        NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                    }
                }
            }
            final float oldGain = this.gain;
            this.gain = this.calculateStabilityGain();
            final float oldStab = this.stability;
            this.stability -= this.field_145850_b.field_73012_v.nextFloat() * this.getStabilityLossPerSecond();
            this.stability += this.gain;
            this.stability = Math.max(Math.min(this.stability, 25.0f), -100.0f);
            if (this.stability < 0.0f && this.field_145850_b.field_73012_v.nextInt(1500) <= Math.abs(this.stability)) {
                if (this.field_145850_b.field_73012_v.nextInt(5) == 0) {
                    if (this.field_145850_b.field_73012_v.nextBoolean()) {
                        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a());
                        int info = (int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO);
                        if (IImpetusCellInfo.getNumberOfCells(info) > 0) {
                            final ArrayList<EnumFacing> dirs = new ArrayList<EnumFacing>(IImpetusCellInfo.getCellDirections(info));
                            final EnumFacing selected = dirs.get(this.field_145850_b.field_73012_v.nextInt(dirs.size()));
                            this.field_145850_b.func_175656_a(this.field_174879_c.func_177984_a(), state.func_177226_a((IProperty)IImpetusCellInfo.CELL_INFO, (Comparable)IImpetusCellInfo.setCellPresent(info, selected, false)));
                            final Entity drop = (Entity)new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5 * (1.0 - Math.abs(selected.func_82601_c())) + selected.func_82601_c(), this.field_174879_c.func_177956_o() + 1.0 + 0.5 * (1.0 - Math.abs(selected.func_96559_d())) + selected.func_96559_d(), this.field_174879_c.func_177952_p() + 0.5 * (1.0 - Math.abs(selected.func_82599_e())) + selected.func_82599_e(), new ItemStack(TAItems.MATERIAL, 1, 3));
                            drop.field_70159_w = selected.func_82601_c() * 0.05;
                            drop.field_70181_x = selected.func_96559_d() * 0.05;
                            drop.field_70179_y = selected.func_82599_e() * 0.05;
                            this.field_145850_b.func_72838_d(drop);
                        }
                        else {
                            state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b());
                            info = (int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO);
                            if (IImpetusCellInfo.getNumberOfCells(info) > 0) {
                                final ArrayList<EnumFacing> dirs = new ArrayList<EnumFacing>(IImpetusCellInfo.getCellDirections(info));
                                final EnumFacing selected = dirs.get(this.field_145850_b.field_73012_v.nextInt(dirs.size()));
                                this.field_145850_b.func_175656_a(this.field_174879_c.func_177977_b(), state.func_177226_a((IProperty)IImpetusCellInfo.CELL_INFO, (Comparable)IImpetusCellInfo.setCellPresent(info, selected, false)));
                                final Entity drop = (Entity)new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5 * (1.0 - Math.abs(selected.func_82601_c())) + selected.func_82601_c(), this.field_174879_c.func_177956_o() - 1.0 + 0.5 * (1.0 - Math.abs(selected.func_96559_d())) + selected.func_96559_d(), this.field_174879_c.func_177952_p() + 0.5 * (1.0 - Math.abs(selected.func_82599_e())) + selected.func_82599_e(), new ItemStack(TAItems.MATERIAL, 1, 3));
                                drop.field_70159_w = selected.func_82601_c() * 0.05;
                                drop.field_70181_x = selected.func_96559_d() * 0.05;
                                drop.field_70179_y = selected.func_82599_e() * 0.05;
                                this.field_145850_b.func_72838_d(drop);
                            }
                        }
                    }
                    else {
                        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b());
                        int info = (int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO);
                        if (IImpetusCellInfo.getNumberOfCells(info) > 0) {
                            final ArrayList<EnumFacing> dirs = new ArrayList<EnumFacing>(IImpetusCellInfo.getCellDirections(info));
                            final EnumFacing selected = dirs.get(this.field_145850_b.field_73012_v.nextInt(dirs.size()));
                            this.field_145850_b.func_175656_a(this.field_174879_c.func_177977_b(), state.func_177226_a((IProperty)IImpetusCellInfo.CELL_INFO, (Comparable)IImpetusCellInfo.setCellPresent(info, selected, false)));
                            final Entity drop = (Entity)new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5 * (1.0 - Math.abs(selected.func_82601_c())) + selected.func_82601_c(), this.field_174879_c.func_177956_o() - 1.0 + 0.5 * (1.0 - Math.abs(selected.func_96559_d())) + selected.func_96559_d(), this.field_174879_c.func_177952_p() + 0.5 * (1.0 - Math.abs(selected.func_82599_e())) + selected.func_82599_e(), new ItemStack(TAItems.MATERIAL, 1, 3));
                            drop.field_70159_w = selected.func_82601_c() * 0.05;
                            drop.field_70181_x = selected.func_96559_d() * 0.05;
                            drop.field_70179_y = selected.func_82599_e() * 0.05;
                            this.field_145850_b.func_72838_d(drop);
                        }
                        else {
                            state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a());
                            info = (int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO);
                            if (IImpetusCellInfo.getNumberOfCells(info) > 0) {
                                final ArrayList<EnumFacing> dirs = new ArrayList<EnumFacing>(IImpetusCellInfo.getCellDirections(info));
                                final EnumFacing selected = dirs.get(this.field_145850_b.field_73012_v.nextInt(dirs.size()));
                                this.field_145850_b.func_175656_a(this.field_174879_c.func_177984_a(), state.func_177226_a((IProperty)IImpetusCellInfo.CELL_INFO, (Comparable)IImpetusCellInfo.setCellPresent(info, selected, false)));
                                final Entity drop = (Entity)new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5 * (1.0 - Math.abs(selected.func_82601_c())) + selected.func_82601_c(), this.field_174879_c.func_177956_o() + 1.0 + 0.5 * (1.0 - Math.abs(selected.func_96559_d())) + selected.func_96559_d(), this.field_174879_c.func_177952_p() + 0.5 * (1.0 - Math.abs(selected.func_82599_e())) + selected.func_82599_e(), new ItemStack(TAItems.MATERIAL, 1, 3));
                                drop.field_70159_w = selected.func_82601_c() * 0.05;
                                drop.field_70181_x = selected.func_96559_d() * 0.05;
                                drop.field_70179_y = selected.func_82599_e() * 0.05;
                                this.field_145850_b.func_72838_d(drop);
                            }
                        }
                    }
                    this.buffer.validateEnergy();
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.grind, SoundCategory.BLOCKS, 0.6f, 1.0f);
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.shock, SoundCategory.BLOCKS, 0.6f, 1.0f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPARK, new double[] { this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 25.0, Aspect.ELDRITCH.getColor() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
                }
                else {
                    long discharge = (long)(this.getTotalCells() * this.field_145850_b.field_73012_v.nextFloat() * 50.0f);
                    discharge = this.buffer.extractEnergy(discharge, false);
                    for (final Entity e : this.field_145850_b.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(2.5))) {
                        ImpetusAPI.causeImpetusDamage(new Vec3d((Vec3i)this.field_174879_c), e, Math.max(discharge / 10.0f, 1.0f));
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.ARC, new double[] { this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, e.field_70165_t, e.field_70163_u + e.func_70047_e(), e.field_70161_v, Aspect.ELDRITCH.getColor(), e.field_70131_O }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
                    }
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.shock, SoundCategory.BLOCKS, 0.6f, 1.0f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPARK, new double[] { this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 15.0, Aspect.ELDRITCH.getColor() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
                }
            }
            final int level = this.getComparatorOutput();
            if (level != this.lastResult) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.field_145850_b.func_175666_e(this.field_174879_c.func_177977_b(), this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c());
                this.field_145850_b.func_175666_e(this.field_174879_c.func_177984_a(), this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a()).func_177230_c());
                this.lastResult = level;
            }
            if (!DoubleMath.fuzzyEquals((double)this.gain, (double)oldGain, 1.0E-5) || !DoubleMath.fuzzyEquals((double)this.stability, (double)oldStab, 1.0E-5)) {
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
            }
        }
    }
    
    public int getTotalCells() {
        int total = 0;
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a());
        if (state.func_177227_a().contains(IImpetusCellInfo.CELL_INFO)) {
            total += IImpetusCellInfo.getNumberOfCells((int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO));
        }
        state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b());
        if (state.func_177227_a().contains(IImpetusCellInfo.CELL_INFO)) {
            total += IImpetusCellInfo.getNumberOfCells((int)state.func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO));
        }
        return total;
    }
    
    public int getComparatorOutput() {
        return (int)(this.buffer.getEnergyStored() / (double)this.buffer.getMaxEnergyStored() * 15.0);
    }
    
    protected float getStabilityLossPerSecond() {
        final long max = this.buffer.getMaxEnergyStored();
        if (max <= 0L) {
            return -0.05f;
        }
        return (float)(this.buffer.getEnergyStored() / (double)(this.getTotalCells() * 500L));
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        if (this.field_145850_b != null) {
            this.prosumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
        }
    }
    
    public void func_145834_a(final World worldIn) {
        super.func_145834_a(worldIn);
        this.prosumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
    }
    
    public void onLoad() {
        this.prosumer.init(this.field_145850_b);
        ThaumicAugmentation.proxy.registerRenderableImpetusNode(this.prosumer);
    }
    
    public void onBlockBroken() {
        if (!this.field_145850_b.field_72995_K) {
            NodeHelper.syncDestroyedImpetusNode(this.prosumer);
        }
        this.prosumer.destroy();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.prosumer);
    }
    
    public void onChunkUnload() {
        this.prosumer.unload();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.prosumer);
    }
    
    public String[] getIGogglesText() {
        String stabName = null;
        if (this.stability > 12.5f) {
            stabName = "stability.VERY_STABLE";
        }
        else if (this.stability >= 0.0f) {
            stabName = "stability.STABLE";
        }
        else if (this.stability > -25.0f) {
            stabName = "stability.UNSTABLE";
        }
        else {
            stabName = "stability.VERY_UNSTABLE";
        }
        final float loss = this.getStabilityLossPerSecond();
        if (loss > 0.0f) {
            return new String[] { TextFormatting.BOLD + new TextComponentTranslation(stabName, new Object[0]).func_150254_d(), TextFormatting.GOLD + "" + TextFormatting.ITALIC + TileImpetusMatrix.STAB_FORMATTER.format(this.gain) + " " + new TextComponentTranslation("stability.gain", new Object[0]).func_150254_d(), TextFormatting.RED + "" + TextFormatting.ITALIC + new TextComponentTranslation("stability.range", new Object[0]).func_150254_d() + TextFormatting.RED + TextFormatting.ITALIC + TileImpetusMatrix.STAB_FORMATTER.format(loss) + " " + new TextComponentTranslation("stability.loss", new Object[0]).func_150254_d() };
        }
        return new String[] { TextFormatting.BOLD + new TextComponentTranslation(stabName, new Object[0]).func_150254_d(), TextFormatting.GOLD + "" + TextFormatting.ITALIC + TileImpetusMatrix.STAB_FORMATTER.format(this.gain) + " " + new TextComponentTranslation("stability.gain", new Object[0]).func_150254_d() };
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.prosumer.serializeNBT());
        tag.func_74776_a("gain", this.gain);
        tag.func_74776_a("stab", this.stability);
        tag.func_74772_a("energy", this.buffer.energy);
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.gain = tag.func_74760_g("gain");
        this.prosumer.init(this.field_145850_b);
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74776_a("gain", this.gain);
        tag.func_74776_a("stab", this.stability);
        tag.func_74772_a("energy", this.buffer.getEnergyStored());
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.gain = pkt.func_148857_g().func_74760_g("gain");
        this.stability = pkt.func_148857_g().func_74760_g("stab");
        this.buffer.energy = pkt.func_148857_g().func_74763_f("energy");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.prosumer.serializeNBT());
        tag.func_74772_a("energy", this.buffer.energy);
        tag.func_74776_a("stab", this.stability);
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.buffer.energy = nbt.func_74763_f("energy");
        this.prosumer.deserializeNBT(nbt.func_74775_l("node"));
        this.stability = nbt.func_74760_g("stab");
    }
    
    public void handleEvents(final float time, final Iterable<Event> pastEvents) {
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityImpetusNode.IMPETUS_NODE || capability == CapabilityImpetusStorage.IMPETUS_STORAGE || capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.prosumer);
        }
        if (capability == CapabilityImpetusStorage.IMPETUS_STORAGE) {
            return (T)CapabilityImpetusStorage.IMPETUS_STORAGE.cast((Object)this.buffer);
        }
        if (capability == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        STAB_FORMATTER = new DecimalFormat("#######.##");
    }
    
    protected class MatrixImpetusStorage implements IImpetusStorage
    {
        protected long energy;
        
        @Override
        public boolean canExtract() {
            return true;
        }
        
        @Override
        public boolean canReceive() {
            return true;
        }
        
        @Override
        public long getEnergyStored() {
            return this.energy;
        }
        
        @Override
        public long getMaxEnergyStored() {
            return TileImpetusMatrix.this.getTotalCells() * 500L;
        }
        
        @Override
        public long extractEnergy(final long maxEnergy, final boolean simulate) {
            if (this.canExtract()) {
                final long amount = Math.min(5 * TileImpetusMatrix.this.getTotalCells(), Math.min(this.energy, Math.min(TileImpetusMatrix.this.getTotalCells() * 500L, maxEnergy)));
                if (!simulate) {
                    this.energy -= amount;
                    this.onEnergyChanged();
                }
                return amount;
            }
            return 0L;
        }
        
        @Override
        public long receiveEnergy(final long maxEnergy, final boolean simulate) {
            if (this.canReceive()) {
                final long amount = Math.min(Math.min(TileImpetusMatrix.this.getTotalCells() * 500L, maxEnergy), this.getMaxEnergyStored() - this.energy);
                if (!simulate) {
                    this.energy += amount;
                    this.onEnergyChanged();
                }
                return amount;
            }
            return 0L;
        }
        
        @Override
        public void onEnergyChanged() {
            TileImpetusMatrix.this.func_70296_d();
            TileImpetusMatrix.this.field_145850_b.func_184138_a(TileImpetusMatrix.this.field_174879_c, TileImpetusMatrix.this.field_145850_b.func_180495_p(TileImpetusMatrix.this.field_174879_c), TileImpetusMatrix.this.field_145850_b.func_180495_p(TileImpetusMatrix.this.field_174879_c), 3);
        }
        
        public void validateEnergy() {
            final long old = this.energy;
            this.energy = Math.max(Math.min(this.energy, TileImpetusMatrix.this.getTotalCells() * 500L), 0L);
            if (old != this.energy) {
                this.onEnergyChanged();
            }
        }
    }
}
