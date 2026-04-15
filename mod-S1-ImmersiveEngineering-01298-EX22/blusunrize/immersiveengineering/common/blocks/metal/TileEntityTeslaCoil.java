// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Random;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.DamageSource;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.ITeslaEntity;
import net.minecraft.potion.PotionEffect;
import blusunrize.immersiveengineering.common.util.IEPotions;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.Config;
import java.util.function.Predicate;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.api.tool.IElectricEquipment;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityTeslaCoil extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IHammerInteraction
{
    public boolean dummy;
    public FluxStorage energyStorage;
    public boolean redstoneControlInverted;
    public EnumFacing facing;
    public boolean lowPower;
    private Vec3d soundPos;
    @SideOnly(Side.CLIENT)
    public static ArrayListMultimap<BlockPos, LightningAnimation> effectMap;
    private static final IElectricEquipment.ElectricSource TC_FIELD;
    AxisAlignedBB renderBB;
    EnergyHelper.IEForgeEnergyWrapper[] wrappers;
    
    public TileEntityTeslaCoil() {
        this.dummy = false;
        this.energyStorage = new FluxStorage(48000);
        this.redstoneControlInverted = false;
        this.facing = EnumFacing.UP;
        this.lowPower = false;
        this.soundPos = null;
        this.wrappers = EnergyHelper.IEForgeEnergyWrapper.getDefaultWrapperArray(this);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.dummy) {
            return;
        }
        synchronized (this) {
            if (this.field_145850_b.field_72995_K && this.soundPos != null) {
                this.field_145850_b.func_184134_a(this.soundPos.field_72450_a, this.soundPos.field_72448_b, this.soundPos.field_72449_c, IESounds.tesla, SoundCategory.BLOCKS, 2.5f, 0.5f + Utils.RAND.nextFloat(), true);
                this.soundPos = null;
            }
        }
        if (this.field_145850_b.field_72995_K && TileEntityTeslaCoil.effectMap.containsKey((Object)this.field_174879_c)) {
            TileEntityTeslaCoil.effectMap.get((Object)this.field_174879_c).removeIf(LightningAnimation::tick);
        }
        final int timeKey = this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p();
        int energyDrain = Config.IEConfig.Machines.teslacoil_consumption;
        if (this.lowPower) {
            energyDrain /= 2;
        }
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 32L == (timeKey & 0x1F) && this.canRun(energyDrain)) {
            this.energyStorage.extractEnergy(energyDrain, false);
            double radius = 6.0;
            if (this.lowPower) {
                radius /= 2.0;
            }
            final AxisAlignedBB aabbSmall = new AxisAlignedBB(this.func_174877_v().func_177958_n() + 0.5 - radius, this.func_174877_v().func_177956_o() + 0.5 - radius, this.func_174877_v().func_177952_p() + 0.5 - radius, this.func_174877_v().func_177958_n() + 0.5 + radius, this.func_174877_v().func_177956_o() + 0.5 + radius, this.func_174877_v().func_177952_p() + 0.5 + radius);
            final AxisAlignedBB aabb = aabbSmall.func_186662_g(radius / 2.0);
            final List<Entity> targetsAll = this.field_145850_b.func_72872_a((Class)Entity.class, aabb);
            Entity e;
            final List<Entity> targets = targetsAll.stream().filter(e -> e instanceof EntityLivingBase && aabbSmall.func_72326_a(e.func_174813_aQ())).collect((Collector<? super Object, ?, List<Entity>>)Collectors.toList());
            EntityLivingBase target = null;
            if (!targets.isEmpty()) {
                final IEDamageSources.ElectricDamageSource dmgsrc = IEDamageSources.causeTeslaDamage(Config.IEConfig.Machines.teslacoil_damage, this.lowPower);
                final int randomTarget = Utils.RAND.nextInt(targets.size());
                target = (EntityLivingBase)targets.get(randomTarget);
                if (target != null && !this.field_145850_b.field_72995_K) {
                    energyDrain = Config.IEConfig.Machines.teslacoil_consumption_active;
                    if (this.lowPower) {
                        energyDrain /= 2;
                    }
                    if (this.energyStorage.extractEnergy(energyDrain, true) == energyDrain) {
                        this.energyStorage.extractEnergy(energyDrain, false);
                        if (dmgsrc.apply((Entity)target)) {
                            final int prevFire = target.field_190534_ay;
                            target.field_190534_ay = 1;
                            target.func_70690_d(new PotionEffect(IEPotions.stunned, 128));
                            target.field_190534_ay = prevFire;
                        }
                        this.sendRenderPacket((Entity)target);
                    }
                }
            }
            final Iterator<Entity> iterator = targetsAll.iterator();
            while (iterator.hasNext()) {
                e = iterator.next();
                if (e != target) {
                    if (e instanceof ITeslaEntity) {
                        ((ITeslaEntity)e).onHit(this, this.lowPower);
                    }
                    else {
                        if (!(e instanceof EntityLivingBase)) {
                            continue;
                        }
                        IElectricEquipment.applyToEntity((EntityLivingBase)e, null, TileEntityTeslaCoil.TC_FIELD);
                    }
                }
            }
            if (targets.isEmpty() && this.field_145850_b.func_82737_E() % 128L == (timeKey & 0x7F)) {
                double tV = (Utils.RAND.nextDouble() - 0.5) * 8.0;
                double tH = (Utils.RAND.nextDouble() - 0.5) * 8.0;
                if (this.lowPower) {
                    tV /= 2.0;
                    tH /= 2.0;
                }
                tV += ((tV < 0.0) ? -2.0 : 2.0);
                tH += ((tH < 0.0) ? -2.0 : 2.0);
                final BlockPos targetBlock = this.func_174877_v().func_177963_a((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.0 : tH, (this.facing.func_176740_k() == EnumFacing.Axis.Y) ? 0.0 : tV, (this.facing.func_176740_k() == EnumFacing.Axis.Y) ? tV : ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? tH : 0.0));
                double tL = 0.0;
                boolean targetFound = false;
                if (!this.field_145850_b.func_175623_d(targetBlock)) {
                    final IBlockState state = this.field_145850_b.func_180495_p(targetBlock);
                    final AxisAlignedBB blockBounds = state.func_185900_c((IBlockAccess)this.field_145850_b, targetBlock);
                    if (this.facing == EnumFacing.UP) {
                        tL = targetBlock.func_177956_o() - this.func_174877_v().func_177956_o() + blockBounds.field_72337_e;
                    }
                    else if (this.facing == EnumFacing.DOWN) {
                        tL = targetBlock.func_177956_o() - this.func_174877_v().func_177956_o() + blockBounds.field_72338_b;
                    }
                    else if (this.facing == EnumFacing.NORTH) {
                        tL = targetBlock.func_177952_p() - this.func_174877_v().func_177952_p() + blockBounds.field_72339_c;
                    }
                    else if (this.facing == EnumFacing.SOUTH) {
                        tL = targetBlock.func_177952_p() - this.func_174877_v().func_177952_p() + blockBounds.field_72334_f;
                    }
                    else if (this.facing == EnumFacing.WEST) {
                        tL = targetBlock.func_177958_n() - this.func_174877_v().func_177958_n() + blockBounds.field_72340_a;
                    }
                    else {
                        tL = targetBlock.func_177958_n() - this.func_174877_v().func_177958_n() + blockBounds.field_72336_d;
                    }
                    targetFound = true;
                }
                else {
                    boolean positiveFirst = Utils.RAND.nextBoolean();
                    for (int i = 0; i < 2; ++i) {
                        for (int ll = 0; ll <= 6; ++ll) {
                            final BlockPos targetBlock2 = targetBlock.func_177967_a(positiveFirst ? this.facing : this.facing.func_176734_d(), ll);
                            if (!this.field_145850_b.func_175623_d(targetBlock2)) {
                                final IBlockState state2 = this.field_145850_b.func_180495_p(targetBlock2);
                                final AxisAlignedBB blockBounds2 = state2.func_185900_c((IBlockAccess)this.field_145850_b, targetBlock2);
                                tL = ((this.facing.func_176740_k() == EnumFacing.Axis.Y) ? (targetBlock2.func_177956_o() - this.func_174877_v().func_177956_o()) : ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? (targetBlock2.func_177952_p() - this.func_174877_v().func_177952_p()) : ((double)(targetBlock2.func_177952_p() - this.func_174877_v().func_177952_p()))));
                                final EnumFacing tempF = positiveFirst ? this.facing : this.facing.func_176734_d();
                                if (tempF == EnumFacing.UP) {
                                    tL += blockBounds2.field_72337_e;
                                }
                                else if (tempF == EnumFacing.DOWN) {
                                    tL += blockBounds2.field_72338_b;
                                }
                                else if (tempF == EnumFacing.NORTH) {
                                    tL += blockBounds2.field_72339_c;
                                }
                                else if (tempF == EnumFacing.SOUTH) {
                                    tL += blockBounds2.field_72334_f;
                                }
                                else if (tempF == EnumFacing.WEST) {
                                    tL += blockBounds2.field_72340_a;
                                }
                                else {
                                    tL += blockBounds2.field_72336_d;
                                }
                                targetFound = true;
                                break;
                            }
                        }
                        if (targetFound) {
                            break;
                        }
                        positiveFirst = !positiveFirst;
                    }
                }
                if (targetFound) {
                    this.sendFreePacket(tL, tH, tV);
                }
            }
            this.func_70296_d();
        }
    }
    
    protected void sendRenderPacket(final Entity target) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("targetEntity", target.func_145782_y());
        ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageTileSync(this, tag));
    }
    
    protected void sendFreePacket(final double tL, final double tH, final double tV) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74780_a("tL", tL);
        tag.func_74780_a("tV", tV);
        tag.func_74780_a("tH", tH);
        ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageTileSync(this, tag));
    }
    
    @Override
    public void receiveMessageFromServer(final NBTTagCompound message) {
        if (message.func_74764_b("targetEntity")) {
            final Entity target = this.field_145850_b.func_73045_a(message.func_74762_e("targetEntity"));
            if (target instanceof EntityLivingBase) {
                final double dx = target.field_70165_t - this.func_174877_v().func_177958_n();
                final double dy = target.field_70163_u - this.func_174877_v().func_177956_o();
                final double dz = target.field_70161_v - this.func_174877_v().func_177952_p();
                EnumFacing f = null;
                if (this.facing.func_176740_k() == EnumFacing.Axis.Y) {
                    if (Math.abs(dz) > Math.abs(dx)) {
                        f = ((dz < 0.0) ? EnumFacing.NORTH : EnumFacing.SOUTH);
                    }
                    else {
                        f = ((dx < 0.0) ? EnumFacing.WEST : EnumFacing.EAST);
                    }
                }
                else if (this.facing.func_176740_k() == EnumFacing.Axis.Z) {
                    if (Math.abs(dy) > Math.abs(dx)) {
                        f = ((dy < 0.0) ? EnumFacing.DOWN : EnumFacing.UP);
                    }
                    else {
                        f = ((dx < 0.0) ? EnumFacing.WEST : EnumFacing.EAST);
                    }
                }
                else if (Math.abs(dy) > Math.abs(dz)) {
                    f = ((dy < 0.0) ? EnumFacing.DOWN : EnumFacing.UP);
                }
                else {
                    f = ((dz < 0.0) ? EnumFacing.NORTH : EnumFacing.SOUTH);
                }
                final double verticalOffset = 1.0 + Utils.RAND.nextDouble() * 0.25;
                Vec3d coilPos = new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(0.5, 0.5, 0.5);
                coilPos = coilPos.func_72441_c(this.facing.func_82601_c() * verticalOffset, this.facing.func_96559_d() * verticalOffset, this.facing.func_82599_e() * verticalOffset);
                if (f != null) {
                    coilPos = coilPos.func_72441_c(f.func_82601_c() * 0.375, f.func_96559_d() * 0.375, f.func_82599_e() * 0.375);
                    f = f.func_176732_a(this.facing.func_176740_k());
                    final double dShift = (Utils.RAND.nextDouble() - 0.5) * 0.75;
                    coilPos = coilPos.func_72441_c(f.func_82601_c() * dShift, f.func_96559_d() * dShift, f.func_82599_e() * dShift);
                }
                this.addAnimation(new LightningAnimation(coilPos, (EntityLivingBase)target));
                synchronized (this) {
                    this.soundPos = coilPos;
                }
            }
        }
        else if (message.func_74764_b("tL")) {
            this.initFreeStreamer(message.func_74769_h("tL"), message.func_74769_h("tV"), message.func_74769_h("tH"));
        }
    }
    
    public void initFreeStreamer(final double tL, final double tV, final double tH) {
        final double tx = (this.facing.func_176740_k() == EnumFacing.Axis.X) ? tL : tH;
        final double ty = (this.facing.func_176740_k() == EnumFacing.Axis.Y) ? tL : tV;
        final double tz = (this.facing.func_176740_k() == EnumFacing.Axis.Y) ? tV : ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? tH : tL);
        EnumFacing f = null;
        if (this.facing.func_176740_k() == EnumFacing.Axis.Y) {
            if (Math.abs(tz) > Math.abs(tx)) {
                f = ((tz < 0.0) ? EnumFacing.NORTH : EnumFacing.SOUTH);
            }
            else {
                f = ((tx < 0.0) ? EnumFacing.WEST : EnumFacing.EAST);
            }
        }
        else if (this.facing.func_176740_k() == EnumFacing.Axis.Z) {
            if (Math.abs(ty) > Math.abs(tx)) {
                f = ((ty < 0.0) ? EnumFacing.DOWN : EnumFacing.UP);
            }
            else {
                f = ((tx < 0.0) ? EnumFacing.WEST : EnumFacing.EAST);
            }
        }
        else if (Math.abs(ty) > Math.abs(tz)) {
            f = ((ty < 0.0) ? EnumFacing.DOWN : EnumFacing.UP);
        }
        else {
            f = ((tz < 0.0) ? EnumFacing.NORTH : EnumFacing.SOUTH);
        }
        final double verticalOffset = 1.0 + Utils.RAND.nextDouble() * 0.25;
        Vec3d coilPos = new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(0.5, 0.5, 0.5);
        coilPos = coilPos.func_72441_c(this.facing.func_82601_c() * verticalOffset, this.facing.func_96559_d() * verticalOffset, this.facing.func_82599_e() * verticalOffset);
        coilPos = coilPos.func_72441_c(f.func_82601_c() * 0.375, f.func_96559_d() * 0.375, f.func_82599_e() * 0.375);
        f = f.func_176732_a(this.facing.func_176740_k());
        final double dShift = (Utils.RAND.nextDouble() - 0.5) * 0.75;
        coilPos = coilPos.func_72441_c(f.func_82601_c() * dShift, f.func_96559_d() * dShift, f.func_82599_e() * dShift);
        this.addAnimation(new LightningAnimation(coilPos, new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(tx, ty, tz)));
        this.field_145850_b.func_184134_a((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), IESounds.tesla, SoundCategory.BLOCKS, 2.5f, 0.5f + Utils.RAND.nextFloat(), true);
    }
    
    private void addAnimation(final LightningAnimation ani) {
        Minecraft.func_71410_x().func_152343_a(() -> TileEntityTeslaCoil.effectMap.put((Object)this.func_174877_v(), (Object)ani));
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.dummy = nbt.func_74767_n("dummy");
        this.redstoneControlInverted = nbt.func_74767_n("redstoneInverted");
        this.lowPower = nbt.func_74767_n("lowPower");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.energyStorage.readFromNBT(nbt);
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74757_a("dummy", this.dummy);
        nbt.func_74757_a("redstoneInverted", this.redstoneControlInverted);
        nbt.func_74757_a("lowPower", this.lowPower);
        if (this.facing != null) {
            nbt.func_74768_a("facing", this.facing.ordinal());
        }
        this.energyStorage.writeToNBT(nbt);
    }
    
    public float[] getBlockBounds() {
        if (!this.dummy) {
            return null;
        }
        switch (this.facing) {
            case DOWN: {
                return new float[] { 0.125f, 0.125f, 0.125f, 0.875f, 1.0f, 0.875f };
            }
            case UP: {
                return new float[] { 0.125f, 0.0f, 0.125f, 0.875f, 0.875f, 0.875f };
            }
            case NORTH: {
                return new float[] { 0.125f, 0.125f, 0.125f, 0.875f, 0.875f, 1.0f };
            }
            case SOUTH: {
                return new float[] { 0.125f, 0.125f, 0.0f, 0.875f, 0.875f, 0.875f };
            }
            case WEST: {
                return new float[] { 0.125f, 0.125f, 0.125f, 1.0f, 0.875f, 0.875f };
            }
            case EAST: {
                return new float[] { 0.0f, 0.125f, 0.125f, 0.875f, 0.875f, 0.875f };
            }
            default: {
                return null;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderBB == null) {
            this.renderBB = new AxisAlignedBB(this.func_174877_v().func_177982_a(-8, -8, -8), this.func_174877_v().func_177982_a(8, 8, 8));
        }
        return this.renderBB;
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (this.dummy) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177967_a(this.facing, -1));
            return te instanceof TileEntityTeslaCoil && ((TileEntityTeslaCoil)te).hammerUseSide(side, player, hitX, hitY, hitZ);
        }
        if (player.func_70093_af()) {
            int energyDrain = Config.IEConfig.Machines.teslacoil_consumption;
            if (this.lowPower) {
                energyDrain /= 2;
            }
            if (this.canRun(energyDrain)) {
                player.func_70097_a(IEDamageSources.causeTeslaPrimaryDamage(), Float.MAX_VALUE);
            }
            else {
                this.lowPower = !this.lowPower;
                ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.tesla." + (this.lowPower ? "lowPower" : "highPower"), new Object[0]));
                this.func_70296_d();
            }
        }
        else {
            this.redstoneControlInverted = !this.redstoneControlInverted;
            ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsControl." + (this.redstoneControlInverted ? "invertedOn" : "invertedOff"), new Object[0]));
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
        return true;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 0;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    public boolean isDummy() {
        return this.dummy;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.field_145850_b.func_175656_a(pos.func_177972_a(this.facing), state);
        ((TileEntityTeslaCoil)this.field_145850_b.func_175625_s(pos.func_177972_a(this.facing))).dummy = true;
        ((TileEntityTeslaCoil)this.field_145850_b.func_175625_s(pos.func_177972_a(this.facing))).facing = this.facing;
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 1; ++i) {
            if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177967_a(this.facing, this.dummy ? -1 : 0).func_177967_a(this.facing, i)) instanceof TileEntityTeslaCoil) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177967_a(this.facing, this.dummy ? -1 : 0).func_177967_a(this.facing, i));
            }
        }
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        if (this.dummy) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177967_a(this.facing, -1));
            if (te instanceof TileEntityTeslaCoil) {
                return ((TileEntityTeslaCoil)te).getFluxStorage();
            }
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return this.dummy ? IEEnums.SideConfig.NONE : IEEnums.SideConfig.INPUT;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (!this.dummy) {
            return this.wrappers[(facing == null) ? 0 : facing.ordinal()];
        }
        return null;
    }
    
    public boolean canRun(final int energyDrain) {
        return (this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 ^ this.redstoneControlInverted) && this.energyStorage.getEnergyStored() >= energyDrain;
    }
    
    static {
        TC_FIELD = new IElectricEquipment.ElectricSource(-1.0f);
    }
    
    public static class LightningAnimation
    {
        public Vec3d startPos;
        public EntityLivingBase targetEntity;
        public Vec3d targetPos;
        private int lifeTimer;
        private final int ANIMATION_MAX = 4;
        private int animationTimer;
        public List<Vec3d> subPoints;
        private Vec3d prevTarget;
        
        public LightningAnimation(final Vec3d startPos, final EntityLivingBase targetEntity) {
            this.lifeTimer = 20;
            this.animationTimer = 4;
            this.subPoints = new ArrayList<Vec3d>();
            this.startPos = startPos;
            this.targetEntity = targetEntity;
        }
        
        public LightningAnimation(final Vec3d startPos, final Vec3d targetPos) {
            this.lifeTimer = 20;
            this.animationTimer = 4;
            this.subPoints = new ArrayList<Vec3d>();
            this.startPos = startPos;
            this.targetPos = targetPos;
        }
        
        public boolean shoudlRecalculateLightning() {
            if (this.subPoints.isEmpty() || this.animationTimer == 0) {
                return true;
            }
            boolean b = false;
            final Vec3d end = (this.targetEntity != null) ? this.targetEntity.func_174791_d() : this.targetPos;
            if (this.prevTarget != null) {
                b = (this.prevTarget.func_72438_d(end) > 1.0);
            }
            this.prevTarget = end;
            return b;
        }
        
        public void createLightning(final Random rand) {
            this.subPoints.clear();
            final Vec3d end = (this.targetEntity != null) ? this.targetEntity.func_174791_d() : this.targetPos;
            final Vec3d dist = end.func_178788_d(this.startPos);
            final double points = 12.0;
            for (int i = 0; i < points; ++i) {
                final Vec3d sub = this.startPos.func_72441_c(dist.field_72450_a / points * i, dist.field_72448_b / points * i, dist.field_72449_c / points * i);
                final double fixPointDist = (i - points / 2.0) / (points / 2.0);
                final double mod = 1.0 - 0.75 * Math.abs(fixPointDist);
                double offX = (rand.nextDouble() - 0.5) * mod;
                double offY = (rand.nextDouble() - 0.5) * mod;
                double offZ = (rand.nextDouble() - 0.5) * mod;
                if (fixPointDist < 0.0) {
                    offY += 0.75 * mod * (0.75 + fixPointDist);
                    offX = ((sub.field_72450_a - this.startPos.field_72450_a < 0.0) ? (-Math.abs(offX)) : Math.abs(offX));
                    offZ = ((sub.field_72449_c - this.startPos.field_72449_c < 0.0) ? (-Math.abs(offZ)) : Math.abs(offZ));
                }
                else {
                    offY = Math.min(end.field_72448_b + 1.0 * (1.0 - fixPointDist) * -Math.signum(dist.field_72448_b), offY);
                    offX = Math.abs(offX) * (end.field_72450_a - sub.field_72450_a);
                    offZ = Math.abs(offZ) * (end.field_72449_c - sub.field_72449_c);
                }
                this.subPoints.add(sub.func_72441_c(offX, offY, offZ));
            }
            this.animationTimer = 4 + Utils.RAND.nextInt(5) - 2;
        }
        
        public boolean tick() {
            --this.animationTimer;
            --this.lifeTimer;
            return this.lifeTimer <= 0;
        }
    }
}
