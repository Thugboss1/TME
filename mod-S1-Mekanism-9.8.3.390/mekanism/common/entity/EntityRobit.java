// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.DamageSource;
import java.util.UUID;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import mekanism.common.MekanismItems;
import mekanism.common.item.ItemConfigurator;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.crafting.FurnaceRecipes;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.init.SoundEvents;
import mekanism.common.item.ItemRobit;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntityFurnace;
import mekanism.common.config.MekanismConfig;
import net.minecraft.init.Items;
import mekanism.common.integration.ic2.IC2Integration;
import ic2.api.item.ElectricItem;
import ic2.api.item.IElectricItem;
import mekanism.common.integration.redstoneflux.RFIntegration;
import cofh.redstoneflux.api.IEnergyContainerItem;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import mekanism.common.integration.tesla.TeslaIntegration;
import net.darkhax.tesla.api.ITeslaProducer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.util.MekanismUtils;
import mekanism.api.energy.EnergizedItemManager;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.TileEntityChargepad;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.Entity;
import java.math.RoundingMode;
import java.math.BigDecimal;
import net.minecraft.entity.SharedMonsterAttributes;
import javax.annotation.Nonnull;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.entity.ai.RobitAIFollow;
import net.minecraft.entity.ai.EntityAIBase;
import mekanism.common.entity.ai.RobitAIPickup;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.api.Coord4D;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.fml.common.Optional;
import micdoodle8.mods.galacticraft.api.entity.IEntityBreathable;
import mekanism.common.base.ISustainedInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.EntityCreature;

@Optional.Interface(iface = "micdoodle8.mods.galacticraft.api.entity.IEntityBreathable", modid = "Galacticraft API")
public class EntityRobit extends EntityCreature implements IInventory, ISustainedInventory, IEntityBreathable
{
    private static final DataParameter<Float> ELECTRICITY;
    private static final DataParameter<String> OWNER_UUID;
    private static final DataParameter<String> OWNER_NAME;
    private static final DataParameter<Boolean> FOLLOW;
    private static final DataParameter<Boolean> DROP_PICKUP;
    public double MAX_ELECTRICITY;
    public Coord4D homeLocation;
    public NonNullList<ItemStack> inventory;
    public int furnaceBurnTime;
    public int currentItemBurnTime;
    public int furnaceCookTime;
    public boolean texTick;
    
    public EntityRobit(final World world) {
        super(world);
        this.MAX_ELECTRICITY = 100000.0;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(31, (Object)ItemStack.field_190927_a);
        this.furnaceBurnTime = 0;
        this.currentItemBurnTime = 0;
        this.furnaceCookTime = 0;
        this.func_70105_a(0.5f, 0.5f);
        this.getNavigator().func_179693_d(false);
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new RobitAIPickup(this, 1.0f));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new RobitAIFollow(this, 1.0f, 4.0f, 2.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.func_174805_g(true);
    }
    
    public EntityRobit(final World world, final double x, final double y, final double z) {
        this(world);
        this.func_70107_b(x, y, z);
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
    }
    
