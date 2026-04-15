// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerDiffuser;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiDiffuser;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.potion.Potion;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.core.util.helpers.FluidHelper;
import cofh.thermalexpansion.util.managers.device.DiffuserManager;
import net.minecraft.potion.PotionEffect;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import java.util.Collection;
import net.minecraft.potion.PotionUtils;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.util.ITickable;

public class TileDiffuser extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    public static int radiusPotion;
    public static int radiusSplash;
    public static int radiusLingering;
    private static final int TIME_CONSTANT = 60;
    private static final int BOOST_TIME = 15;
    private static final int FLUID_AMOUNT = 50;
    private static final int MAX_AMPLIFIER = 4;
    private static final int MAX_DURATION = 7200;
    public static boolean enableParticles;
    private int inputTracker;
    private int boostAmp;
    private int boostDur;
    private int boostTime;
    private FluidTankCore tank;
    private FluidStack renderFluid;
    private int offset;
    private boolean forcedCycle;
    
    public static void initialize() {
        TileDiffuser.SIDE_CONFIGS[TileDiffuser.TYPE] = new SideConfig();
        TileDiffuser.SIDE_CONFIGS[TileDiffuser.TYPE].numConfig = 4;
        TileDiffuser.SIDE_CONFIGS[TileDiffuser.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 0 }, new int[0] };
        TileDiffuser.SIDE_CONFIGS[TileDiffuser.TYPE].sideTypes = new int[] { 0, 1, 5, 6 };
        TileDiffuser.SIDE_CONFIGS[TileDiffuser.TYPE].defaultSides = new byte[] { 0, 1, 1, 1, 1, 1 };
        TileDiffuser.SLOT_CONFIGS[TileDiffuser.TYPE] = new SlotConfig();
        TileDiffuser.SLOT_CONFIGS[TileDiffuser.TYPE].allowInsertionSlot = new boolean[] { true };
        TileDiffuser.SLOT_CONFIGS[TileDiffuser.TYPE].allowExtractionSlot = new boolean[] { false };
        GameRegistry.registerTileEntity((Class)TileDiffuser.class, "thermalexpansion:device_diffuser");
        config();
    }
    
    public static void config() {
        String category = "Device.Diffuser";
        BlockDevice.enable[TileDiffuser.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        category = "Device.Diffuser";
        String comment = "If TRUE, the Decoctive Diffuser will display potion effect particles.";
        TileDiffuser.enableParticles = ThermalExpansion.CONFIG_CLIENT.get(category, "EnableParticles", TileDiffuser.enableParticles, comment);
        comment = "Adjust this value to change the area effect radius when Potion fluid is used in a Decoctive Diffuser.";
        TileDiffuser.radiusPotion = ThermalExpansion.CONFIG.getConfiguration().getInt("PotionRadius", category, TileDiffuser.radiusPotion, 2, 16, comment);
        comment = "Adjust this value to change the area effect radius when Splash Potion fluid is used in a Decoctive Diffuser.";
        TileDiffuser.radiusSplash = ThermalExpansion.CONFIG.getConfiguration().getInt("SplashPotionRadius", category, TileDiffuser.radiusSplash, 2, 16, comment);
        comment = "Adjust this value to change the area effect radius when Lingering Potion fluid is used in a Decoctive Diffuser.";
        TileDiffuser.radiusLingering = ThermalExpansion.CONFIG.getConfiguration().getInt("LingeringPotionRadius", category, TileDiffuser.radiusLingering, 2, 16, comment);
    }
    
    public TileDiffuser() {
        this.tank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.offset = MathHelper.RANDOM.nextInt(60);
        this.hasAutoInput = true;
        this.enableAutoInput = true;
    }
    
    public int getType() {
        return TileDiffuser.TYPE;
    }
    
    public boolean hasClientUpdate() {
        return true;
    }
    
    @Override
    public void onRedstoneUpdate() {
        final boolean curActive = this.isActive;
        this.isActive = this.redstoneControlOrDisable();
        if (this.isActive && !curActive && !this.forcedCycle) {
            this.diffuse();
            this.offset = (int)(60L - this.field_145850_b.func_82737_E() % 60L) - 1;
            this.forcedCycle = true;
        }
        this.updateIfChanged(curActive);
    }
    
    public void func_73660_a() {
        if (!this.timeCheckOffset()) {
            return;
        }
        this.forcedCycle = false;
        if (!ServerHelper.isClientWorld(this.field_145850_b)) {
            this.transferInput();
            final boolean curActive = this.isActive;
            if (this.isActive) {
                this.diffuse();
                if (!this.redstoneControlOrDisable()) {
                    this.isActive = false;
                }
            }
            else if (this.redstoneControlOrDisable()) {
                this.isActive = true;
            }
            this.updateIfChanged(curActive);
            return;
        }
        if (!TileDiffuser.enableParticles) {
            return;
        }
        if (this.isActive) {
            this.diffuseClient();
        }
    }
    
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileDiffuser.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    protected void diffuseClient() {
        if (this.renderFluid == null) {
            return;
        }
        final int radius = TFFluids.isSplashPotion(this.renderFluid) ? TileDiffuser.radiusSplash : (TFFluids.isLingeringPotion(this.renderFluid) ? TileDiffuser.radiusLingering : TileDiffuser.radiusPotion);
        final List<PotionEffect> effects = PotionUtils.func_185185_a(this.renderFluid.tag);
        final int color = PotionUtils.func_185181_a((Collection)effects);
        final int x = this.field_174879_c.func_177958_n();
        final float y = this.field_174879_c.func_177956_o() + 0.5f;
        final int z = this.field_174879_c.func_177952_p();
        for (int i = x - radius; i <= x + radius; ++i) {
            for (int k = z - radius; k <= z + radius; ++k) {
                this.field_145850_b.func_190523_a(EnumParticleTypes.SPELL_MOB.func_179348_c(), (double)(i + this.field_145850_b.field_73012_v.nextFloat()), (double)y, (double)(k + this.field_145850_b.field_73012_v.nextFloat()), (double)((color >> 16 & 0xFF) / 255.0f), (double)((color >> 8 & 0xFF) / 255.0f), (double)((color & 0xFF) / 255.0f), new int[0]);
            }
        }
    }
    
    protected void diffuse() {
        if (this.tank.getFluidAmount() < 50) {
            if (this.renderFluid != null) {
                this.renderFluid = null;
                this.sendFluidPacket();
            }
            return;
        }
        if (this.boostTime <= 0) {
            this.boostAmp = 0;
            this.boostDur = 0;
            if (DiffuserManager.isValidReagent(this.inventory[0])) {
                this.boostAmp = DiffuserManager.getReagentAmplifier(this.inventory[0]);
                this.boostDur = DiffuserManager.getReagentDuration(this.inventory[0]);
                this.boostTime = 14;
                this.inventory[0].func_190918_g(1);
                if (this.inventory[0].func_190916_E() <= 0) {
                    this.inventory[0] = ItemStack.field_190927_a;
                }
            }
        }
        else {
            --this.boostTime;
        }
        final FluidStack potionFluid = this.getTankFluid();
        if (!FluidHelper.isFluidEqual(potionFluid, this.renderFluid)) {
            this.renderFluid = new FluidStack(potionFluid, 0);
            this.sendFluidPacket();
        }
        final int radius = TFFluids.isSplashPotion(potionFluid) ? TileDiffuser.radiusSplash : (TFFluids.isLingeringPotion(potionFluid) ? TileDiffuser.radiusLingering : TileDiffuser.radiusPotion);
        final AxisAlignedBB area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-radius, 1 - radius, -radius), this.field_174879_c.func_177982_a(1 + radius, radius, 1 + radius));
        final List<EntityLivingBase> entities = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, area);
        this.tank.drain(50, true);
        if (entities.isEmpty()) {
            return;
        }
        final List<PotionEffect> effects = PotionUtils.func_185185_a(potionFluid.tag);
        for (final EntityLivingBase entity : entities) {
            if (entity.func_184603_cC()) {
                for (final PotionEffect effect : effects) {
                    final Potion potion = effect.func_188419_a();
                    if (potion.func_76403_b()) {
                        potion.func_180793_a((Entity)null, (Entity)null, entity, effect.func_76458_c() + this.boostAmp, 0.5);
                    }
                    else {
                        entity.func_70690_d(new PotionEffect(potion, Math.min(effect.func_76459_b() / 4 * (1 + this.boostDur), 7200), Math.min(effect.func_76458_c() + this.boostAmp, 4), effect.func_82720_e(), effect.func_188418_e()));
                    }
                }
            }
        }
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % 60L == 0L;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDiffuser(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDiffuser(inventory, (TileEntity)this);
    }
    
    public int getScaledSpeed(final int scale) {
        if (!this.isActive) {
            return 0;
        }
        return MathHelper.round((double)(scale * this.boostTime / 15));
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public int getBoostAmp() {
        return this.boostAmp;
    }
    
    public int getBoostDur() {
        return this.boostDur;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.tank.readFromNBT(nbt);
        this.boostAmp = nbt.func_74762_e("BoostAmp");
        this.boostDur = nbt.func_74762_e("BoostDur");
        this.boostTime = nbt.func_74762_e("BoostTime");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        this.tank.writeToNBT(nbt);
        nbt.func_74768_a("BoostAmp", this.boostAmp);
        nbt.func_74768_a("BoostDur", this.boostDur);
        nbt.func_74768_a("BoostTime", this.boostTime);
        return nbt;
    }
    
    public PacketBase getFluidPacket() {
        final PacketBase payload = super.getFluidPacket();
        payload.addFluidStack(this.renderFluid);
        return payload;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.boostAmp);
        payload.addInt(this.boostDur);
        payload.addInt(this.boostTime);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addInt(this.offset);
        if (this.tank.getFluid() == null) {
            payload.addFluidStack(this.renderFluid);
        }
        else {
            payload.addFluidStack(this.tank.getFluid());
        }
        return payload;
    }
    
    protected void handleFluidPacket(final PacketBase payload) {
        super.handleFluidPacket(payload);
        this.renderFluid = payload.getFluidStack();
        this.callBlockUpdate();
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.boostAmp = payload.getInt();
        this.boostDur = payload.getInt();
        this.boostTime = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.offset = payload.getInt();
        this.renderFluid = payload.getFluidStack();
    }
    
    protected static boolean isValidPotion(final FluidStack stack) {
        return stack != null && (TFFluids.isPotion(stack) || TFFluids.isSplashPotion(stack) || TFFluids.isLingeringPotion(stack));
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return DiffuserManager.isValidReagent(stack);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileDiffuser.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (TileDiffuser.isValidPotion(resource) && (from == null || SideConfig.allowInsertion(TileDiffuser.this.sideConfig.sideTypes[TileDiffuser.this.sideCache[from.ordinal()]]))) {
                        return TileDiffuser.this.tank.fill(resource, doFill);
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileDiffuser.this.sideConfig.sideTypes[TileDiffuser.this.sideCache[from.ordinal()]])) {
                        return TileDiffuser.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileDiffuser.this.sideConfig.sideTypes[TileDiffuser.this.sideCache[from.ordinal()]])) {
                        return TileDiffuser.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.DIFFUSER.getMetadata();
        TileDiffuser.radiusPotion = 4;
        TileDiffuser.radiusSplash = 6;
        TileDiffuser.radiusLingering = 8;
        TileDiffuser.enableParticles = true;
    }
}
