// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.EnumActionResult;
import com.brandon3055.brandonscore.lib.MultiBlockStorage;
import com.brandon3055.draconicevolution.world.EnergyCoreStructure;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.ParticleGenerator;
import com.brandon3055.brandonscore.utils.FacingUtils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.Vec3I;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileEnergyCoreStabilizer extends TileBCBase implements ITickable, IMultiBlockPart, IMovableStructure
{
    public final ManagedVec3I coreOffset;
    public final ManagedBool hasCoreLock;
    public final ManagedBool isCoreActive;
    public final ManagedBool isValidMultiBlock;
    public EnumFacing.Axis multiBlockAxis;
    public EnumFacing coreDirection;
    public float rotation;
    public float rotationSpeed;
    private boolean moveCheckComplete;
    
    public TileEnergyCoreStabilizer() {
        this.coreOffset = (ManagedVec3I)this.register("coreOffset", (IManagedData)new ManagedVec3I(new Vec3I(0, -1, 0))).syncViaTile().saveToTile().finish();
        this.hasCoreLock = (ManagedBool)this.register("hasCoreLock", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.isCoreActive = (ManagedBool)this.register("isCoreActive", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.isValidMultiBlock = (ManagedBool)this.register("isValidMultiBlock", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.multiBlockAxis = EnumFacing.Axis.Y;
        this.coreDirection = EnumFacing.DOWN;
        this.rotation = 0.0f;
        this.rotationSpeed = 0.0f;
        this.moveCheckComplete = false;
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K && this.hasCoreLock.value && this.isCoreActive.value) {
            this.rotation = (float)ClientEventHandler.elapsedTicks;
            this.updateVisual();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void updateVisual() {
        final Vec3D spawn = new Vec3D(this.field_174879_c);
        spawn.add(0.5, 0.5, 0.5);
        final double rand = this.field_145850_b.field_73012_v.nextInt(100) / 12.0;
        final double randOffset = rand * 6.283185307179586;
        final double offsetX = Math.sin(ClientEventHandler.elapsedTicks / 180.0 * 3.141592653589793 + randOffset);
        final double offsetY = Math.cos(ClientEventHandler.elapsedTicks / 180.0 * 3.141592653589793 + randOffset);
        if (!this.isValidMultiBlock.value || this.field_145850_b.field_73012_v.nextBoolean()) {
            final double d = this.isValidMultiBlock.value ? 1.1 : 0.25;
            final double inset = this.isValidMultiBlock.value ? 1.0 : 0.0;
            if (this.coreDirection.func_176740_k() == EnumFacing.Axis.Z) {
                spawn.add(offsetX * d, offsetY * d, (this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38) * inset);
            }
            else if (this.coreDirection.func_176740_k() == EnumFacing.Axis.Y) {
                spawn.add(offsetX * d, (this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38) * inset, offsetY * d);
            }
            else if (this.coreDirection.func_176740_k() == EnumFacing.Axis.X) {
                spawn.add((this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38) * inset, offsetY * d, offsetX * d);
            }
            BCEffectHandler.spawnFX(DEParticles.ENERGY_CORE_FX, this.field_145850_b, spawn, new Vec3D(this.field_174879_c).subtract(this.coreOffset.vec.getPos()).add(0.5, 0.5, 0.5), new int[] { 1, (int)(randOffset * 100.0), this.isValidMultiBlock.value ? 1 : 0 });
        }
        else {
            if (this.coreDirection.func_176740_k() == EnumFacing.Axis.Z) {
                spawn.add(offsetX * 1.2, offsetY * 1.2, this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38);
            }
            else if (this.coreDirection.func_176740_k() == EnumFacing.Axis.Y) {
                spawn.add(offsetX * 1.2, this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38, offsetY * 1.2);
            }
            else if (this.coreDirection.func_176740_k() == EnumFacing.Axis.X) {
                spawn.add(this.field_145850_b.field_73012_v.nextBoolean() ? -0.38 : 0.38, offsetY * 1.2, offsetX * 1.2);
            }
            BCEffectHandler.spawnFX(DEParticles.ENERGY_CORE_FX, this.field_145850_b, spawn, new Vec3D(this.field_174879_c).add(0.5, 0.5, 0.5), new int[] { 0 });
        }
    }
    
    public void onTileClicked(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (world.field_72995_K) {
            return;
        }
        TileEnergyStorageCore core = this.getCore();
        if (core == null) {
            core = this.findCore();
        }
        if (core != null) {
            core.onStructureClicked(world, pos, state, player);
        }
        else {
            player.func_145747_a(new TextComponentTranslation("msg.de.coreNotFound.txt", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_RED)));
        }
    }
    
    public boolean isStabilizerValid(final int coreTier, final TileEnergyStorageCore core) {
        if (coreTier < 5 && !this.isValidMultiBlock.value) {
            return true;
        }
        if (coreTier >= 5 && this.isValidMultiBlock.value) {
            final BlockPos offset = this.field_174879_c.func_177973_b((Vec3i)core.func_174877_v());
            final EnumFacing direction = EnumFacing.func_176737_a((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p()).func_176734_d();
            return direction.func_176740_k() == this.multiBlockAxis;
        }
        return false;
    }
    
    public void onPlaced() {
        if (this.field_145850_b.field_72995_K || this.checkAndFormMultiBlock()) {
            return;
        }
        for (final EnumFacing facing1 : EnumFacing.field_82609_l) {
            final BlockPos search = this.field_174879_c.func_177982_a(facing1.func_82601_c(), facing1.func_96559_d(), facing1.func_82599_e());
            TileEntity stabilizer = this.field_145850_b.func_175625_s(search);
            if (stabilizer instanceof TileEnergyCoreStabilizer && ((TileEnergyCoreStabilizer)stabilizer).checkAndFormMultiBlock()) {
                return;
            }
            for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                if (facing2 != facing1 && facing2 != facing1.func_176734_d()) {
                    final BlockPos s2 = search.func_177982_a(facing2.func_82601_c(), facing2.func_96559_d(), facing2.func_82599_e());
                    stabilizer = this.field_145850_b.func_175625_s(s2);
                    if (stabilizer instanceof TileEnergyCoreStabilizer && ((TileEnergyCoreStabilizer)stabilizer).checkAndFormMultiBlock()) {
                        return;
                    }
                }
            }
        }
    }
    
    private boolean checkAxisValid(final EnumFacing.Axis axis) {
        for (final BlockPos offset : FacingUtils.getAroundAxis(axis)) {
            if (!this.isAvailable(this.field_174879_c.func_177971_a((Vec3i)offset))) {
                return false;
            }
        }
        return true;
    }
    
    private boolean checkAndFormMultiBlock() {
        if (this.hasCoreLock.value && this.getCore() != null && this.getCore().active.value) {
            return false;
        }
        for (final EnumFacing.Axis axis : EnumFacing.Axis.values()) {
            if (this.checkAxisValid(axis)) {
                this.buildMultiBlock(axis);
                return true;
            }
        }
        return false;
    }
    
    private boolean isAvailable(final BlockPos pos) {
        if (this.isValidMultiBlock.value) {
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            return tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).getController() == this;
        }
        final TileEntity stabilizer = this.field_145850_b.func_175625_s(pos);
        return stabilizer instanceof TileEnergyCoreStabilizer && (!((TileEnergyCoreStabilizer)stabilizer).hasCoreLock.value || ((TileEnergyCoreStabilizer)stabilizer).getCore() == null || !((TileEnergyCoreStabilizer)stabilizer).getCore().active.value);
    }
    
    private void buildMultiBlock(final EnumFacing.Axis axis) {
        this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)"stabilizer2"));
        for (final BlockPos offset : FacingUtils.getAroundAxis(axis)) {
            this.field_145850_b.func_175656_a(this.field_174879_c.func_177971_a((Vec3i)offset), DEFeatures.invisECoreBlock.func_176223_P());
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)offset));
            if (tile instanceof TileInvisECoreBlock) {
                ((TileInvisECoreBlock)tile).blockName = "draconicevolution:particle_generator";
                ((TileInvisECoreBlock)tile).setController(this);
            }
        }
        this.isValidMultiBlock.value = true;
        this.multiBlockAxis = axis;
    }
    
    public void deFormStructure() {
        this.isValidMultiBlock.value = false;
        if (this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c() == DEFeatures.particleGenerator) {
            this.field_145850_b.func_175656_a(this.field_174879_c, DEFeatures.particleGenerator.func_176223_P().func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)"stabilizer"));
        }
        if (this.getCore() != null) {
            this.getCore().deactivateCore();
        }
        for (final BlockPos offset : FacingUtils.getAroundAxis(this.multiBlockAxis)) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)offset));
            if (tile instanceof TileInvisECoreBlock) {
                ((TileInvisECoreBlock)tile).revert();
            }
        }
    }
    
    public boolean validateStructure() {
        if (this.checkAxisValid(this.multiBlockAxis)) {
            return true;
        }
        this.deFormStructure();
        return false;
    }
    
    public boolean isStructureValid() {
        return this.isValidMultiBlock.value;
    }
    
    public IMultiBlockPart getController() {
        return this;
    }
    
    public TileEnergyStorageCore findCore() {
        if (this.getCore() != null) {
            return this.getCore();
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            for (int i = 0; i < 16; ++i) {
                final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(facing.func_82601_c() * i, facing.func_96559_d() * i, facing.func_82599_e() * i));
                if (tile instanceof TileEnergyStorageCore) {
                    final TileEnergyStorageCore core = (TileEnergyStorageCore)tile;
                    core.validateStructure();
                    if (!core.active.value) {
                        return core;
                    }
                }
            }
        }
        return null;
    }
    
    public TileEnergyStorageCore getCore() {
        if (this.hasCoreLock.value) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.getCorePos());
            if (tile instanceof TileEnergyStorageCore) {
                return (TileEnergyStorageCore)tile;
            }
            this.hasCoreLock.value = false;
        }
        return null;
    }
    
    private BlockPos getCorePos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.coreOffset.vec.getPos());
    }
    
    public void setCore(final TileEnergyStorageCore core) {
        final BlockPos offset = this.field_174879_c.func_177973_b((Vec3i)core.func_174877_v());
        this.coreOffset.vec = new Vec3I(offset);
        this.hasCoreLock.value = true;
        this.coreDirection = EnumFacing.func_176737_a((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p()).func_176734_d();
        this.updateBlock();
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final SPacketUpdateTileEntity packet = super.func_189518_D_();
        final NBTTagCompound compound = packet.field_148860_e;
        compound.func_74774_a("StructureAxis", (byte)this.multiBlockAxis.ordinal());
        compound.func_74774_a("CoreDirection", (byte)this.coreDirection.func_176745_a());
        return packet;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound compound = pkt.func_148857_g();
        final EnumFacing.Axis[] values = EnumFacing.Axis.values();
        final int i = compound.func_74771_c("StructureAxis");
        this.multiBlockAxis = ((i >= 0 && i < values.length) ? values[i] : EnumFacing.Axis.Y);
        this.coreDirection = EnumFacing.func_82600_a((int)compound.func_74771_c("CoreDirection"));
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        if (oldState.func_177230_c() != newSate.func_177230_c()) {
            return true;
        }
        final boolean wasStab = ((String)oldState.func_177229_b((IProperty)ParticleGenerator.TYPE)).endsWith("stabilizer") || ((String)oldState.func_177229_b((IProperty)ParticleGenerator.TYPE)).endsWith("stabilizer2");
        final boolean isStab = ((String)newSate.func_177229_b((IProperty)ParticleGenerator.TYPE)).endsWith("stabilizer") || ((String)newSate.func_177229_b((IProperty)ParticleGenerator.TYPE)).endsWith("stabilizer2");
        return wasStab != isStab;
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        if (this.multiBlockAxis != null) {
            compound.func_74774_a("StructureAxis", (byte)this.multiBlockAxis.ordinal());
            compound.func_74774_a("CoreDirection", (byte)this.coreDirection.func_176745_a());
        }
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        final EnumFacing.Axis[] values = EnumFacing.Axis.values();
        final int i = compound.func_74771_c("StructureAxis");
        this.multiBlockAxis = ((i >= 0 && i < values.length) ? values[i] : EnumFacing.Axis.Y);
        this.coreDirection = EnumFacing.func_82600_a((int)compound.func_74771_c("CoreDirection"));
    }
    
    private Set<BlockPos> getStabilizerBlocks() {
        final Set<BlockPos> blocks = new HashSet<BlockPos>();
        blocks.add(this.field_174879_c);
        if (this.isValidMultiBlock.value) {
            for (final BlockPos offset : FacingUtils.getAroundAxis(this.multiBlockAxis)) {
                blocks.add(this.field_174879_c.func_177971_a((Vec3i)offset));
            }
        }
        return blocks;
    }
    
    public Iterable<BlockPos> getBlocksForFrameMove() {
        final TileEnergyStorageCore core = this.getCore();
        if (core != null && !core.moveBlocksProvided) {
            final HashSet<BlockPos> blocks = new HashSet<BlockPos>();
            for (final ManagedVec3I offset : core.stabOffsets) {
                final BlockPos stabPos = core.func_174877_v().func_177973_b((Vec3i)offset.vec.getPos());
                final TileEntity tile = this.field_145850_b.func_175625_s(stabPos);
                if (tile instanceof TileEnergyCoreStabilizer) {
                    blocks.addAll((Collection<?>)((TileEnergyCoreStabilizer)tile).getStabilizerBlocks());
                }
            }
            final EnergyCoreStructure structure = core.coreStructure;
            final MultiBlockStorage storage = structure.getStorageForTier(core.tier.value);
            final BlockPos start = core.func_174877_v().func_177971_a((Vec3i)structure.getCoreOffset(core.tier.value));
            storage.forEachBlock(start, (e, e2) -> blocks.add(e));
            return blocks;
        }
        return (Iterable<BlockPos>)Collections.emptyList();
    }
    
    public EnumActionResult canMove() {
        final TileEnergyStorageCore core = this.getCore();
        if (core != null && core.structureValid.value && core.active.value) {
            if (core.isFrameMoving) {
                return EnumActionResult.SUCCESS;
            }
            if (!this.moveCheckComplete) {
                final TileEnergyStorageCore tileEnergyStorageCore = core;
                ++tileEnergyStorageCore.frameMoveContactPoints;
            }
            this.moveCheckComplete = true;
            if (core.frameMoveContactPoints == 4) {
                core.frameMoveContactPoints = 0;
                core.isFrameMoving = true;
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.FAIL;
    }
}