    @Nonnull
    public PathNavigateGround getNavigator() {
        return (PathNavigateGround)this.field_70699_by;
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(1.0);
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityRobit.ELECTRICITY, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityRobit.OWNER_UUID, (Object)"");
        this.field_70180_af.func_187214_a((DataParameter)EntityRobit.OWNER_NAME, (Object)"");
        this.field_70180_af.func_187214_a((DataParameter)EntityRobit.FOLLOW, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityRobit.DROP_PICKUP, (Object)false);
    }
    
    public double getRoundedTravelEnergy() {
        return new BigDecimal(this.func_70011_f(this.field_70169_q, this.field_70167_r, this.field_70166_s) * 1.5).setScale(2, RoundingMode.HALF_EVEN).doubleValue();
    }
    
    public void func_70030_z() {
        if (!this.field_70170_p.field_72995_K && this.getFollowing() && this.getOwner() != null && this.func_70068_e((Entity)this.getOwner()) > 4.0 && !this.getNavigator().func_75500_f() && this.getEnergy() > 0.0) {
            this.setEnergy(this.getEnergy() - this.getRoundedTravelEnergy());
        }
        super.func_70030_z();
        if (!this.field_70170_p.field_72995_K) {
            if (this.getDropPickup()) {
                this.collectItems();
            }
            if (this.homeLocation == null) {
                this.func_70106_y();
                return;
            }
            if (this.field_70173_aa % 20 == 0) {
                final World serverWorld = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(this.homeLocation.dimensionId);
                if (this.homeLocation.exists(serverWorld) && !(this.homeLocation.getTileEntity((IBlockAccess)serverWorld) instanceof TileEntityChargepad)) {
                    this.drop();
                    this.func_70106_y();
                }
            }
            if (this.getEnergy() == 0.0 && !this.isOnChargepad()) {
                this.goHome();
            }
            final ItemStack stack = (ItemStack)this.inventory.get(27);
            if (!stack.func_190926_b() && this.getEnergy() < this.MAX_ELECTRICITY) {
                if (stack.func_77973_b() instanceof IEnergizedItem) {
                    this.setEnergy(this.getEnergy() + EnergizedItemManager.discharge(stack, this.MAX_ELECTRICITY - this.getEnergy()));
                }
                else if (MekanismUtils.useTesla() && stack.hasCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null)) {
                    final ITeslaProducer producer = (ITeslaProducer)stack.getCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null);
                    final long needed = TeslaIntegration.toTesla(this.MAX_ELECTRICITY - this.getEnergy());
                    this.setEnergy(this.getEnergy() + TeslaIntegration.fromTesla(producer.takePower(needed, false)));
                }
                else if (MekanismUtils.useForge() && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                    final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                    if (storage.canExtract()) {
                        final int needed2 = ForgeEnergyIntegration.toForge(this.MAX_ELECTRICITY - this.getEnergy());
                        this.setEnergy(this.getEnergy() + ForgeEnergyIntegration.fromForge(storage.extractEnergy(needed2, false)));
                    }
                }
                else if (MekanismUtils.useRF() && stack.func_77973_b() instanceof IEnergyContainerItem) {
                    final IEnergyContainerItem item = (IEnergyContainerItem)stack.func_77973_b();
                    final int needed2 = RFIntegration.toRF(this.MAX_ELECTRICITY - this.getEnergy());
                    this.setEnergy(this.getEnergy() + RFIntegration.fromRF(item.extractEnergy(stack, needed2, false)));
                }
                else if (MekanismUtils.useIC2() && stack.func_77973_b() instanceof IElectricItem) {
                    final IElectricItem item2 = (IElectricItem)stack.func_77973_b();
                    if (item2.canProvideEnergy(stack)) {
                        final double gain = IC2Integration.fromEU(ElectricItem.manager.discharge(stack, IC2Integration.toEU(this.MAX_ELECTRICITY - this.getEnergy()), 4, true, true, false));
                        this.setEnergy(this.getEnergy() + gain);
                    }
                }
                else if (stack.func_77973_b() == Items.field_151137_ax && this.getEnergy() + MekanismConfig.current().general.ENERGY_PER_REDSTONE.val() <= this.MAX_ELECTRICITY) {
                    this.setEnergy(this.getEnergy() + MekanismConfig.current().general.ENERGY_PER_REDSTONE.val());
                    stack.func_190918_g(1);
                }
            }
            if (this.furnaceBurnTime > 0) {
                --this.furnaceBurnTime;
            }
            if (!this.field_70170_p.field_72995_K) {
                if (this.furnaceBurnTime == 0 && this.canSmelt()) {
                    final int func_145952_a = TileEntityFurnace.func_145952_a((ItemStack)this.inventory.get(29));
                    this.furnaceBurnTime = func_145952_a;
                    this.currentItemBurnTime = func_145952_a;
                    if (this.furnaceBurnTime > 0 && !((ItemStack)this.inventory.get(29)).func_190926_b()) {
                        ((ItemStack)this.inventory.get(29)).func_190918_g(1);
                        if (((ItemStack)this.inventory.get(29)).func_190916_E() == 0) {
                            this.inventory.set(29, (Object)((ItemStack)this.inventory.get(29)).func_77973_b().getContainerItem((ItemStack)this.inventory.get(29)));
                        }
                    }
                }
                if (this.furnaceBurnTime > 0 && this.canSmelt()) {
                    ++this.furnaceCookTime;
                    if (this.furnaceCookTime == 200) {
                        this.furnaceCookTime = 0;
                        this.smeltItem();
                    }
                }
                else {
                    this.furnaceCookTime = 0;
                }
            }
        }
    }
    
    private void collectItems() {
        final List<EntityItem> items = this.field_70170_p.func_72872_a((Class)EntityItem.class, this.func_174813_aQ().func_72314_b(1.5, 1.5, 1.5));
        if (!items.isEmpty()) {
            for (final EntityItem item : items) {
                if (!item.func_174874_s() && !(item.func_92059_d().func_77973_b() instanceof ItemRobit)) {
                    if (item.field_70128_L) {
                        continue;
                    }
                    for (int i = 0; i < 27; ++i) {
                        final ItemStack itemStack = (ItemStack)this.inventory.get(i);
                        if (itemStack.func_190926_b()) {
                            this.inventory.set(i, (Object)item.func_92059_d());
                            this.func_71001_a((Entity)item, item.func_92059_d().func_190916_E());
                            item.func_70106_y();
                            this.func_184185_a(SoundEvents.field_187638_cR, 1.0f, ((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                            break;
                        }
                        if (ItemHandlerHelper.canItemStacksStack(itemStack, item.func_92059_d()) && itemStack.func_190916_E() < itemStack.func_77976_d()) {
                            final int needed = itemStack.func_77976_d() - itemStack.func_190916_E();
                            final int toAdd = Math.min(needed, item.func_92059_d().func_190916_E());
                            itemStack.func_190917_f(toAdd);
                            item.func_92059_d().func_190918_g(toAdd);
                            this.func_71001_a((Entity)item, toAdd);
                            if (item.func_92059_d().func_190916_E() == 0) {
                                item.func_70106_y();
                            }
                            this.func_184185_a(SoundEvents.field_187638_cR, 1.0f, ((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                            break;
                        }
                    }
                }
            }
        }
    }
    
    public void goHome() {
        this.setFollowing(false);
        if (this.field_70170_p.field_73011_w.getDimension() != this.homeLocation.dimensionId) {
            this.changeDimension(this.homeLocation.dimensionId, (world1, entity, yaw) -> entity.func_70012_b(this.homeLocation.x + 0.5, this.homeLocation.y + 0.3, this.homeLocation.z + 0.5, yaw, this.field_70125_A));
        }
        else {
            this.func_70634_a(this.homeLocation.x + 0.5, this.homeLocation.y + 0.3, this.homeLocation.z + 0.5);
        }
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
    }
    
    private boolean canSmelt() {
        final ItemStack input = (ItemStack)this.inventory.get(28);
        if (input.func_190926_b()) {
            return false;
        }
        final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(input);
        if (result.func_190926_b()) {
            return false;
        }
        final ItemStack currentOutput = (ItemStack)this.inventory.get(30);
        if (currentOutput.func_190926_b()) {
            return true;
        }
        if (!ItemHandlerHelper.canItemStacksStack(currentOutput, result)) {
            return false;
        }
        final int newAmount = currentOutput.func_190916_E() + result.func_190916_E();
        return newAmount <= this.func_70297_j_() && newAmount <= result.func_77976_d();
    }
    
    public void smeltItem() {
        if (this.canSmelt()) {
            final ItemStack input = (ItemStack)this.inventory.get(28);
            final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(input);
            final ItemStack currentOutput = (ItemStack)this.inventory.get(30);
            if (currentOutput.func_190926_b()) {
                this.inventory.set(30, (Object)result.func_77946_l());
            }
            else if (ItemHandlerHelper.canItemStacksStack(currentOutput, result)) {
                currentOutput.func_190917_f(result.func_190916_E());
            }
            input.func_190918_g(1);
        }
    }
    
    public boolean isOnChargepad() {
        final BlockPos pos = new BlockPos((Entity)this);
        return this.field_70170_p.func_175625_s(pos) instanceof TileEntityChargepad;
    }
    
    @Nonnull
    public EnumActionResult func_184199_a(final EntityPlayer entityplayer, final Vec3d vec, final EnumHand hand) {
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (!entityplayer.func_70093_af()) {
            MekanismUtils.openEntityGui(entityplayer, (Entity)this, 21);
            return EnumActionResult.SUCCESS;
        }
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemConfigurator) {
            if (!this.field_70170_p.field_72995_K) {
                this.drop();
            }
            this.func_70106_y();
            entityplayer.func_184609_a(hand);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public void drop() {
        final EntityItem entityItem = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u + 0.3, this.field_70161_v, new ItemStack((Item)MekanismItems.Robit));
        final ItemRobit item = (ItemRobit)entityItem.func_92059_d().func_77973_b();
        item.setEnergy(entityItem.func_92059_d(), this.getEnergy());
        item.setInventory(this.getInventory(new Object[0]), entityItem.func_92059_d());
        item.setName(entityItem.func_92059_d(), this.func_70005_c_());
        final float k = 0.05f;
        entityItem.field_70159_w = 0.0;
        entityItem.field_70181_x = this.field_70146_Z.nextGaussian() * k + 0.20000000298023224;
        entityItem.field_70179_y = 0.0;
        this.field_70170_p.func_72838_d((Entity)entityItem);
    }
    
    public void func_70014_b(final NBTTagCompound nbtTags) {
        super.func_70014_b(nbtTags);
        nbtTags.func_74780_a("electricityStored", this.getEnergy());
        nbtTags.func_74778_a("name", this.func_70005_c_());
        if (this.getOwnerUUID() != null) {
            nbtTags.func_74778_a("ownerUUID", this.getOwnerUUID().toString());
        }
        nbtTags.func_74757_a("follow", this.getFollowing());
        nbtTags.func_74757_a("dropPickup", this.getDropPickup());
        if (this.homeLocation != null) {
            this.homeLocation.write(nbtTags);
        }
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < this.inventory.size(); ++slotCount) {
            if (!((ItemStack)this.inventory.get(slotCount)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                ((ItemStack)this.inventory.get(slotCount)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        nbtTags.func_74782_a("Items", (NBTBase)tagList);
    }
    
    public void func_70037_a(final NBTTagCompound nbtTags) {
        super.func_70037_a(nbtTags);
        this.setEnergy(nbtTags.func_74769_h("electricityStored"));
        this.func_96094_a(nbtTags.func_74779_i("name"));
        if (nbtTags.func_74764_b("ownerUUID")) {
            this.setOwnerUUID(UUID.fromString(nbtTags.func_74779_i("ownerUUID")));
        }
        this.setFollowing(nbtTags.func_74767_n("follow"));
        this.setDropPickup(nbtTags.func_74767_n("dropPickup"));
        this.homeLocation = Coord4D.read(nbtTags);
        final NBTTagList tagList = nbtTags.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < this.inventory.size()) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
    }
    
    protected void func_70665_d(@Nonnull final DamageSource damageSource, float amount) {
        amount = ForgeHooks.onLivingHurt((EntityLivingBase)this, damageSource, amount);
        if (amount <= 0.0f) {
            return;
        }
        amount = this.func_70655_b(damageSource, amount);
        amount = this.func_70672_c(damageSource, amount);
        final float j = this.func_110143_aJ();
        this.setEnergy(Math.max(0.0, this.getEnergy() - amount * 1000.0f));
        this.func_110142_aN().func_94547_a(damageSource, j, amount);
    }
    
    protected void func_70609_aI() {
    }
    
    public void setHome(final Coord4D home) {
        this.homeLocation = home;
    }
    
    public boolean func_70104_M() {
        return this.getEnergy() > 0.0;
    }
    
    public double getEnergy() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityRobit.ELECTRICITY);
    }
    
    public void setEnergy(final double energy) {
        this.field_70180_af.func_187227_b((DataParameter)EntityRobit.ELECTRICITY, (Object)(float)Math.max(Math.min(energy, this.MAX_ELECTRICITY), 0.0));
    }
    
    public EntityPlayer getOwner() {
        return this.field_70170_p.func_152378_a(this.getOwnerUUID());
    }
    
    public String getOwnerName() {
        return (String)this.field_70180_af.func_187225_a((DataParameter)EntityRobit.OWNER_NAME);
    }
    
    public UUID getOwnerUUID() {
        return UUID.fromString((String)this.field_70180_af.func_187225_a((DataParameter)EntityRobit.OWNER_UUID));
    }
    
    public void setOwnerUUID(final UUID uuid) {
        this.field_70180_af.func_187227_b((DataParameter)EntityRobit.OWNER_UUID, (Object)uuid.toString());
        this.field_70180_af.func_187227_b((DataParameter)EntityRobit.OWNER_NAME, (Object)MekanismUtils.getLastKnownUsername(uuid));
    }
    
    public boolean getFollowing() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityRobit.FOLLOW);
    }
    
    public void setFollowing(final boolean follow) {
        this.field_70180_af.func_187227_b((DataParameter)EntityRobit.FOLLOW, (Object)follow);
    }
    
    public boolean getDropPickup() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityRobit.DROP_PICKUP);
    }
    
    public void setDropPickup(final boolean pickup) {
        this.field_70180_af.func_187227_b((DataParameter)EntityRobit.DROP_PICKUP, (Object)pickup);
    }
    
    public int func_70302_i_() {
        return this.inventory.size();
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slotID) {
        return (ItemStack)this.inventory.get(slotID);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slotID, final int amount) {
        return ItemStackHelper.func_188382_a((List)this.inventory, slotID, amount);
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slotID) {
        return ItemStackHelper.func_188383_a((List)this.inventory, slotID);
    }
    
    public void func_70299_a(final int slotID, @Nonnull final ItemStack itemstack) {
        this.inventory.set(slotID, (Object)itemstack);
        if (!itemstack.func_190926_b() && itemstack.func_190916_E() > this.func_70297_j_()) {
            itemstack.func_190920_e(this.func_70297_j_());
        }
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        return true;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (nbtTags == null || nbtTags.func_74745_c() == 0) {
            return;
        }
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int slots = 0; slots < nbtTags.func_74745_c(); ++slots) {
            final NBTTagCompound tagCompound = nbtTags.func_150305_b(slots);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < this.inventory.size()) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
    }
    
    public NBTTagList getInventory(final Object... data) {
        final NBTTagList tagList = new NBTTagList();
        for (int slots = 0; slots < this.inventory.size(); ++slots) {
            if (!((ItemStack)this.inventory.get(slots)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slots);
                ((ItemStack)this.inventory.get(slots)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        return tagList;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.inventory) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean canBreath() {
        return true;
    }
    
    static {
        ELECTRICITY = EntityDataManager.func_187226_a((Class)EntityRobit.class, DataSerializers.field_187193_c);
        OWNER_UUID = EntityDataManager.func_187226_a((Class)EntityRobit.class, DataSerializers.field_187194_d);
        OWNER_NAME = EntityDataManager.func_187226_a((Class)EntityRobit.class, DataSerializers.field_187194_d);
        FOLLOW = EntityDataManager.func_187226_a((Class)EntityRobit.class, DataSerializers.field_187198_h);
        DROP_PICKUP = EntityDataManager.func_187226_a((Class)EntityRobit.class, DataSerializers.field_187198_h);
    }
}
