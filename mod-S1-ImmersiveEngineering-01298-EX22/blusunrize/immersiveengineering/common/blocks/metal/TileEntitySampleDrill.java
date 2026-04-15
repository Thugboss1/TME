// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import com.google.common.collect.Lists;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.IEEnums;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntitySampleDrill extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IHasObjProperty
{
    public FluxStorage energyStorage;
    public int dummy;
    public int process;
    public boolean active;
    @Nonnull
    public ItemStack sample;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    EnergyHelper.IEForgeEnergyWrapper[] wrappers;
    static ArrayList<String> displayList;
    
    public TileEntitySampleDrill() {
        this.energyStorage = new FluxStorage(8000);
        this.dummy = 0;
        this.process = 0;
        this.active = false;
        this.sample = ItemStack.field_190927_a;
        this.wrappers = new EnergyHelper.IEForgeEnergyWrapper[] { new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.NORTH), new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.SOUTH), new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.WEST), new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.EAST) };
    }
    
    public static boolean _Immovable() {
        return true;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.dummy != 0 || this.field_145850_b.func_175623_d(this.func_174877_v().func_177982_a(0, -1, 0)) || !this.sample.func_190926_b()) {
            return;
        }
        if (this.field_145850_b.field_72995_K && this.active) {
            ++this.process;
            return;
        }
        final boolean powered = this.field_145850_b.func_175687_A(this.func_174877_v()) > 0;
        final boolean prevActive = this.active;
        if (!this.active && powered) {
            this.active = true;
        }
        else if (this.active && !powered && this.process >= Config.IEConfig.Machines.coredrill_time) {
            this.active = false;
        }
        if (this.active && this.process < Config.IEConfig.Machines.coredrill_time && this.energyStorage.extractEnergy(Config.IEConfig.Machines.coredrill_consumption, false) == Config.IEConfig.Machines.coredrill_consumption) {
            ++this.process;
            if (this.process >= Config.IEConfig.Machines.coredrill_time) {
                final int cx = this.func_174877_v().func_177958_n() >> 4;
                final int cz = this.func_174877_v().func_177952_p() >> 4;
                final ExcavatorHandler.MineralWorldInfo info = ExcavatorHandler.getMineralWorldInfo(this.field_145850_b, cx, cz);
                this.sample = this.createCoreSample(this.field_145850_b, this.func_174877_v().func_177958_n() >> 4, this.func_174877_v().func_177952_p() >> 4, info);
            }
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
        if (prevActive != this.active) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
    }
    
    public float getSampleProgress() {
        return this.process / (float)Config.IEConfig.Machines.coredrill_time;
    }
    
    public boolean isSamplingFinished() {
        return this.process >= Config.IEConfig.Machines.coredrill_time;
    }
    
    public String getVein() {
        if (this.sample.func_190926_b()) {
            return "";
        }
        return this.sample.func_77978_p().func_74779_i("mineral");
    }
    
    public int getExpectedVeinYield() {
        if (this.sample.func_190926_b()) {
            return -1;
        }
        return ExcavatorHandler.mineralVeinCapacity - this.sample.func_77978_p().func_74762_e("depletion");
    }
    
    @Nonnull
    public ItemStack createCoreSample(final World world, final int chunkX, final int chunkZ, @Nullable final ExcavatorHandler.MineralWorldInfo info) {
        final ItemStack stack = new ItemStack((Item)IEContent.itemCoresample);
        ItemNBTHelper.setLong(stack, "timestamp", world.func_82737_E());
        ItemNBTHelper.setIntArray(stack, "coords", new int[] { world.field_73011_w.getDimension(), chunkX, chunkZ });
        if (info == null) {
            return stack;
        }
        if (info.mineralOverride != null) {
            ItemNBTHelper.setString(stack, "mineral", info.mineralOverride.name);
        }
        else {
            if (info.mineral == null) {
                return stack;
            }
            ItemNBTHelper.setString(stack, "mineral", info.mineral.name);
        }
        if (ExcavatorHandler.mineralVeinCapacity < 0 || info.depletion < 0) {
            ItemNBTHelper.setBoolean(stack, "infinite", true);
        }
        else {
            ItemNBTHelper.setInt(stack, "depletion", info.depletion);
        }
        return stack;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.writeToNBT(nbt);
        nbt.func_74768_a("dummy", this.dummy);
        nbt.func_74768_a("process", this.process);
        nbt.func_74757_a("active", this.active);
        if (!this.sample.func_190926_b()) {
            nbt.func_74782_a("sample", (NBTBase)this.sample.func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.readFromNBT(nbt);
        this.dummy = nbt.func_74762_e("dummy");
        this.process = nbt.func_74762_e("process");
        this.active = nbt.func_74767_n("active");
        if (nbt.func_74764_b("sample")) {
            this.sample = new ItemStack(nbt.func_74775_l("sample"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            if (this.dummy == 0) {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v().func_177982_a(1, 3, 1));
            }
            else {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v());
            }
        }
        return this.renderAABB;
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        if (this.dummy > 0) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (te instanceof TileEntitySampleDrill) {
                return ((TileEntitySampleDrill)te).getFluxStorage();
            }
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (this.dummy == 0 && facing != null && facing.func_176740_k() != EnumFacing.Axis.Y) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (this.dummy == 0 && facing != null && facing.func_176740_k() != EnumFacing.Axis.Y) {
            return this.wrappers[facing.ordinal() - 2];
        }
        return null;
    }
    
    public boolean isDummy() {
        return this.dummy > 0;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int i = 1; i <= 2; ++i) {
            this.field_145850_b.func_175656_a(pos.func_177982_a(0, i, 0), state);
            ((TileEntitySampleDrill)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).dummy = i;
        }
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 2; ++i) {
            if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0)) instanceof TileEntitySampleDrill) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0));
            }
        }
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (this.dummy != 0) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (te instanceof TileEntitySampleDrill) {
                return ((TileEntitySampleDrill)te).interact(side, player, hand, heldItem, hitX, hitY, hitZ);
            }
        }
        if (!this.sample.func_190926_b()) {
            if (!this.field_145850_b.field_72995_K) {
                player.func_70099_a(this.sample.func_77946_l(), 0.5f);
            }
            this.sample = ItemStack.field_190927_a;
            this.active = false;
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            return true;
        }
        if (!this.active) {
            if (this.energyStorage.getEnergyStored() >= Config.IEConfig.Machines.coredrill_consumption) {
                this.active = true;
                this.func_70296_d();
                this.markContainingBlockForUpdate(null);
            }
            return true;
        }
        return false;
    }
    
    public ArrayList<String> compileDisplayList() {
        return TileEntitySampleDrill.displayList;
    }
    
    @Nullable
    public String getVeinLocalizedName() {
        final String name = this.getVein();
        if (name == null || name.isEmpty()) {
            return null;
        }
        final String unlocalizedName = "desc.immersiveengineering.info.mineral." + name;
        final String localizedName = I18n.func_135052_a(unlocalizedName, new Object[0]);
        if (unlocalizedName.equals(localizedName)) {
            return name;
        }
        return localizedName;
    }
    
    public float getVeinIntegrity() {
        if (this.sample.func_190926_b()) {
            return 0.0f;
        }
        if (ItemNBTHelper.hasKey(this.sample, "infinite")) {
            return -1.0f;
        }
        if (ItemNBTHelper.hasKey(this.sample, "depletion")) {
            return 1.0f - ItemNBTHelper.getInt(this.sample, "depletion") / (float)ExcavatorHandler.mineralVeinCapacity;
        }
        return 0.0f;
    }
    
    static {
        TileEntitySampleDrill.displayList = Lists.newArrayList((Object[])new String[] { "drill_base" });
    }
}
