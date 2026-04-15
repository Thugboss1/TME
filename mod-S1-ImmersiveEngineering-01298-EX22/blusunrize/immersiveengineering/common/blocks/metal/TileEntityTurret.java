// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.IEntityOwnable;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.Collections;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public abstract class TileEntityTurret extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IIEInventory, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.IEntityProof, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IHasObjProperty
{
    public boolean dummy;
    public FluxStorage energyStorage;
    public boolean redstoneControlInverted;
    public EnumFacing facing;
    public String owner;
    public List<String> targetList;
    public boolean whitelist;
    public boolean attackAnimals;
    public boolean attackPlayers;
    public boolean attackNeutrals;
    protected int tick;
    protected EntityLivingBase target;
    public float rotationYaw;
    public float rotationPitch;
    private UUID targetId;
    AxisAlignedBB renderBB;
    EnergyHelper.IEForgeEnergyWrapper[] wrappers;
    static ArrayList<String> displayList;
    
    public TileEntityTurret() {
        this.dummy = false;
        this.energyStorage = new FluxStorage(16000);
        this.redstoneControlInverted = false;
        this.facing = EnumFacing.NORTH;
        this.targetList = new ArrayList<String>();
        this.whitelist = false;
        this.attackAnimals = false;
        this.attackPlayers = false;
        this.attackNeutrals = false;
        this.tick = 0;
        this.wrappers = EnergyHelper.IEForgeEnergyWrapper.getDefaultWrapperArray(this);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.dummy) {
            return;
        }
        final double range = this.getRange();
        if (this.targetId != null) {
            final AxisAlignedBB validBox = Block.field_185505_j.func_186670_a(this.field_174879_c).func_186662_g(range);
            final List<EntityLivingBase> entities = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, validBox);
            for (final EntityLivingBase entity : entities) {
                if (entity.func_110124_au().equals(this.targetId) && this.isValidTarget(entity, true)) {
                    this.target = entity;
                    break;
                }
            }
            this.targetId = null;
        }
        if (this.target != null) {
            final Vec3d delta = this.getGunToTargetVec(this.target);
            final double dSq = delta.func_189985_c();
            if (dSq > range * range) {
                this.target = null;
            }
            else if (this.field_145850_b.field_72995_K) {
                final float facingYaw = (this.facing == EnumFacing.NORTH) ? 180.0f : ((this.facing == EnumFacing.WEST) ? -90.0f : ((this.facing == EnumFacing.EAST) ? 90.0f : 0.0f));
                final double yaw = MathHelper.func_181159_b(delta.field_72450_a, delta.field_72449_c) * 57.29577951308232 - facingYaw;
                this.rotationPitch = (float)(Math.atan2(Math.sqrt(delta.field_72450_a * delta.field_72450_a + delta.field_72449_c * delta.field_72449_c), delta.field_72448_b) * 57.29577951308232) - 90.0f;
                if (this.rotationYaw == 0.0f) {
                    this.rotationYaw = (float)(yaw * 0.5);
                }
                else {
                    this.rotationYaw = (float)yaw;
                }
            }
        }
        else if (this.field_145850_b.field_72995_K) {
            this.rotationYaw *= 0.75;
            if (Math.abs(this.rotationYaw) < 10.0f) {
                this.rotationYaw = 0.0f;
            }
            this.rotationPitch *= 0.75;
            if (Math.abs(this.rotationPitch) < 10.0f) {
                this.rotationPitch = 0.0f;
            }
        }
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.field_145850_b.func_82737_E() % 64L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x3F)) {
            this.markContainingBlockForUpdate(null);
        }
        final int energy = Config.IEConfig.Machines.turret_consumption;
        if (this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 ^ this.redstoneControlInverted) {
            if (this.energyStorage.extractEnergy(energy, true) == energy) {
                this.energyStorage.extractEnergy(energy, false);
                if (this.target == null || this.target.field_70128_L || this.field_145850_b.func_73045_a(this.target.func_145782_y()) == null || this.target.func_110143_aJ() <= 0.0f || !this.canShootEntity(this.target)) {
                    this.target = this.getTarget();
                    if (this.target != null) {
                        this.func_70296_d();
                        this.markContainingBlockForUpdate(null);
                    }
                }
                if (this.target != null && this.canActivate()) {
                    ++this.tick;
                    final int chargeup = this.getChargeupTicks();
                    if (this.tick == chargeup) {
                        this.activate();
                    }
                    else if (this.tick > chargeup) {
                        if (this.loopActivation()) {
                            this.activate();
                        }
                        else if (this.tick == chargeup + this.getActiveTicks()) {
                            this.tick = 0;
                        }
                    }
                }
                else {
                    this.tick = 0;
                }
            }
        }
        else if (this.target != null) {
            this.target = null;
        }
    }
    
    private boolean canShootEntity(final EntityLivingBase entity) {
        final Vec3d start = this.getGunPosition();
        final Vec3d end = this.getTargetVector(entity);
        if (Utils.rayTraceForFirst(start, end, this.field_145850_b, Collections.singleton(this.func_174877_v().func_177984_a())) != null) {
            return false;
        }
        final AxisAlignedBB potentialCollateralArea = entity.func_174813_aQ().func_111270_a(new AxisAlignedBB(this.field_174879_c.func_177984_a()));
        final List<EntityLivingBase> potentialCollateral = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, potentialCollateralArea);
        for (final EntityLivingBase coll : potentialCollateral) {
            final AxisAlignedBB entityBB = coll.func_174813_aQ().func_186662_g(0.4625);
            if (!this.isValidTarget(coll, false) && entityBB.func_72327_a(start, end) != null) {
                return false;
            }
        }
        return true;
    }
    
    protected Vec3d getTargetVector(final EntityLivingBase e) {
        return new Vec3d(e.field_70165_t, e.field_70163_u + 0.5 * e.func_70047_e(), e.field_70161_v);
    }
    
    protected Vec3d getGunPosition() {
        return new Vec3d(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.375, this.field_174879_c.func_177952_p() + 0.5);
    }
    
    protected Vec3d getGunToTargetVec(final EntityLivingBase target) {
        return this.getGunPosition().func_72444_a(this.getTargetVector(target));
    }
    
    @Nullable
    private EntityLivingBase getTarget() {
        final double range = this.getRange();
        final List<EntityLivingBase> list = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.func_174877_v().func_177958_n() - range, (double)this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p() - range, this.func_174877_v().func_177958_n() + range, (double)(this.func_174877_v().func_177956_o() + 3), this.func_174877_v().func_177952_p() + range));
        if (list.isEmpty()) {
            return null;
        }
        for (final EntityLivingBase entity : list) {
            if (this.isValidTarget(entity, true)) {
                return entity;
            }
        }
        return null;
    }
    
    public boolean isValidTarget(final EntityLivingBase entity, final boolean checkCanShoot) {
        if (entity == null || entity.field_70128_L || entity.func_110143_aJ() <= 0.0f) {
            return false;
        }
        if (this.whitelist ^ this.isListedName(this.targetList, entity.func_70005_c_())) {
            return false;
        }
        if (entity instanceof IEntityOwnable) {
            final Entity entityOwner = ((IEntityOwnable)entity).func_70902_q();
            if (entityOwner != null && (this.whitelist ^ this.isListedName(this.targetList, entityOwner.func_70005_c_()))) {
                return false;
            }
        }
        return (!(entity instanceof EntityAnimal) || this.attackAnimals) && (!(entity instanceof EntityPlayer) || this.attackPlayers) && (entity instanceof EntityPlayer || entity instanceof EntityAnimal || entity.isCreatureType(EnumCreatureType.MONSTER, false) || this.attackNeutrals) && (this.target == null || entity.func_174818_b(this.func_174877_v()) < this.target.func_174818_b(this.func_174877_v()) || !checkCanShoot || this.canShootEntity(entity));
    }
    
    private boolean isListedName(final List<String> list, final String name) {
        for (final String s : list) {
            if (name.equalsIgnoreCase(s)) {
                return true;
            }
        }
        return false;
    }
    
    protected abstract double getRange();
    
    protected abstract boolean canActivate();
    
    protected abstract int getChargeupTicks();
    
    protected abstract int getActiveTicks();
    
    protected abstract boolean loopActivation();
    
    protected abstract void activate();
    
    protected boolean hasOwnerRights(final EntityPlayer player) {
        return player.field_71075_bZ.field_75098_d || this.owner == null || this.owner.isEmpty() || this.owner.equalsIgnoreCase(player.func_70005_c_());
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (message.func_74764_b("add")) {
            this.targetList.add(message.func_74779_i("add"));
        }
        if (message.func_74764_b("remove")) {
            this.targetList.remove(message.func_74762_e("remove"));
        }
        if (message.func_74764_b("whitelist")) {
            this.whitelist = message.func_74767_n("whitelist");
        }
        if (message.func_74764_b("attackAnimals")) {
            this.attackAnimals = message.func_74767_n("attackAnimals");
        }
        if (message.func_74764_b("attackPlayers")) {
            this.attackPlayers = message.func_74767_n("attackPlayers");
        }
        if (message.func_74764_b("attackNeutrals")) {
            this.attackNeutrals = message.func_74767_n("attackNeutrals");
        }
        this.target = null;
        this.func_70296_d();
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.dummy = nbt.func_74767_n("dummy");
        this.redstoneControlInverted = nbt.func_74767_n("redstoneInverted");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.energyStorage.readFromNBT(nbt);
        if (nbt.func_74764_b("owner")) {
            this.owner = nbt.func_74779_i("owner");
        }
        final NBTTagList list = nbt.func_150295_c("targetList", 8);
        this.targetList.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.targetList.add(list.func_150307_f(i));
        }
        this.whitelist = nbt.func_74767_n("whitelist");
        this.attackAnimals = nbt.func_74767_n("attackAnimals");
        this.attackPlayers = nbt.func_74767_n("attackPlayers");
        this.attackNeutrals = nbt.func_74767_n("attackNeutrals");
        this.target = null;
        if (nbt.func_150297_b("target", 8)) {
            this.targetId = UUID.fromString(nbt.func_74779_i("target"));
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74757_a("dummy", this.dummy);
        nbt.func_74757_a("redstoneInverted", this.redstoneControlInverted);
        if (this.facing != null) {
            nbt.func_74768_a("facing", this.facing.ordinal());
        }
        this.energyStorage.writeToNBT(nbt);
        if (this.owner != null) {
            nbt.func_74778_a("owner", this.owner);
        }
        final NBTTagList list = new NBTTagList();
        for (final String s : this.targetList) {
            list.func_74742_a((NBTBase)new NBTTagString(s));
        }
        nbt.func_74782_a("targetList", (NBTBase)list);
        nbt.func_74757_a("whitelist", this.whitelist);
        nbt.func_74757_a("attackAnimals", this.attackAnimals);
        nbt.func_74757_a("attackPlayers", this.attackPlayers);
        nbt.func_74757_a("attackNeutrals", this.attackNeutrals);
        if (this.target != null) {
            nbt.func_74778_a("target", this.target.func_110124_au().toString());
        }
    }
    
    public float[] getBlockBounds() {
        if (!this.dummy) {
            return null;
        }
        switch (this.facing) {
            case NORTH: {
                return new float[] { 0.125f, 0.0625f, 0.125f, 0.875f, 0.875f, 1.0f };
            }
            case SOUTH: {
                return new float[] { 0.125f, 0.0625f, 0.0f, 0.875f, 0.875f, 0.875f };
            }
            case WEST: {
                return new float[] { 0.125f, 0.0625f, 0.125f, 1.0f, 0.875f, 0.875f };
            }
            case EAST: {
                return new float[] { 0.0f, 0.0625f, 0.125f, 0.875f, 0.875f, 0.875f };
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
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177977_b());
            return te instanceof TileEntityTurret && ((TileEntityTurret)te).hammerUseSide(side, player, hitX, hitY, hitZ);
        }
        if (player.func_70093_af()) {
            this.redstoneControlInverted = !this.redstoneControlInverted;
            ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsControl." + (this.redstoneControlInverted ? "invertedOn" : "invertedOff"), new Object[0]));
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
        return true;
    }
    
    public NonNullList<ItemStack> getInventory() {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void doGraphicalUpdates(final int slot) {
    }
    
    public boolean canOpenGui(final EntityPlayer player) {
        if (this.hasOwnerRights(player)) {
            return true;
        }
        ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.notOwner", new Object[] { this.owner }));
        return false;
    }
    
    public boolean canOpenGui() {
        return false;
    }
    
    public int getGuiID() {
        return 13;
    }
    
    public TileEntity getGuiMaster() {
        if (!this.dummy) {
            return this;
        }
        final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177977_b());
        if (te instanceof TileEntityTurret) {
            return te;
        }
        return null;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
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
    
    public boolean canEntityDestroy(final Entity entity) {
        if (this.dummy) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177977_b());
            if (te instanceof TileEntityTurret) {
                return ((TileEntityTurret)te).canEntityDestroy(entity);
            }
        }
        return !(entity instanceof EntityPlayer) || this.hasOwnerRights((EntityPlayer)entity);
    }
    
    public boolean isDummy() {
        return this.dummy;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.field_145850_b.func_175656_a(pos.func_177984_a(), state);
        ((TileEntityTurret)this.field_145850_b.func_175625_s(pos.func_177984_a())).dummy = true;
        ((TileEntityTurret)this.field_145850_b.func_175625_s(pos.func_177984_a())).facing = this.facing;
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        if (this.field_145850_b.func_175625_s(this.dummy ? this.func_174877_v().func_177977_b() : this.func_174877_v().func_177984_a()) instanceof TileEntityTurret) {
            this.field_145850_b.func_175698_g(this.dummy ? this.func_174877_v().func_177977_b() : this.func_174877_v().func_177984_a());
        }
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        TileEntityTurret turret = this;
        if (this.dummy) {
            final TileEntity t = this.field_145850_b.func_175625_s(this.func_174877_v().func_177977_b());
            if (!(t instanceof TileEntityTurret)) {
                return stack;
            }
            turret = (TileEntityTurret)t;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        if (turret.owner != null && (player == null || !player.func_70005_c_().equalsIgnoreCase(turret.owner))) {
            tag.func_74778_a("owner", turret.owner);
        }
        if (turret.targetList.size() != 1 || !this.isListedName(turret.targetList, turret.owner)) {
            final NBTTagList list = new NBTTagList();
            for (final String s : turret.targetList) {
                list.func_74742_a((NBTBase)new NBTTagString(s));
            }
            tag.func_74782_a("targetList", (NBTBase)list);
        }
        if (turret.whitelist) {
            tag.func_74757_a("whitelist", turret.whitelist);
        }
        if (turret.attackAnimals) {
            tag.func_74757_a("attackAnimals", turret.attackAnimals);
        }
        if (!turret.attackPlayers) {
            tag.func_74757_a("attackPlayers", turret.attackPlayers);
        }
        if (turret.attackNeutrals) {
            tag.func_74757_a("attackNeutrals", turret.attackNeutrals);
        }
        if (turret.redstoneControlInverted) {
            tag.func_74757_a("redstoneControlInverted", turret.redstoneControlInverted);
        }
        if (!tag.func_82582_d()) {
            stack.func_77982_d(tag);
        }
        return stack;
    }
    
    public void readOnPlacement(@Nullable final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = stack.func_77978_p();
            if (tag.func_74764_b("owner")) {
                this.owner = tag.func_74779_i("owner");
            }
            else if (placer != null) {
                this.owner = placer.func_70005_c_();
            }
            if (tag.func_74764_b("targetList")) {
                final NBTTagList list = tag.func_150295_c("targetList", 8);
                this.targetList.clear();
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    this.targetList.add(list.func_150307_f(i));
                }
            }
            else if (this.owner != null) {
                this.targetList.add(this.owner);
            }
            if (tag.func_74764_b("whitelist")) {
                this.whitelist = tag.func_74767_n("whitelist");
            }
            if (tag.func_74764_b("attackAnimals")) {
                this.attackAnimals = tag.func_74767_n("attackAnimals");
            }
            if (tag.func_74764_b("attackPlayers")) {
                this.attackPlayers = tag.func_74767_n("attackPlayers");
            }
            if (tag.func_74764_b("attackNeutrals")) {
                this.attackNeutrals = tag.func_74767_n("attackNeutrals");
            }
            if (tag.func_74764_b("redstoneControlInverted")) {
                this.redstoneControlInverted = tag.func_74767_n("redstoneControlInverted");
            }
        }
        else if (placer != null) {
            this.owner = placer.func_70005_c_();
            this.targetList.add(this.owner);
        }
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        if (this.dummy) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177977_b());
            if (te instanceof TileEntityTurret) {
                return ((TileEntityTurret)te).getFluxStorage();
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
    
    public ArrayList<String> compileDisplayList() {
        return TileEntityTurret.displayList;
    }
    
    static {
        TileEntityTurret.displayList = Lists.newArrayList((Object[])new String[] { "base" });
    }
}
