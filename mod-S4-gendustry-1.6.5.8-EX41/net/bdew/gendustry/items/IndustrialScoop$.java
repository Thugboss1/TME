// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.minecraft.item.ItemTool;
import net.bdew.gendustry.power.ItemPoweredForge;
import net.bdew.gendustry.power.ItemPoweredForge$class;
import net.bdew.gendustry.power.ItemPoweredTesla;
import net.bdew.gendustry.power.ItemPoweredTesla$class;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import net.bdew.lib.Misc$;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.bdew.lib.items.ItemUtils$;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.bdew.gendustry.power.ItemPoweredRF;
import net.bdew.gendustry.power.ItemPoweredRF$class;
import net.minecraftforge.fml.common.Optional;
import ic2.api.item.IElectricItemManager;
import net.bdew.lib.power.ItemPoweredBase;
import net.bdew.lib.power.ItemPoweredBase$class;
import net.minecraft.entity.EntityLivingBase;
import net.bdew.gendustry.power.ItemPoweredEU;
import net.bdew.gendustry.power.ItemPoweredEU$class;
import scala.Function1;
import net.bdew.lib.capabilities.CapabilityProviderItem;
import net.bdew.lib.capabilities.CapabilityProviderItem$class;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;
import net.bdew.gendustry.power.ItemPoweredEUManager;
import net.minecraft.item.ItemStack;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;
import scala.collection.immutable.Map;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import forestry.api.core.IToolScoop;
import net.bdew.gendustry.power.ItemPowered;
import net.bdew.lib.items.BaseTool;

public final class IndustrialScoop$ extends BaseTool implements ItemPowered, IToolScoop
{
    public static final IndustrialScoop$ MODULE$;
    private ConfigSection cfg;
    private int mjPerCharge;
    private int maxCharge;
    private int silktouchCharges;
    private Map<Capability<?>, PartialFunction<ItemStack, ?>> caps;
    private final float net$bdew$gendustry$power$ItemPoweredEU$$ratio;
    private final ItemPoweredEUManager net$bdew$gendustry$power$ItemPoweredEU$$manager;
    private final float net$bdew$gendustry$power$ItemPoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    static {
        new IndustrialScoop$();
    }
    
