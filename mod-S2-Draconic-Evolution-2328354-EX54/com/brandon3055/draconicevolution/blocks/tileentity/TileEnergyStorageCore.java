// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3i;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.draconicevolution.lib.EnergyCoreBuilder;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedLong;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedString;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.draconicevolution.world.EnergyCoreStructure;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.api.IExtendedRFStorage;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileEnergyStorageCore extends TileBCBase implements ITickable, IExtendedRFStorage, IMultiBlockPart
{
    public int frameMoveContactPoints;
    public boolean isFrameMoving;
    public boolean moveBlocksProvided;
    public static final byte ORIENT_UNKNOWN = 0;
    public static final byte ORIENT_UP_DOWN = 1;
    public static final byte ORIENT_NORTH_SOUTH = 2;
    public static final byte ORIENT_EAST_WEST = 3;
    public static final EnumFacing[][] STAB_ORIENTATIONS;
    public final EnergyCoreStructure coreStructure;
    public final ManagedBool active;
    public final ManagedBool structureValid;
    public final ManagedBool coreValid;
    public final ManagedString invalidMessage;
    public final ManagedBool buildGuide;
    public final ManagedBool stabilizersOK;
    public final ManagedByte tier;
    public final ManagedLong energy;
    public final ManagedVec3I[] stabOffsets;
    public final ManagedLong transferRate;
    private int ticksElapsed;
    private long[] flowArray;
    private EnergyCoreBuilder activeBuilder;
    public float rotation;
    
    public TileEnergyStorageCore() {
        this.frameMoveContactPoints = 0;
        this.isFrameMoving = false;
        this.moveBlocksProvided = false;
        this.coreStructure = new EnergyCoreStructure().initialize(this);
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.structureValid = (ManagedBool)this.register("structureValid", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.coreValid = (ManagedBool)this.register("coreValid", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.invalidMessage = (ManagedString)this.register("invalidMessage", (IManagedData)new ManagedString("")).syncViaTile().finish();
        this.buildGuide = (ManagedBool)this.register("buildGuide", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.stabilizersOK = (ManagedBool)this.register("stabilizersOK", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.tier = (ManagedByte)this.register("tier", (IManagedData)new ManagedByte(1)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.energy = (ManagedLong)this.register("energy", (IManagedData)new ManagedLong(0L)).syncViaTile().saveToTile().finish();
        this.stabOffsets = new ManagedVec3I[4];
        this.transferRate = (ManagedLong)this.register("transferRate", (IManagedData)new ManagedLong(0L)).syncViaContainer().finish();
        this.ticksElapsed = 0;
        this.flowArray = new long[20];
        this.activeBuilder = null;
        this.rotation = 0.0f;
        this.setShouldRefreshOnBlockChange();
        for (int i = 0; i < this.stabOffsets.length; ++i) {
            this.stabOffsets[i] = (ManagedVec3I)this.register("stabOffset" + i, (IManagedData)new ManagedVec3I(new Vec3I(0, -1, 0))).saveToTile().syncViaTile().finish();
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            this.flowArray[this.ticksElapsed % 20] = this.energy.value - this.energy.lastTickValue;
            long total = 0L;
            for (final long i : this.flowArray) {
                total += i;
            }
            this.transferRate.value = total / 20L;
            if (this.activeBuilder != null) {
                if (this.activeBuilder.isDead()) {
                    this.activeBuilder = null;
                }
                else {
                    this.activeBuilder.updateProcess();
                }
            }
            if (this.ticksElapsed % 500 == 0) {
                this.validateStructure();
            }
        }
        else {
            ++this.rotation;
        }
        super.update();
        if (this.ticksElapsed % 20 == 0 && !this.field_145850_b.field_72995_K && this.transferRate.detectChanges()) {
            this.dataManager.forceSync((IManagedData)this.transferRate);
        }
        if (this.field_145850_b.field_72995_K && this.active.value) {
            final List<EntityPlayer> players = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)).func_72314_b(10.0, 10.0, 10.0));
            for (final EntityPlayer player : players) {
                final double dist = player.func_70011_f(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() - 0.4, this.field_174879_c.func_177952_p() + 0.5);
                final double distNext = player.func_70011_f(this.field_174879_c.func_177958_n() + player.field_70159_w + 0.5, this.field_174879_c.func_177956_o() + player.field_70181_x - 0.4, this.field_174879_c.func_177952_p() + player.field_70179_y + 0.5);
                final double threshold = (this.tier.value > 2) ? (this.tier.value - 0.5) : (this.tier.value + 0.5);
                final double boundary = distNext - threshold;
                final double dir = dist - distNext;
                if (boundary <= 0.0) {
                    if (dir < 0.0) {
                        player.func_70091_d(MoverType.PLAYER, -player.field_70159_w * 1.5, -player.field_70181_x * 1.5, -player.field_70179_y * 1.5);
                    }
                    final double multiplier = (threshold - dist) * 0.05;
                    final double xm = (this.field_174879_c.func_177958_n() + 0.5 - player.field_70165_t) / distNext * multiplier;
                    final double ym = (this.field_174879_c.func_177956_o() - 0.4 - player.field_70163_u) / distNext * multiplier;
                    final double zm = (this.field_174879_c.func_177952_p() + 0.5 - player.field_70161_v) / distNext * multiplier;
                    player.func_70091_d(MoverType.PLAYER, -xm, -ym, -zm);
                }
            }
        }
        ++this.ticksElapsed;
    }
    
    public void onStructureClicked(final World world, final BlockPos blockClicked, final IBlockState state, final EntityPlayer player) {
        if (!world.field_72995_K) {
            this.validateStructure();
            FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 16, world, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
        }
    }
    
    public void activateCore() {
        if (this.field_145850_b.field_72995_K || !this.validateStructure()) {
            return;
        }
        if (this.energy.value > this.getCapacity()) {
            this.energy.value = this.getCapacity();
        }
        this.buildGuide.value = false;
        this.coreStructure.formTier(this.tier.value);
        this.updateStabilizers(this.active.value = true);
    }
    
    public void deactivateCore() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.coreStructure.revertTier(this.tier.value);
        this.updateStabilizers(this.active.value = false);
    }
    
    private long getCapacity() {
        if (this.tier.value <= 0 || this.tier.value > 8) {
            LogHelper.error((Object)"Tier not valid! WTF!!!");
            return 0L;
        }
        return (long)DEConfig.coreCapacity[this.tier.value - 1];
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id == 0) {
            if (this.active.value) {
                this.deactivateCore();
            }
            else {
                this.activateCore();
            }
        }
        else if (id == 1) {
            if (!this.active.value && this.tier.value < 8) {
                final ManagedByte tier = this.tier;
                ++tier.value;
                this.validateStructure();
            }
        }
        else if (id == 2) {
            if (!this.active.value && this.tier.value > 1) {
                final ManagedByte tier2 = this.tier;
                --tier2.value;
                this.validateStructure();
            }
        }
        else if (id == 3) {
            if (!this.active.value) {
                this.buildGuide.value = !this.buildGuide.value;
            }
        }
        else if (id == 4 && !this.active.value) {
            this.startBuilder((EntityPlayer)client);
        }
    }
    
    private void startBuilder(final EntityPlayer player) {
        if (this.activeBuilder != null && !this.activeBuilder.isDead()) {
            player.func_145747_a(new TextComponentTranslation("ecore.de.already_assembling.txt", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
        }
        else {
            this.activeBuilder = new EnergyCoreBuilder(this, player);
        }
    }
    
    private void updateStabilizers(final boolean coreActive) {
        for (final ManagedVec3I offset : this.stabOffsets) {
            final BlockPos tilePos = this.field_174879_c.func_177982_a(-offset.vec.x, -offset.vec.y, -offset.vec.z);
            final TileEntity tile = this.field_145850_b.func_175625_s(tilePos);
            if (tile instanceof TileEnergyCoreStabilizer) {
                ((TileEnergyCoreStabilizer)tile).isCoreActive.value = coreActive;
            }
        }
    }
    
    public boolean validateStructure() {
        boolean valid = this.checkStabilizers();
        if (!(this.coreValid.value = this.coreStructure.checkTier(this.tier.value))) {
            final BlockPos pos = this.coreStructure.invalidBlock;
            this.invalidMessage.value = "Error At: x:" + pos.func_177958_n() + ", y:" + pos.func_177956_o() + ", z:" + pos.func_177952_p() + " Expected: " + this.coreStructure.expectedBlock;
            valid = false;
        }
        if (!valid && this.active.value) {
            this.active.value = false;
            this.deactivateCore();
        }
        if (this.structureValid.value = valid) {
            this.invalidMessage.value = "";
        }
        return valid;
    }
    
    public boolean checkStabilizers() {
        boolean flag = true;
        if (this.stabilizersOK.value) {
            for (final ManagedVec3I offset : this.stabOffsets) {
                final BlockPos tilePos = this.field_174879_c.func_177973_b((Vec3i)offset.vec.getPos());
                final TileEntity tile = this.field_145850_b.func_175625_s(tilePos);
                if (!(tile instanceof TileEnergyCoreStabilizer) || !((TileEnergyCoreStabilizer)tile).hasCoreLock.value || ((TileEnergyCoreStabilizer)tile).getCore() != this || !((TileEnergyCoreStabilizer)tile).isStabilizerValid(this.tier.value, this)) {
                    flag = false;
                    break;
                }
            }
            if (!flag) {
                this.stabilizersOK.value = false;
                this.releaseStabilizers();
            }
        }
        else {
            for (int orient = 1; orient < TileEnergyStorageCore.STAB_ORIENTATIONS.length; ++orient) {
                final EnumFacing[] dirs = TileEnergyStorageCore.STAB_ORIENTATIONS[orient];
                final List<TileEnergyCoreStabilizer> stabsFound = new ArrayList<TileEnergyCoreStabilizer>();
                for (int fIndex = 0; fIndex < dirs.length; ++fIndex) {
                    final EnumFacing facing = dirs[fIndex];
                    for (int dist = 0; dist < 16; ++dist) {
                        final BlockPos pos1 = this.field_174879_c.func_177982_a(facing.func_82601_c() * dist, facing.func_96559_d() * dist, facing.func_82599_e() * dist);
                        final TileEntity stabilizer = this.field_145850_b.func_175625_s(pos1);
                        if (stabilizer instanceof TileEnergyCoreStabilizer && (!((TileEnergyCoreStabilizer)stabilizer).hasCoreLock.value || ((TileEnergyCoreStabilizer)stabilizer).getCore() == this) && ((TileEnergyCoreStabilizer)stabilizer).isStabilizerValid(this.tier.value, this)) {
                            stabsFound.add((TileEnergyCoreStabilizer)stabilizer);
                            break;
                        }
                    }
                }
                if (stabsFound.size() == 4) {
                    for (final TileEnergyCoreStabilizer stab : stabsFound) {
                        this.stabOffsets[stabsFound.indexOf(stab)].vec = new Vec3I(this.field_174879_c.func_177958_n() - stab.func_174877_v().func_177958_n(), this.field_174879_c.func_177956_o() - stab.func_174877_v().func_177956_o(), this.field_174879_c.func_177952_p() - stab.func_174877_v().func_177952_p());
                        stab.setCore(this);
                    }
                    this.stabilizersOK.value = true;
                    break;
                }
                flag = false;
            }
        }
        return flag;
    }
    
    private void releaseStabilizers() {
        for (final ManagedVec3I offset : this.stabOffsets) {
            final BlockPos tilePos = this.field_174879_c.func_177982_a(-offset.vec.x, -offset.vec.y, -offset.vec.z);
            final TileEntity tile = this.field_145850_b.func_175625_s(tilePos);
            if (tile instanceof TileEnergyCoreStabilizer) {
                ((TileEnergyCoreStabilizer)tile).hasCoreLock.value = false;
                ((TileEnergyCoreStabilizer)tile).coreOffset.vec.y = 0;
            }
            offset.vec = new Vec3I(0, -1, 0);
        }
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        if (this.field_145850_b.field_72995_K) {
            return 0;
        }
        final long energyReceived = Math.min(this.getExtendedCapacity() - this.energy.value, maxReceive);
        if (!simulate) {
            final ManagedLong energy = this.energy;
            energy.value += energyReceived;
            this.func_70296_d();
        }
        return (int)energyReceived;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        if (this.field_145850_b.field_72995_K) {
            return 0;
        }
        final long energyExtracted = Math.min(this.energy.value, maxExtract);
        if (!simulate) {
            final ManagedLong energy = this.energy;
            energy.value -= energyExtracted;
            this.func_70296_d();
        }
        return (int)energyExtracted;
    }
    
    public long getExtendedStorage() {
        return this.energy.value;
    }
    
    public long getExtendedCapacity() {
        return this.getCapacity();
    }
    
    public boolean isStructureValid() {
        return this.structureValid.value;
    }
    
    public IMultiBlockPart getController() {
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEnergyStorageCore.INFINITE_EXTENT_AABB;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    static {
        STAB_ORIENTATIONS = new EnumFacing[][] { new EnumFacing[0], EnumFacing.field_176754_o, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST }, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH } };
    }
}
