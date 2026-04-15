// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.client.ClientUtils;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import javax.vecmath.Matrix4f;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.EventHandler;
import java.util.Set;
import java.util.HashSet;
import net.minecraft.util.math.Vec3i;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.Vec3d;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.BlockFakeLight;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.world.EnumSkyBlock;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityFloodlight extends TileEntityImmersiveConnectable implements ITickable, IEBlockInterfaces.IAdvancedDirectionalTile, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.ISpawnInterdiction, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IActiveState, IEBlockInterfaces.ILightValue, IOBJModelCallback<IBlockState>
{
    public int energyStorage;
    private int energyDraw;
    private int maximumStorage;
    public boolean active;
    public boolean redstoneControlInverted;
    public EnumFacing facing;
    public EnumFacing side;
    public float rotY;
    public float rotX;
    public List<BlockPos> fakeLights;
    public List<BlockPos> lightsToBePlaced;
    public List<BlockPos> lightsToBeRemoved;
    final int timeBetweenSwitches = 20;
    int switchCooldown;
    private boolean shouldUpdate;
    public boolean computerOn;
    public int controllingComputers;
    public int turnCooldown;
    
    public TileEntityFloodlight() {
        this.energyStorage = 0;
        this.energyDraw = Config.IEConfig.Machines.floodlight_energyDraw;
        this.maximumStorage = Config.IEConfig.Machines.floodlight_maximumStorage;
        this.active = false;
        this.redstoneControlInverted = false;
        this.facing = EnumFacing.NORTH;
        this.side = EnumFacing.UP;
        this.rotY = 0.0f;
        this.rotX = 0.0f;
        this.fakeLights = new ArrayList<BlockPos>();
        this.lightsToBePlaced = new ArrayList<BlockPos>();
        this.lightsToBeRemoved = new ArrayList<BlockPos>();
        this.switchCooldown = 0;
        this.shouldUpdate = true;
        this.computerOn = true;
        this.controllingComputers = 0;
        this.turnCooldown = 0;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.turnCooldown > 0) {
            --this.turnCooldown;
        }
        final boolean b = this.active;
        if (this.shouldUpdate) {
            this.lightsToBePlaced.clear();
            this.updateFakeLights(true, this.active);
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            this.shouldUpdate = false;
        }
        final boolean enabled = (this.controllingComputers > 0 && this.computerOn) || (this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 ^ this.redstoneControlInverted);
        if (this.energyStorage >= (this.active ? this.energyDraw : (this.energyDraw * 10)) && enabled && this.switchCooldown <= 0) {
            this.energyStorage -= this.energyDraw;
            if (!this.active) {
                this.active = true;
            }
        }
        else if (this.active) {
            this.active = false;
            this.switchCooldown = 20;
        }
        --this.switchCooldown;
        if (this.active != b || this.field_145850_b.func_82737_E() % 512L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x1FF)) {
            this.markContainingBlockForUpdate(null);
            this.updateFakeLights(true, this.active);
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.func_174877_v());
        }
        if (!this.active && !this.lightsToBePlaced.isEmpty()) {
            this.lightsToBePlaced.clear();
        }
        if ((!this.lightsToBePlaced.isEmpty() || !this.lightsToBeRemoved.isEmpty()) && this.field_145850_b.func_82737_E() % 8L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x7)) {
            Iterator<BlockPos> it = this.lightsToBePlaced.iterator();
            int timeout = 0;
            while (it.hasNext() && timeout++ < Math.max(16, 32 - this.lightsToBeRemoved.size())) {
                final BlockPos cc = it.next();
                this.field_145850_b.func_180501_a(cc, IEContent.blockFakeLight.func_176203_a(0), 2);
                final TileEntity te = this.field_145850_b.func_175625_s(cc);
                if (te instanceof BlockFakeLight.TileEntityFakeLight) {
                    ((BlockFakeLight.TileEntityFakeLight)te).floodlightCoords = new int[] { this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p() };
                }
                this.fakeLights.add(cc);
                it.remove();
            }
            it = this.lightsToBeRemoved.iterator();
            while (it.hasNext() && timeout++ < 32) {
                final BlockPos cc = it.next();
                if (Utils.getExistingTileEntity(this.field_145850_b, cc) instanceof BlockFakeLight.TileEntityFakeLight) {
                    this.field_145850_b.func_175698_g(cc);
                }
                it.remove();
            }
        }
    }
    
    public void updateFakeLights(final boolean deleteOld, final boolean genNew) {
        final Iterator<BlockPos> it = this.fakeLights.iterator();
        final ArrayList<BlockPos> tempRemove = new ArrayList<BlockPos>();
        while (it.hasNext()) {
            final BlockPos cc = it.next();
            final TileEntity te = this.field_145850_b.func_175625_s(cc);
            if (te instanceof BlockFakeLight.TileEntityFakeLight) {
                if (!deleteOld) {
                    continue;
                }
                tempRemove.add(cc);
            }
            else {
                it.remove();
            }
        }
        if (genNew) {
            float angle = (float)((this.facing == EnumFacing.NORTH) ? 180 : ((this.facing == EnumFacing.EAST) ? 90 : ((this.facing == EnumFacing.WEST) ? -90 : 0)));
            final float yRotation = this.rotY;
            final double angleX = Math.toRadians(this.rotX);
            final Vec3d[] rays = { new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, 1.0) };
            final Matrix4 mat = new Matrix4();
            if (this.side == EnumFacing.DOWN) {
                mat.scale(1.0, -1.0, 1.0);
            }
            else if (this.side != EnumFacing.UP) {
                angle = ((this.facing == EnumFacing.DOWN) ? 180.0f : ((this.facing == EnumFacing.NORTH) ? -90.0f : ((this.facing == EnumFacing.SOUTH) ? 90.0f : angle)));
                if (this.side.func_176740_k() == EnumFacing.Axis.X) {
                    mat.rotate(1.5707963267948966, -1.0, 0.0, 0.0);
                    mat.rotate(1.5707963267948966, 0.0, 0.0, -this.side.func_176743_c().func_179524_a());
                }
                else {
                    mat.rotate(1.5707963267948966, -1.0, 0.0, 0.0);
                    if (this.side == EnumFacing.SOUTH) {
                        mat.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                        if (this.facing.func_176740_k() == EnumFacing.Axis.X) {
                            angle = -angle;
                        }
                    }
                }
            }
            final double angleY = Math.toRadians(angle + yRotation);
            mat.rotate(angleY, 0.0, 1.0, 0.0);
            mat.rotate(-angleX, 1.0, 0.0, 0.0);
            rays[0] = mat.apply(rays[0]);
            mat.rotate(0.39269908169872414, 0.0, 1.0, 0.0);
            rays[1] = mat.apply(rays[1]);
            mat.rotate(-0.19634954084936207, 0.0, 1.0, 0.0);
            rays[5] = mat.apply(rays[5]);
            mat.rotate(-0.39269908169872414, 0.0, 1.0, 0.0);
            rays[6] = mat.apply(rays[6]);
            mat.rotate(-0.19634954084936207, 0.0, 1.0, 0.0);
            rays[2] = mat.apply(rays[2]);
            mat.rotate(0.39269908169872414, 0.0, 1.0, 0.0);
            mat.rotate(0.39269908169872414, 1.0, 0.0, 0.0);
            rays[3] = mat.apply(rays[3]);
            mat.rotate(-0.19634954084936207, 1.0, 0.0, 0.0);
            rays[7] = mat.apply(rays[7]);
            mat.rotate(-0.39269908169872414, 1.0, 0.0, 0.0);
            rays[8] = mat.apply(rays[8]);
            mat.rotate(-0.19634954084936207, 1.0, 0.0, 0.0);
            rays[4] = mat.apply(rays[4]);
            mat.rotate(0.39269908169872414, 1.0, 0.0, 0.0);
            mat.rotate(0.19634954084936207, 1.0, 0.0, 0.0);
            mat.rotate(0.19634954084936207, 0.0, 1.0, 0.0);
            rays[9] = mat.apply(rays[9]);
            mat.rotate(-0.39269908169872414, 0.0, 1.0, 0.0);
            rays[10] = mat.apply(rays[10]);
            mat.rotate(-0.39269908169872414, 1.0, 0.0, 0.0);
            rays[11] = mat.apply(rays[11]);
            mat.rotate(0.39269908169872414, 0.0, 1.0, 0.0);
            rays[12] = mat.apply(rays[12]);
            for (int ray = 0; ray < rays.length; ++ray) {
                final int offset = (ray == 0) ? 0 : ((ray < 4) ? 3 : 1);
                this.placeLightAlongVector(rays[ray], offset, tempRemove);
            }
        }
        this.lightsToBeRemoved.addAll(tempRemove);
    }
    
    public void placeLightAlongVector(final Vec3d vec, final int offset, final ArrayList<BlockPos> checklist) {
        final Vec3d light = new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(0.5, 0.75, 0.5);
        final int range = 32;
        final HashSet<BlockPos> ignore = new HashSet<BlockPos>();
        ignore.add(this.func_174877_v());
        final BlockPos hit = Utils.rayTraceForFirst(Utils.addVectors(vec, light), light.func_72441_c(vec.field_72450_a * range, vec.field_72448_b * range, vec.field_72449_c * range), this.field_145850_b, ignore);
        final double maxDistance = (hit != null) ? new Vec3d((Vec3i)hit).func_72441_c(0.5, 0.75, 0.5).func_72436_e(light) : (range * range);
        for (int i = 1 + offset; i <= range; ++i) {
            final BlockPos target = this.func_174877_v().func_177963_a((double)Math.round(vec.field_72450_a * i), (double)Math.round(vec.field_72448_b * i), (double)Math.round(vec.field_72449_c * i));
            final double dist = vec.field_72450_a * i * vec.field_72450_a * i + vec.field_72448_b * i * vec.field_72448_b * i + vec.field_72449_c * i * vec.field_72449_c * i;
            if (dist > maxDistance) {
                break;
            }
            if (!this.field_145850_b.func_189509_E(target)) {
                if (!target.equals((Object)this.func_174877_v()) && this.field_145850_b.func_175623_d(target)) {
                    if (!checklist.remove(target)) {
                        this.lightsToBePlaced.add(target);
                    }
                    i += 2;
                }
            }
        }
    }
    
    public double getInterdictionRangeSquared() {
        return this.active ? 1024.0 : 0.0;
    }
    
    @Override
    public void func_145843_s() {
        synchronized (EventHandler.interdictionTiles) {
            EventHandler.interdictionTiles.remove(this);
        }
        super.func_145843_s();
    }
    
    @Override
    public void onChunkUnload() {
        synchronized (EventHandler.interdictionTiles) {
            EventHandler.interdictionTiles.remove(this);
        }
        super.onChunkUnload();
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        final boolean oldActive = this.active;
        this.active = nbt.func_74767_n("active");
        this.energyStorage = nbt.func_74762_e("energy");
        this.redstoneControlInverted = nbt.func_74767_n("redstoneControlInverted");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.side = EnumFacing.func_82600_a(nbt.func_74762_e("side"));
        this.rotY = nbt.func_74760_g("rotY");
        this.rotX = nbt.func_74760_g("rotX");
        final int lightAmount = nbt.func_74762_e("lightAmount");
        this.fakeLights.clear();
        for (int i = 0; i < lightAmount; ++i) {
            final int[] icc = nbt.func_74759_k("fakeLight_" + i);
            this.fakeLights.add(new BlockPos(icc[0], icc[1], icc[2]));
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && this.field_145850_b != null) {
            this.markContainingBlockForUpdate(null);
        }
        if (descPacket) {
            this.controllingComputers = (nbt.func_74767_n("computerControlled") ? 1 : 0);
            this.computerOn = nbt.func_74767_n("computerOn");
        }
        if (this.field_145850_b != null && oldActive != this.active) {
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74757_a("active", this.active);
        nbt.func_74768_a("energyStorage", this.energyStorage);
        nbt.func_74757_a("redstoneControlInverted", this.redstoneControlInverted);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("side", this.side.ordinal());
        nbt.func_74776_a("rotY", this.rotY);
        nbt.func_74776_a("rotX", this.rotX);
        nbt.func_74768_a("lightAmount", this.fakeLights.size());
        for (int i = 0; i < this.fakeLights.size(); ++i) {
            final BlockPos cc = this.fakeLights.get(i);
            nbt.func_74783_a("fakeLight_" + i, new int[] { cc.func_177958_n(), cc.func_177956_o(), cc.func_177952_p() });
        }
        if (descPacket) {
            nbt.func_74757_a("computerControlled", this.controllingComputers > 0);
            nbt.func_74757_a("computerOn", this.computerOn);
        }
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return true;
    }
    
    @Override
    protected boolean isRelay() {
        return true;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        if (amount <= 0 || this.energyStorage >= this.maximumStorage) {
            return 0;
        }
        if (!simulate) {
            final int rec = Math.min(this.maximumStorage - this.energyStorage, amount);
            this.energyStorage += rec;
            return rec;
        }
        return Math.min(this.maximumStorage - this.energyStorage, amount);
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 1) {
            this.markContainingBlockForUpdate(null);
            this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.func_174877_v());
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final int xDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177958_n() - this.func_174877_v().func_177958_n()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177958_n() - this.func_174877_v().func_177958_n()) : 0));
        final int yDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177956_o() - this.func_174877_v().func_177956_o()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177956_o() - this.func_174877_v().func_177956_o()) : 0));
        final int zDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177952_p() - this.func_174877_v().func_177952_p()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177952_p() - this.func_174877_v().func_177952_p()) : 0));
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        switch (this.side) {
            case DOWN:
            case UP: {
                x = ((Math.abs(xDif) >= Math.abs(zDif)) ? ((xDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                y = ((this.side == EnumFacing.DOWN) ? 0.9375 : 0.0625);
                z = ((Math.abs(zDif) > Math.abs(xDif)) ? ((zDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                break;
            }
            case NORTH:
            case SOUTH: {
                x = ((Math.abs(xDif) >= Math.abs(yDif)) ? ((xDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                y = ((Math.abs(yDif) > Math.abs(xDif)) ? ((yDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                z = ((this.side == EnumFacing.NORTH) ? 0.9375 : 0.0625);
                break;
            }
            default: {
                x = ((this.side == EnumFacing.WEST) ? 0.9375 : 0.0625);
                y = ((Math.abs(yDif) >= Math.abs(zDif)) ? ((yDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                z = ((Math.abs(zDif) > Math.abs(yDif)) ? ((zDif >= 0) ? 0.9375 : 0.0625) : 0.5);
                break;
            }
        }
        return new Vec3d(x, y, z);
    }
    
    public float[] getBlockBounds() {
        return new float[] { (this.side.func_176740_k() == EnumFacing.Axis.X) ? 0.0f : 0.0625f, (this.side.func_176740_k() == EnumFacing.Axis.Y) ? 0.0f : 0.0625f, (this.side.func_176740_k() == EnumFacing.Axis.Z) ? 0.0f : 0.0625f, (this.side.func_176740_k() == EnumFacing.Axis.X) ? 1.0f : 0.9375f, (this.side.func_176740_k() == EnumFacing.Axis.Y) ? 1.0f : 0.9375f, (this.side.func_176740_k() == EnumFacing.Axis.Z) ? 1.0f : 0.9375f };
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return IEProperties.BOOLEANS[0];
    }
    
    public boolean getIsActive() {
        return this.active;
    }
    
    public int getLightValue() {
        return this.active ? 15 : 0;
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af() && side != this.side) {
            final boolean base = (this.side == EnumFacing.DOWN) ? (hitY >= 0.8125) : ((this.side == EnumFacing.UP) ? (hitY <= 0.1875) : ((this.side == EnumFacing.NORTH) ? (hitZ >= 0.8125) : ((this.side == EnumFacing.UP) ? (hitZ <= 0.1875) : ((this.side == EnumFacing.WEST) ? (hitX >= 0.8125) : (hitX <= 0.1875)))));
            if (base) {
                this.redstoneControlInverted = !this.redstoneControlInverted;
                ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsControl." + (this.redstoneControlInverted ? "invertedOn" : "invertedOff"), new Object[0]));
                this.func_70296_d();
                this.markContainingBlockForUpdate(null);
                return true;
            }
        }
        if (side.func_176740_k() == this.side.func_176740_k()) {
            this.turnY(player.func_70093_af(), false);
        }
        else {
            this.turnX(player.func_70093_af(), false);
        }
        return true;
    }
    
    public EnumFacing getFacing() {
        return this.side;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.side = facing;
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
    
    public void onDirectionalPlacement(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        EnumFacing f = EnumFacing.func_176733_a((double)placer.field_70177_z);
        if (f == side.func_176734_d()) {
            f = ((placer.field_70125_A > 0.0f) ? EnumFacing.DOWN : EnumFacing.UP);
        }
        this.facing = f;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        if ("glass".equals(group)) {
            return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT;
        }
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.SOLID;
    }
    
    @SideOnly(Side.CLIENT)
    public Optional<TRSRTransformation> applyTransformations(final IBlockState object, final String group, Optional<TRSRTransformation> transform) {
        if (!transform.isPresent()) {
            transform = Optional.of(new TRSRTransformation((Matrix4f)null));
        }
        final Matrix4f mat = transform.get().getMatrix();
        final Vector3f transl = new Vector3f(0.5f, 0.5f, 0.5f);
        double yaw = 0.0;
        double pitch = 0.0;
        double roll = 0.0;
        if (this.side.func_176740_k() == EnumFacing.Axis.Y) {
            yaw = ((this.facing == EnumFacing.SOUTH) ? 180.0 : ((this.facing == EnumFacing.WEST) ? 90.0 : ((this.facing == EnumFacing.EAST) ? -90.0 : 0.0)));
            if (this.side == EnumFacing.DOWN) {
                roll = 180.0;
            }
        }
        else {
            if (this.side == EnumFacing.NORTH) {
                pitch = 90.0;
                yaw = 180.0;
            }
            if (this.side == EnumFacing.SOUTH) {
                pitch = 90.0;
            }
            if (this.side == EnumFacing.WEST) {
                pitch = 90.0;
                yaw = -90.0;
            }
            if (this.side == EnumFacing.EAST) {
                pitch = 90.0;
                yaw = 90.0;
            }
            if (this.facing == EnumFacing.DOWN) {
                roll += 180.0;
            }
            else if (this.side.func_176740_k() == EnumFacing.Axis.X && this.facing.func_176740_k() == EnumFacing.Axis.Z) {
                roll += 90 * this.facing.func_176743_c().func_179524_a() * this.side.func_176743_c().func_179524_a();
            }
            else if (this.side.func_176740_k() == EnumFacing.Axis.Z && this.facing.func_176740_k() == EnumFacing.Axis.X) {
                roll += -90 * this.facing.func_176743_c().func_179524_a() * this.side.func_176743_c().func_179524_a();
            }
        }
        transl.add((Tuple3f)new Vector3f(this.side.func_82601_c() * 0.125f, this.side.func_96559_d() * 0.125f, this.side.func_82599_e() * 0.125f));
        if ("axis".equals(group) || "light".equals(group) || "off".equals(group) || "glass".equals(group)) {
            if (this.side.func_176740_k() == EnumFacing.Axis.Y) {
                yaw += this.rotY;
            }
            else {
                roll += this.rotY;
            }
            if ("light".equals(group) || "off".equals(group) || "glass".equals(group)) {
                pitch += this.rotX;
            }
        }
        mat.setRotation(ClientUtils.degreeToQuaterion(pitch, yaw, roll));
        mat.setTranslation(transl);
        return Optional.of(new TRSRTransformation(mat));
    }
    
    @SideOnly(Side.CLIENT)
    public String getCacheKey(final IBlockState object) {
        return this.side + ":" + this.facing + ":" + this.rotX + ":" + this.rotY + ":" + this.active;
    }
    
    public boolean canComputerTurn() {
        return this.turnCooldown <= 0 || !this.active;
    }
    
    public void turnX(final boolean dir, final boolean throwException) {
        if (this.canComputerTurn()) {
            this.rotX = Math.min(191.25f, Math.max(-11.25f, this.rotX + (dir ? -11.25f : 11.25f)));
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 255, 0);
            this.turnCooldown = 20;
            this.shouldUpdate = true;
            return;
        }
        if (throwException) {
            throw new IllegalArgumentException("The floodlight can't turn again yet.");
        }
    }
    
    public void turnY(final boolean dir, final boolean throwException) {
        if (this.canComputerTurn()) {
            this.rotY += (float)(dir ? -11.25 : 11.25);
            this.rotY %= 360.0f;
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 255, 0);
            this.turnCooldown = 20;
            this.shouldUpdate = true;
            return;
        }
        if (throwException) {
            throw new IllegalArgumentException("The floodlight can't turn again yet.");
        }
    }
    
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