    private ConfigSection cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = Tuning$.MODULE$.getSection("Items").getSection("IndustrialScoop");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private int mjPerCharge$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.mjPerCharge = this.cfg().getInt("MjPerCharge");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mjPerCharge;
        }
    }
    
    private int maxCharge$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.maxCharge = this.cfg().getInt("Charges") * this.mjPerCharge();
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxCharge;
        }
    }
    
    private int silktouchCharges$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.silktouchCharges = this.cfg().getInt("SilktouchCharges");
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.silktouchCharges;
        }
    }
    
    public Map<Capability<?>, PartialFunction<ItemStack, ?>> caps() {
        return this.caps;
    }
    
    public void caps_$eq(final Map<Capability<?>, PartialFunction<ItemStack, ?>> x$1) {
        this.caps = x$1;
    }
    
    public <T> void addCapability(final Capability<T> cap, final PartialFunction<ItemStack, T> f) {
        CapabilityProviderItem$class.addCapability((CapabilityProviderItem)this, (Capability)cap, (PartialFunction)f);
    }
    
    public <T> void addCapability(final Capability<T> cap, final Function1<ItemStack, T> f) {
        CapabilityProviderItem$class.addCapability((CapabilityProviderItem)this, (Capability)cap, (Function1)f);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return CapabilityProviderItem$class.initCapabilities((CapabilityProviderItem)this, stack, nbt);
    }
    
    private float net$bdew$gendustry$power$ItemPoweredEU$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x10) == 0) {
                this.net$bdew$gendustry$power$ItemPoweredEU$$ratio = ItemPoweredEU$class.net$bdew$gendustry$power$ItemPoweredEU$$ratio(this);
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$ItemPoweredEU$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$ItemPoweredEU$$ratio() {
        return ((byte)(this.bitmap$0 & 0x10) == 0) ? this.net$bdew$gendustry$power$ItemPoweredEU$$ratio$lzycompute() : this.net$bdew$gendustry$power$ItemPoweredEU$$ratio;
    }
    
    private ItemPoweredEUManager net$bdew$gendustry$power$ItemPoweredEU$$manager$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x20) == 0) {
                this.net$bdew$gendustry$power$ItemPoweredEU$$manager = ItemPoweredEU$class.net$bdew$gendustry$power$ItemPoweredEU$$manager(this);
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$ItemPoweredEU$$manager;
        }
    }
    
    public ItemPoweredEUManager net$bdew$gendustry$power$ItemPoweredEU$$manager() {
        return ((byte)(this.bitmap$0 & 0x20) == 0) ? this.net$bdew$gendustry$power$ItemPoweredEU$$manager$lzycompute() : this.net$bdew$gendustry$power$ItemPoweredEU$$manager;
    }
    
    public void useCharge(final ItemStack stack, final int uses, final EntityLivingBase player) {
        ItemPoweredEU$class.useCharge(this, stack, uses, player);
    }
    
    @Optional.Method(modid = "ic2")
    public IElectricItemManager getManager(final ItemStack itemStack) {
        return ItemPoweredEU$class.getManager(this, itemStack);
    }
    
    private float net$bdew$gendustry$power$ItemPoweredRF$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x40) == 0) {
                this.net$bdew$gendustry$power$ItemPoweredRF$$ratio = ItemPoweredRF$class.net$bdew$gendustry$power$ItemPoweredRF$$ratio(this);
                this.bitmap$0 |= 0x40;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$ItemPoweredRF$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$ItemPoweredRF$$ratio() {
        return ((byte)(this.bitmap$0 & 0x40) == 0) ? this.net$bdew$gendustry$power$ItemPoweredRF$$ratio$lzycompute() : this.net$bdew$gendustry$power$ItemPoweredRF$$ratio;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        return ItemPoweredRF$class.receiveEnergy(this, container, maxReceive, simulate);
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        return ItemPoweredRF$class.extractEnergy(this, container, maxExtract, simulate);
    }
    
    public int getEnergyStored(final ItemStack container) {
        return ItemPoweredRF$class.getEnergyStored(this, container);
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return ItemPoweredRF$class.getMaxEnergyStored(this, container);
    }
    
    public int getCharge(final ItemStack stack) {
        return ItemPoweredBase$class.getCharge((ItemPoweredBase)this, stack);
    }
    
    public boolean hasCharges(final ItemStack stack) {
        return ItemPoweredBase$class.hasCharges((ItemPoweredBase)this, stack);
    }
    
    public void setCharge(final ItemStack stack, final int charge) {
        ItemPoweredBase$class.setCharge((ItemPoweredBase)this, stack, charge);
    }
    
    public void updateDamage(final ItemStack stack) {
        ItemPoweredBase$class.updateDamage((ItemPoweredBase)this, stack);
    }
    
    public ItemStack stackWithCharge(final int charge) {
        return ItemPoweredBase$class.stackWithCharge((ItemPoweredBase)this, charge);
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        ItemPoweredBase$class.setDamage((ItemPoweredBase)this, stack, damage);
    }
    
    public int useCharge$default$2() {
        return ItemPoweredBase$class.useCharge$default$2((ItemPoweredBase)this);
    }
    
    public ConfigSection cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public int mjPerCharge() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.mjPerCharge$lzycompute() : this.mjPerCharge;
    }
    
    public int maxCharge() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.maxCharge$lzycompute() : this.maxCharge;
    }
    
    public int silktouchCharges() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.silktouchCharges$lzycompute() : this.silktouchCharges;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return this.hasCharges(stack) ? super.func_150893_a(stack, state) : 0.1f;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final String harvestTool = state.func_177230_c().getHarvestTool(state);
        final String s = "scoop";
        if (harvestTool == null) {
            if (s != null) {
                return EnumActionResult.FAIL;
            }
        }
        else if (!harvestTool.equals(s)) {
            return EnumActionResult.FAIL;
        }
        if (this.getCharge(stack) >= this.silktouchCharges() && this.getCharge(stack) >= this.silktouchCharges()) {
            this.useCharge(stack, this.silktouchCharges(), (EntityLivingBase)player);
            ItemUtils$.MODULE$.dropItemToPlayer(world, player, new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_180651_a(state)));
            world.func_175698_g(pos);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player) {
        boolean b;
        if (ForgeHooks.isToolEffective((IBlockAccess)world, pos, stack)) {
            this.useCharge(stack, 1, player);
            b = true;
        }
        else {
            b = false;
        }
        return b;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase player) {
        return false;
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        tooltip.add(Misc$.MODULE$.toLocalF("gendustry.label.charges", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(this.getCharge(stack) / this.mjPerCharge()) })));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            subItems.add((Object)this.stackWithCharge(this.maxCharge()));
        }
    }
    
    public int func_77619_b() {
        return 0;
    }
    
    public boolean func_82789_a(final ItemStack stack1, final ItemStack stack2) {
        return false;
    }
    
    public boolean isBookEnchantable(final ItemStack stack1, final ItemStack stack2) {
        return false;
    }
    
    private IndustrialScoop$() {
        super("industrial_scoop", Item.ToolMaterial.IRON, (Seq)Predef$.MODULE$.wrapRefArray((Object[])new Block[0]));
        ItemPoweredBase$class.$init$((ItemPoweredBase)(MODULE$ = this));
        ItemPoweredRF$class.$init$(this);
        ItemPoweredEU$class.$init$(this);
        CapabilityProviderItem$class.$init$((CapabilityProviderItem)this);
        ItemPoweredTesla$class.$init$(this);
        ItemPoweredForge$class.$init$(this);
        this.func_77655_b("gendustry.scoop");
        this.func_77625_d(1);
        this.func_77656_e(101);
        ((ItemTool)this).field_77864_a = 32.0f;
        this.setHarvestLevel("scoop", 3);
    }
}
