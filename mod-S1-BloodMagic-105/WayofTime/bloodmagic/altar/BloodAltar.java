// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import net.minecraftforge.fluids.capability.FluidTankPropertiesWrapper;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import WayofTime.bloodmagic.block.enums.BloodRuneType;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.block.BlockRedstoneLight;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.api.event.BloodMagicCraftedEvent;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.block.properties.IProperty;
import WayofTime.bloodmagic.block.BlockAltar;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.orb.BloodOrb;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.orb.IBloodOrb;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import com.google.common.base.Enums;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import WayofTime.bloodmagic.api.impl.recipe.RecipeBloodAltar;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class BloodAltar implements IFluidHandler
{
    public boolean isActive;
    protected FluidStack fluidOutput;
    protected FluidStack fluidInput;
    private TileAltar tileAltar;
    private int internalCounter;
    private AltarTier altarTier;
    private AltarUpgrade upgrade;
    private int capacity;
    private FluidStack fluid;
    private int liquidRequired;
    private boolean canBeFilled;
    private int consumptionRate;
    private int drainRate;
    private float consumptionMultiplier;
    private float efficiencyMultiplier;
    private float sacrificeEfficiencyMultiplier;
    private float selfSacrificeEfficiencyMultiplier;
    private float capacityMultiplier;
    private float orbCapacityMultiplier;
    private float dislocationMultiplier;
    private int accelerationUpgrades;
    private boolean isUpgraded;
    private boolean isResultBlock;
    private int bufferCapacity;
    private int progress;
    private int lockdownDuration;
    private int demonBloodDuration;
    private int totalCharge;
    private int chargingRate;
    private int chargingFrequency;
    private int maxCharge;
    private int cooldownAfterCrafting;
    private RecipeBloodAltar recipe;
    private AltarTier currentTierDisplayed;
    
    public BloodAltar(final TileAltar tileAltar) {
        this.fluidOutput = new FluidStack(BlockLifeEssence.getLifeEssence(), 0);
        this.fluidInput = new FluidStack(BlockLifeEssence.getLifeEssence(), 0);
        this.internalCounter = 0;
        this.altarTier = AltarTier.ONE;
        this.capacity = 10000;
        this.fluid = new FluidStack(BlockLifeEssence.getLifeEssence(), 0);
        this.capacityMultiplier = 1.0f;
        this.bufferCapacity = 1000;
        this.totalCharge = 0;
        this.chargingRate = 0;
        this.chargingFrequency = 0;
        this.maxCharge = 0;
        this.cooldownAfterCrafting = 60;
        this.currentTierDisplayed = AltarTier.ONE;
        this.tileAltar = tileAltar;
    }
    
    public void readFromNBT(final NBTTagCompound tagCompound) {
        if (!tagCompound.func_74764_b("Empty")) {
            final FluidStack fluid = FluidStack.loadFluidStackFromNBT(tagCompound);
            if (fluid != null) {
                this.setMainFluid(fluid);
            }
            final FluidStack fluidOut = new FluidStack(BlockLifeEssence.getLifeEssence(), tagCompound.func_74762_e("outputAmount"));
            this.setOutputFluid(fluidOut);
            final FluidStack fluidIn = new FluidStack(BlockLifeEssence.getLifeEssence(), tagCompound.func_74762_e("inputAmount"));
            this.setInputFluid(fluidIn);
        }
        this.internalCounter = tagCompound.func_74762_e("internalCounter");
        this.altarTier = (AltarTier)Enums.getIfPresent((Class)AltarTier.class, tagCompound.func_74779_i("upgradeLevel")).or((Object)AltarTier.ONE);
        this.isActive = tagCompound.func_74767_n("isActive");
        this.liquidRequired = tagCompound.func_74762_e("liquidRequired");
        this.canBeFilled = tagCompound.func_74767_n("fillable");
        this.isUpgraded = tagCompound.func_74767_n("isUpgraded");
        this.consumptionRate = tagCompound.func_74762_e("consumptionRate");
        this.drainRate = tagCompound.func_74762_e("drainRate");
        this.consumptionMultiplier = tagCompound.func_74760_g("consumptionMultiplier");
        this.efficiencyMultiplier = tagCompound.func_74760_g("efficiencyMultiplier");
        this.selfSacrificeEfficiencyMultiplier = tagCompound.func_74760_g("selfSacrificeMultiplier");
        this.sacrificeEfficiencyMultiplier = tagCompound.func_74760_g("sacrificeMultiplier");
        this.capacityMultiplier = tagCompound.func_74760_g("capacityMultiplier");
        this.orbCapacityMultiplier = tagCompound.func_74760_g("orbCapacityMultiplier");
        this.dislocationMultiplier = tagCompound.func_74760_g("dislocationMultiplier");
        this.capacity = tagCompound.func_74762_e("capacity");
        this.bufferCapacity = tagCompound.func_74762_e("bufferCapacity");
        this.progress = tagCompound.func_74762_e("progress");
        this.isResultBlock = tagCompound.func_74767_n("isResultBlock");
        this.lockdownDuration = tagCompound.func_74762_e("lockdownDuration");
        this.accelerationUpgrades = tagCompound.func_74762_e("accelerationUpgrades");
        this.demonBloodDuration = tagCompound.func_74762_e("demonBloodDuration");
        this.cooldownAfterCrafting = tagCompound.func_74762_e("cooldownAfterCrafting");
        this.chargingRate = tagCompound.func_74762_e("chargeRate");
        this.chargingFrequency = tagCompound.func_74762_e("chargeFrequency");
        this.totalCharge = tagCompound.func_74762_e("totalCharge");
        this.maxCharge = tagCompound.func_74762_e("maxCharge");
        this.currentTierDisplayed = (AltarTier)Enums.getIfPresent((Class)AltarTier.class, tagCompound.func_74779_i("currentTierDisplayed")).or((Object)AltarTier.ONE);
    }
    
    public void writeToNBT(final NBTTagCompound tagCompound) {
        if (this.fluid != null) {
            this.fluid.writeToNBT(tagCompound);
        }
        else {
            tagCompound.func_74778_a("Empty", "");
        }
        if (this.fluidOutput != null) {
            tagCompound.func_74768_a("outputAmount", this.fluidOutput.amount);
        }
        if (this.fluidInput != null) {
            tagCompound.func_74768_a("inputAmount", this.fluidInput.amount);
        }
        tagCompound.func_74768_a("internalCounter", this.internalCounter);
        tagCompound.func_74778_a("upgradeLevel", this.altarTier.name());
        tagCompound.func_74757_a("isActive", this.isActive);
        tagCompound.func_74768_a("liquidRequired", this.liquidRequired);
        tagCompound.func_74757_a("fillable", this.canBeFilled);
        tagCompound.func_74757_a("isUpgraded", this.isUpgraded);
        tagCompound.func_74768_a("consumptionRate", this.consumptionRate);
        tagCompound.func_74768_a("drainRate", this.drainRate);
        tagCompound.func_74776_a("consumptionMultiplier", this.consumptionMultiplier);
        tagCompound.func_74776_a("efficiencyMultiplier", this.efficiencyMultiplier);
        tagCompound.func_74776_a("sacrificeMultiplier", this.sacrificeEfficiencyMultiplier);
        tagCompound.func_74776_a("selfSacrificeMultiplier", this.selfSacrificeEfficiencyMultiplier);
        tagCompound.func_74757_a("isResultBlock", this.isResultBlock);
        tagCompound.func_74776_a("capacityMultiplier", this.capacityMultiplier);
        tagCompound.func_74776_a("orbCapacityMultiplier", this.orbCapacityMultiplier);
        tagCompound.func_74776_a("dislocationMultiplier", this.dislocationMultiplier);
        tagCompound.func_74768_a("capacity", this.capacity);
        tagCompound.func_74768_a("progress", this.progress);
        tagCompound.func_74768_a("bufferCapacity", this.bufferCapacity);
        tagCompound.func_74768_a("lockdownDuration", this.lockdownDuration);
        tagCompound.func_74768_a("accelerationUpgrades", this.accelerationUpgrades);
        tagCompound.func_74768_a("demonBloodDuration", this.demonBloodDuration);
        tagCompound.func_74768_a("cooldownAfterCrafting", this.cooldownAfterCrafting);
        tagCompound.func_74768_a("chargeRate", this.chargingRate);
        tagCompound.func_74768_a("chargeFrequency", this.chargingFrequency);
        tagCompound.func_74768_a("totalCharge", this.totalCharge);
        tagCompound.func_74768_a("maxCharge", this.maxCharge);
        tagCompound.func_74778_a("currentTierDisplayed", this.currentTierDisplayed.name());
    }
    
    public void startCycle() {
        if (this.tileAltar.func_145831_w() != null) {
            this.tileAltar.func_145831_w().func_184138_a(this.tileAltar.func_174877_v(), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), 3);
        }
        this.checkTier();
        if ((this.fluid == null || this.fluid.amount <= 0) && this.totalCharge <= 0) {
            return;
        }
        if (!this.isActive) {
            this.progress = 0;
        }
        final ItemStack input = this.tileAltar.func_70301_a(0);
        if (!input.func_190926_b()) {
            final RecipeBloodAltar recipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getBloodAltar(input);
            if (recipe != null) {
                if (recipe.getMinimumTier().ordinal() <= this.altarTier.ordinal()) {
                    this.isActive = true;
                    this.recipe = recipe;
                    this.liquidRequired = recipe.getSyphon();
                    this.consumptionRate = recipe.getConsumeRate();
                    this.drainRate = recipe.getDrainRate();
                    this.canBeFilled = false;
                    return;
                }
            }
            else if (input.func_77973_b() instanceof IBloodOrb) {
                final BloodOrb orb = ((IBloodOrb)input.func_77973_b()).getOrb(input);
                final boolean b = orb != null && this.altarTier.toInt() >= orb.getTier();
                this.canBeFilled = b;
                this.isActive = b;
                return;
            }
        }
        this.isActive = false;
    }
    
    public void update() {
        final World world = this.tileAltar.func_145831_w();
        final BlockPos pos = this.tileAltar.func_174877_v();
        if (world.field_72995_K) {
            return;
        }
        ++this.internalCounter;
        if (this.lockdownDuration > 0) {
            --this.lockdownDuration;
        }
        if (this.internalCounter % 20 == 0) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                final BlockPos newPos = pos.func_177972_a(facing);
                final IBlockState block = world.func_180495_p(newPos);
                block.func_177230_c().onNeighborChange((IBlockAccess)world, newPos, pos);
            }
        }
        if (this.internalCounter % Math.max(20 - this.accelerationUpgrades, 1) == 0) {
            final int syphonMax = (int)(20.0f * this.dislocationMultiplier);
            int fluidInputted = Math.min(syphonMax, -this.fluid.amount + this.capacity);
            fluidInputted = Math.min(this.fluidInput.amount, fluidInputted);
            final FluidStack fluid = this.fluid;
            fluid.amount += fluidInputted;
            final FluidStack fluidInput = this.fluidInput;
            fluidInput.amount -= fluidInputted;
            int fluidOutputted = Math.min(syphonMax, this.bufferCapacity - this.fluidOutput.amount);
            fluidOutputted = Math.min(this.fluid.amount, fluidOutputted);
            final FluidStack fluidOutput = this.fluidOutput;
            fluidOutput.amount += fluidOutputted;
            final FluidStack fluid2 = this.fluid;
            fluid2.amount -= fluidOutputted;
            this.tileAltar.func_145831_w().func_184138_a(this.tileAltar.func_174877_v(), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), 3);
        }
        if (this.internalCounter % this.getChargingFrequency() == 0 && !this.isActive) {
            int chargeInputted = Math.min(this.chargingRate, this.fluid.amount);
            chargeInputted = Math.min(chargeInputted, this.maxCharge - this.totalCharge);
            this.totalCharge += chargeInputted;
            final FluidStack fluid3 = this.fluid;
            fluid3.amount -= chargeInputted;
            this.tileAltar.func_145831_w().func_184138_a(this.tileAltar.func_174877_v(), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), 3);
        }
        if (this.internalCounter % 100 == 0 && (this.isActive || this.cooldownAfterCrafting <= 0)) {
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_177229_b((IProperty)BlockAltar.POWERED)) {
                world.func_180501_a(pos, state.func_177231_a((IProperty)BlockAltar.POWERED), 3);
                world.func_175685_c(pos, RegistrarBloodMagicBlocks.ALTAR, false);
            }
            this.startCycle();
        }
        this.updateAltar();
    }
    
    private void updateAltar() {
        if (!this.isActive) {
            if (this.cooldownAfterCrafting > 0) {
                --this.cooldownAfterCrafting;
            }
            return;
        }
        if (!this.canBeFilled && this.recipe == null) {
            this.startCycle();
            return;
        }
        final ItemStack input = this.tileAltar.func_70301_a(0);
        if (input.func_190926_b()) {
            return;
        }
        final World world = this.tileAltar.func_145831_w();
        final BlockPos pos = this.tileAltar.func_174877_v();
        if (world.field_72995_K) {
            return;
        }
        if (!this.canBeFilled) {
            boolean hasOperated = false;
            final int stackSize = input.func_190916_E();
            if (this.totalCharge > 0) {
                final int chargeDrained = Math.min(this.liquidRequired * stackSize - this.progress, this.totalCharge);
                this.totalCharge -= chargeDrained;
                this.progress += chargeDrained;
                hasOperated = true;
            }
            if (this.fluid != null && this.fluid.amount >= 1) {
                int liquidDrained = Math.min((int)(this.consumptionRate * (1.0f + this.consumptionMultiplier)), this.fluid.amount);
                if (liquidDrained > this.liquidRequired * stackSize - this.progress) {
                    liquidDrained = this.liquidRequired * stackSize - this.progress;
                }
                this.fluid.amount -= liquidDrained;
                this.progress += liquidDrained;
                hasOperated = true;
                if (this.internalCounter % 4 == 0 && world instanceof WorldServer) {
                    final WorldServer server = (WorldServer)world;
                    server.func_175739_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5, 1, 0.2, 0.0, 0.2, 0.0, new int[0]);
                }
            }
            else if (!hasOperated && this.progress > 0) {
                this.progress = Math.max(0, this.progress - (int)(this.efficiencyMultiplier * this.drainRate));
                if (this.internalCounter % 2 == 0 && world instanceof WorldServer) {
                    final WorldServer server2 = (WorldServer)world;
                    server2.func_175739_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5, 1, 0.1, 0.0, 0.1, 0.0, new int[0]);
                }
            }
            if (hasOperated && this.progress >= this.liquidRequired * stackSize) {
                final ItemStack result = ItemHandlerHelper.copyStackWithSize(this.recipe.getOutput(), stackSize);
                final BloodMagicCraftedEvent.Altar event = new BloodMagicCraftedEvent.Altar(result, input.func_77946_l());
                MinecraftForge.EVENT_BUS.post((Event)event);
                this.tileAltar.func_70299_a(0, event.getOutput());
                this.progress = 0;
                if (world instanceof WorldServer) {
                    final WorldServer server3 = (WorldServer)world;
                    server3.func_175739_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5, 40, 0.3, 0.0, 0.3, 0.0, new int[0]);
                }
                if (world.func_180495_p(pos.func_177977_b()).func_177230_c() instanceof BlockRedstoneLight) {
                    world.func_180501_a(pos, world.func_180495_p(pos).func_177231_a((IProperty)BlockAltar.POWERED), 3);
                    world.func_175685_c(pos, RegistrarBloodMagicBlocks.ALTAR, false);
                }
                this.cooldownAfterCrafting = 30;
                this.isActive = false;
            }
        }
        else {
            final ItemStack contained = this.tileAltar.func_70301_a(0);
            if (contained.func_190926_b() || !(contained.func_77973_b() instanceof IBloodOrb) || !(contained.func_77973_b() instanceof IBindable)) {
                return;
            }
            final BloodOrb orb = ((IBloodOrb)contained.func_77973_b()).getOrb(contained);
            final Binding binding = ((IBindable)contained.func_77973_b()).getBinding(contained);
            if (binding == null || orb == null) {
                return;
            }
            if (this.fluid != null && this.fluid.amount >= 1) {
                final int liquidDrained2 = Math.min((int)(orb.getFillRate() * (1.0f + this.consumptionMultiplier)), this.fluid.amount);
                final int drain = NetworkHelper.getSoulNetwork(binding).add(SoulTicket.block(world, pos, liquidDrained2), (int)(orb.getCapacity() * this.orbCapacityMultiplier));
                this.fluid.amount -= drain;
                if (drain > 0 && this.internalCounter % 4 == 0 && world instanceof WorldServer) {
                    final WorldServer server4 = (WorldServer)world;
                    server4.func_175739_a(EnumParticleTypes.SPELL_WITCH, pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5, 1, 0.0, 0.0, 0.0, 0.001, new int[0]);
                }
            }
        }
        this.tileAltar.func_145831_w().func_184138_a(this.tileAltar.func_174877_v(), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), 3);
    }
    
    public void checkTier() {
        final AltarTier tier = AltarUtil.getTier(this.tileAltar.func_145831_w(), this.tileAltar.func_174877_v());
        this.altarTier = tier;
        this.upgrade = AltarUtil.getUpgrades(this.tileAltar.func_145831_w(), this.tileAltar.func_174877_v(), tier);
        if (tier.equals(this.currentTierDisplayed)) {
            this.currentTierDisplayed = AltarTier.ONE;
        }
        if (tier.equals(AltarTier.ONE)) {
            this.upgrade = null;
            this.isUpgraded = false;
            this.consumptionMultiplier = 0.0f;
            this.efficiencyMultiplier = 1.0f;
            this.sacrificeEfficiencyMultiplier = 0.0f;
            this.selfSacrificeEfficiencyMultiplier = 0.0f;
            this.capacityMultiplier = 1.0f;
            this.orbCapacityMultiplier = 1.0f;
            this.dislocationMultiplier = 1.0f;
            this.accelerationUpgrades = 0;
            this.chargingFrequency = 20;
            this.chargingRate = 0;
            this.maxCharge = 0;
            this.totalCharge = 0;
            return;
        }
        if (!tier.equals(AltarTier.ONE)) {
            this.isUpgraded = true;
            this.accelerationUpgrades = this.upgrade.getLevel(BloodRuneType.ACCELERATION);
            this.consumptionMultiplier = (float)(0.2 * this.upgrade.getLevel(BloodRuneType.SPEED));
            this.efficiencyMultiplier = (float)Math.pow(0.85, this.upgrade.getLevel(BloodRuneType.EFFICIENCY));
            this.sacrificeEfficiencyMultiplier = (float)(0.1 * this.upgrade.getLevel(BloodRuneType.SACRIFICE));
            this.selfSacrificeEfficiencyMultiplier = (float)(0.1 * this.upgrade.getLevel(BloodRuneType.SELF_SACRIFICE));
            this.capacityMultiplier = (float)(1.0 * Math.pow(1.1, this.upgrade.getLevel(BloodRuneType.AUGMENTED_CAPACITY)) + 0.2 * this.upgrade.getLevel(BloodRuneType.CAPACITY));
            this.dislocationMultiplier = (float)Math.pow(1.2, this.upgrade.getLevel(BloodRuneType.DISPLACEMENT));
            this.orbCapacityMultiplier = (float)(1.0 + 0.02 * this.upgrade.getLevel(BloodRuneType.ORB));
            this.chargingFrequency = Math.max(20 - this.accelerationUpgrades, 1);
            this.chargingRate = (int)(10 * this.upgrade.getLevel(BloodRuneType.CHARGING) * (1.0f + this.consumptionMultiplier / 2.0f));
            this.maxCharge = (int)(1000.0 * Math.max(0.5 * this.capacityMultiplier, 1.0) * this.upgrade.getLevel(BloodRuneType.CHARGING));
        }
        this.capacity = (int)(10000.0f * this.capacityMultiplier);
        this.bufferCapacity = (int)(1000.0f * this.capacityMultiplier);
        if (this.fluid.amount > this.capacity) {
            this.fluid.amount = this.capacity;
        }
        if (this.fluidOutput.amount > this.bufferCapacity) {
            this.fluidOutput.amount = this.bufferCapacity;
        }
        if (this.fluidInput.amount > this.bufferCapacity) {
            this.fluidInput.amount = this.bufferCapacity;
        }
        if (this.totalCharge > this.maxCharge) {
            this.totalCharge = this.maxCharge;
        }
        this.tileAltar.func_145831_w().func_184138_a(this.tileAltar.func_174877_v(), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), this.tileAltar.func_145831_w().func_180495_p(this.tileAltar.func_174877_v()), 3);
    }
    
    public int fillMainTank(final int amount) {
        final int filledAmount = Math.min(this.capacity - this.fluid.amount, amount);
        final FluidStack fluid = this.fluid;
        fluid.amount += filledAmount;
        return filledAmount;
    }
    
    public void sacrificialDaggerCall(final int amount, final boolean isSacrifice) {
        if (this.lockdownDuration > 0) {
            final int amt = (int)Math.min((float)(this.bufferCapacity - this.fluidInput.amount), (isSacrifice ? (1.0f + this.sacrificeEfficiencyMultiplier) : (1.0f + this.selfSacrificeEfficiencyMultiplier)) * amount);
            final FluidStack fluidInput = this.fluidInput;
            fluidInput.amount += amt;
        }
        else {
            final FluidStack fluid = this.fluid;
            fluid.amount += (int)Math.min((float)(this.capacity - this.fluid.amount), (isSacrifice ? (1.0f + this.sacrificeEfficiencyMultiplier) : (1.0f + this.selfSacrificeEfficiencyMultiplier)) * amount);
        }
    }
    
    public void setMainFluid(final FluidStack fluid) {
        this.fluid = fluid;
    }
    
    public void setOutputFluid(final FluidStack fluid) {
        this.fluidOutput = fluid;
    }
    
    public void setInputFluid(final FluidStack fluid) {
        this.fluidInput = fluid;
    }
    
    public AltarUpgrade getUpgrade() {
        return this.upgrade;
    }
    
    public void setUpgrade(final AltarUpgrade upgrade) {
        this.upgrade = upgrade;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public FluidStack getFluid() {
        return this.fluid;
    }
    
    public int getFluidAmount() {
        return this.fluid.amount;
    }
    
    public int getCurrentBlood() {
        return this.getFluidAmount();
    }
    
    public AltarTier getTier() {
        return this.altarTier;
    }
    
    public void setTier(final AltarTier tier) {
        this.altarTier = tier;
    }
    
    public int getProgress() {
        return this.progress;
    }
    
    public float getSacrificeMultiplier() {
        return this.sacrificeEfficiencyMultiplier;
    }
    
    public float getSelfSacrificeMultiplier() {
        return this.selfSacrificeEfficiencyMultiplier;
    }
    
    public float getOrbMultiplier() {
        return this.orbCapacityMultiplier;
    }
    
    public float getDislocationMultiplier() {
        return this.dislocationMultiplier;
    }
    
    public float getConsumptionMultiplier() {
        return this.consumptionMultiplier;
    }
    
    public float getConsumptionRate() {
        return (float)this.consumptionRate;
    }
    
    public int getLiquidRequired() {
        return this.liquidRequired;
    }
    
    public int getBufferCapacity() {
        return this.bufferCapacity;
    }
    
    public boolean setCurrentTierDisplayed(final AltarTier altarTier) {
        if (this.currentTierDisplayed == altarTier) {
            return false;
        }
        this.currentTierDisplayed = altarTier;
        return true;
    }
    
    public void addToDemonBloodDuration(final int dur) {
        this.demonBloodDuration += dur;
    }
    
    public boolean hasDemonBlood() {
        return this.demonBloodDuration > 0;
    }
    
    public void decrementDemonBlood() {
        this.demonBloodDuration = Math.max(0, this.demonBloodDuration - 1);
    }
    
    public void setActive() {
        if (this.tileAltar.func_70301_a(0).func_190926_b()) {
            this.isActive = false;
        }
    }
    
    public boolean isActive() {
        return this.isActive;
    }
    
    public void requestPauseAfterCrafting(final int amount) {
        if (this.isActive) {
            this.cooldownAfterCrafting = amount;
        }
    }
    
    public int getChargingRate() {
        return this.chargingRate;
    }
    
    public int getTotalCharge() {
        return this.totalCharge;
    }
    
    public int getChargingFrequency() {
        return (this.chargingFrequency == 0) ? 1 : this.chargingFrequency;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (resource == null || resource.getFluid() != BlockLifeEssence.getLifeEssence()) {
            return 0;
        }
        if (!doFill) {
            if (this.fluidInput == null) {
                return Math.min(this.bufferCapacity, resource.amount);
            }
            if (!this.fluidInput.isFluidEqual(resource)) {
                return 0;
            }
            return Math.min(this.bufferCapacity - this.fluidInput.amount, resource.amount);
        }
        else {
            if (this.fluidInput == null) {
                this.fluidInput = new FluidStack(resource, Math.min(this.bufferCapacity, resource.amount));
                return this.fluidInput.amount;
            }
            if (!this.fluidInput.isFluidEqual(resource)) {
                return 0;
            }
            int filled = this.bufferCapacity - this.fluidInput.amount;
            if (resource.amount < filled) {
                final FluidStack fluidInput = this.fluidInput;
                fluidInput.amount += resource.amount;
                filled = resource.amount;
            }
            else {
                this.fluidInput.amount = this.bufferCapacity;
            }
            return filled;
        }
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        if (resource == null || !resource.isFluidEqual(this.fluidOutput)) {
            return null;
        }
        return this.drain(resource.amount, doDrain);
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        if (this.fluidOutput == null) {
            return null;
        }
        int drained = maxDrain;
        if (this.fluidOutput.amount < drained) {
            drained = this.fluidOutput.amount;
        }
        final FluidStack stack = new FluidStack(this.fluidOutput, drained);
        if (doDrain) {
            final FluidStack fluidOutput = this.fluidOutput;
            fluidOutput.amount -= drained;
        }
        return stack;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankPropertiesWrapper(new FluidTank(this.fluid, this.capacity)) };
    }
    
    public AltarTier getCurrentTierDisplayed() {
        return this.currentTierDisplayed;
    }
}
