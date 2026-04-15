// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.infinity;

import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.config.Configuration;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import com.buuz135.industrial.utils.RayTraceUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTBase;
import org.apache.commons.lang3.tuple.Pair;
import com.buuz135.industrial.proxy.FluidsRegistry;
import java.text.DecimalFormat;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.item.EnumAction;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.item.IFCustomItem;

public class ItemInfinityDrill extends IFCustomItem
{
    public static Material[] mineableMaterials;
    public static int POWER_CONSUMPTION;
    public static int FUEL_CONSUMPTION;
    
    public ItemInfinityDrill() {
        super("infinity_drill");
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.setHarvestLevel("pickaxe", Integer.MAX_VALUE);
        this.setHarvestLevel("shovel", Integer.MAX_VALUE);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), " ID", "PRI", "PT ", 'I', Blocks.field_150339_S, 'D', Blocks.field_150484_ah, 'P', ItemRegistry.pinkSlimeIngot, 'R', BlockRegistry.laserDrillBlock, 'T', BlockRegistry.blackHoleTankBlock);
    }
    
    public void func_77622_d(final ItemStack stack, final World worldIn, final EntityPlayer playerIn) {
        super.func_77622_d(stack, worldIn, playerIn);
        this.addNbt(stack, 0L, 0, CommonProxy.CONTRIBUTORS.contains(playerIn.func_110124_au().toString()));
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int func_77619_b() {
        return 2;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return enchantment.field_77351_y == EnumEnchantmentType.DIGGER;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final DrillTier value : DrillTier.values()) {
                items.add((Object)this.createStack(value.getPowerNeeded(), 0, false));
            }
            items.add((Object)this.createStack(DrillTier.ARTIFACT.getPowerNeeded(), 1000000, true));
        }
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return (Set<String>)ImmutableSet.of((Object)"pickaxe", (Object)"shovel");
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return Items.field_151046_w.func_150897_b(blockIn) || Items.field_151047_v.func_150897_b(blockIn);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return slotChanged && !oldStack.equals(newStack);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 720000;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return this.enoughFuel(stack) ? 10.0f : 0.0f;
    }
    
    public boolean shouldCauseBlockBreakReset(final ItemStack oldStack, final ItemStack newStack) {
        return !oldStack.func_77969_a(newStack);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new InfinityDrillCapabilityProvider(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (GuiScreen.func_146272_n()) {
            final int fuel = this.getFuelFromStack(stack);
            return 1.0 - fuel / 1000000.0;
        }
        final long power = this.getPowerFromStack(stack);
        return 1.0 - power / (double)((DrillTier)DrillTier.getTierBraquet(power).getRight()).getPowerNeeded();
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return GuiScreen.func_146272_n() ? 13304063 : 53503;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final long power = this.getPowerFromStack(stack);
        final Pair<DrillTier, DrillTier> braquet = DrillTier.getTierBraquet(power);
        final DrillTier current = this.getSelectedDrillTier(stack);
        tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.current_area", new Object[0]).func_150260_c() + " " + this.getFormattedArea(current, current.getRadius()));
        tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.tier", new Object[0]).func_150260_c() + " " + ((DrillTier)braquet.getLeft()).getColor() + ((DrillTier)braquet.getLeft()).getLocalizedName());
        tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.power", new Object[0]).func_150260_c() + " " + new DecimalFormat().format(power) + "/" + new DecimalFormat().format(((DrillTier)braquet.getRight()).getPowerNeeded()) + "RF " + new TextComponentTranslation("text.industrialforegoing.display.next_tier", new Object[0]).func_150260_c());
        final int fuelAmount = this.getFuelFromStack(stack);
        tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.fluid", new Object[0]).func_150260_c() + " " + new DecimalFormat().format(fuelAmount) + "/" + new DecimalFormat().format(1000000L) + " mb " + new TextComponentTranslation(FluidsRegistry.BIOFUEL.getUnlocalizedName(), new Object[0]).func_150261_e());
        tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.max_area", new Object[0]).func_150260_c() + " " + this.getFormattedArea((DrillTier)braquet.getLeft(), ((DrillTier)braquet.getLeft()).getRadius()));
        if (this.isSpecial(stack)) {
            tooltip.add(new TextComponentTranslation("text.industrialforegoing.display.special", new Object[0]).func_150254_d());
        }
    }
    
    public long getPowerFromStack(final ItemStack stack) {
        long power = 0L;
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Energy")) {
            power = stack.func_77978_p().func_74763_f("Energy");
        }
        return power;
    }
    
    public int getFuelFromStack(final ItemStack stack) {
        int fuelAmount = 0;
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid") && stack.func_77978_p().func_74775_l("Fluid").func_74764_b("Amount")) {
            fuelAmount = stack.func_77978_p().func_74775_l("Fluid").func_74762_e("Amount");
        }
        return fuelAmount;
    }
    
    public boolean isSpecial(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("Special") && stack.func_77978_p().func_74767_n("Special");
    }
    
    public ItemStack createStack(final long power, final int fuel, final boolean special) {
        final ItemStack stack = new ItemStack((Item)this);
        this.addNbt(stack, power, fuel, special);
        return stack;
    }
    
    public void addNbt(final ItemStack stack, final long power, final int fuel, final boolean special) {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74772_a("Energy", power);
        final NBTTagCompound fluid = new NBTTagCompound();
        fluid.func_74778_a("FluidName", "biofuel");
        fluid.func_74768_a("Amount", fuel);
        tagCompound.func_74782_a("Fluid", (NBTBase)fluid);
        tagCompound.func_74757_a("Special", special);
        tagCompound.func_74778_a("Selected", ((DrillTier)DrillTier.getTierBraquet(power).getLeft()).name());
        stack.func_77982_d(tagCompound);
    }
    
    private String getFormattedArea(final DrillTier tier, final int radius) {
        final int diameter = radius * 2 + 1;
        return diameter + "x" + diameter + "x" + ((tier == DrillTier.ARTIFACT) ? diameter : 1);
    }
    
    private boolean enoughFuel(final ItemStack stack) {
        return this.getFuelFromStack(stack) >= ItemInfinityDrill.FUEL_CONSUMPTION || this.getPowerFromStack(stack) >= ItemInfinityDrill.POWER_CONSUMPTION;
    }
    
    private void consumeFuel(final ItemStack stack) {
        if (this.getFuelFromStack(stack) >= ItemInfinityDrill.FUEL_CONSUMPTION) {
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid") && stack.func_77978_p().func_74775_l("Fluid").func_74764_b("Amount")) {
                stack.func_77978_p().func_74775_l("Fluid").func_74768_a("Amount", this.getFuelFromStack(stack) - ItemInfinityDrill.FUEL_CONSUMPTION);
            }
        }
        else {
            stack.func_77978_p().func_74772_a("Energy", stack.func_77978_p().func_74763_f("Energy") - ItemInfinityDrill.POWER_CONSUMPTION);
        }
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        if (entityLiving instanceof EntityPlayer) {
            final RayTraceResult rayTraceResult = RayTraceUtils.rayTraceSimple(worldIn, entityLiving, 16.0, 0.0f);
            final EnumFacing facing = rayTraceResult.field_178784_b;
            final DrillTier currentTier = this.getSelectedDrillTier(stack);
            final Pair<BlockPos, BlockPos> area = this.getArea(pos, facing, currentTier, true);
            BlockPos.func_177980_a((BlockPos)area.getLeft(), (BlockPos)area.getRight()).forEach(blockPos -> {
                if (this.enoughFuel(stack) && worldIn.func_175625_s(blockPos) == null && entityLiving instanceof EntityPlayerMP && !worldIn.func_175623_d(blockPos)) {
                    final IBlockState tempState = worldIn.func_180495_p(blockPos);
                    final Block block = tempState.func_177230_c();
                    if (block.func_176195_g(tempState, worldIn, blockPos) >= 0.0f) {
                        final int xp = ForgeHooks.onBlockBreakEvent(worldIn, ((EntityPlayerMP)entityLiving).field_71134_c.func_73081_b(), (EntityPlayerMP)entityLiving, blockPos);
                        if (xp >= 0 && block.removedByPlayer(tempState, worldIn, blockPos, (EntityPlayer)entityLiving, true)) {
                            block.func_176206_d(worldIn, blockPos, tempState);
                            block.func_180657_a(worldIn, (EntityPlayer)entityLiving, blockPos, tempState, (TileEntity)null, stack);
                            block.func_180637_b(worldIn, blockPos, xp);
                            this.consumeFuel(stack);
                        }
                    }
                }
                return;
            });
            worldIn.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((BlockPos)area.getLeft(), (BlockPos)area.getRight()).func_186662_g(1.0)).forEach(entityItem -> {
                entityItem.func_70634_a(entityLiving.field_70165_t, entityLiving.field_70163_u, entityLiving.field_70161_v);
                entityItem.func_174867_a(0);
                return;
            });
            worldIn.func_72872_a((Class)EntityXPOrb.class, new AxisAlignedBB((BlockPos)area.getLeft(), (BlockPos)area.getRight()).func_186662_g(1.0)).forEach(entityXPOrb -> entityXPOrb.func_70634_a(entityLiving.field_70165_t, entityLiving.field_70163_u, entityLiving.field_70161_v));
        }
        return super.func_179218_a(stack, worldIn, state, pos, entityLiving);
    }
    
    public DrillTier getSelectedDrillTier(final ItemStack stack) {
        return (DrillTier)((stack.func_77942_o() && stack.func_77978_p().func_74764_b("Selected")) ? DrillTier.valueOf(stack.func_77978_p().func_74779_i("Selected")) : DrillTier.getTierBraquet(this.getPowerFromStack(stack)).getLeft());
    }
    
    public void setSelectedDrillTier(final ItemStack stack, final DrillTier tier) {
        stack.func_77978_p().func_74778_a("Selected", tier.name());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer player, final EnumHand handIn) {
        if (player.func_70093_af()) {
            player.func_184185_a(SoundEvents.field_187750_dc, 0.5f, 0.5f);
            final ItemStack stack = player.func_184586_b(handIn);
            final DrillTier next = this.getSelectedDrillTier(stack).getNext((DrillTier)DrillTier.getTierBraquet(this.getPowerFromStack(stack)).getLeft());
            player.func_146105_b((ITextComponent)new TextComponentString(new TextComponentTranslation("text.industrialforegoing.display.current_area", new Object[0]).func_150260_c() + " " + this.getFormattedArea(next, next.getRadius())), true);
            this.setSelectedDrillTier(stack, next);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, player, handIn);
    }
    
    public Pair<BlockPos, BlockPos> getArea(final BlockPos pos, final EnumFacing facing, final DrillTier currentTier, final boolean withDepth) {
        final int radius = currentTier.radius;
        BlockPos bottomLeft = pos.func_177967_a((facing.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.SOUTH : EnumFacing.DOWN, radius).func_177967_a((facing.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.WEST : facing.func_176735_f(), radius);
        BlockPos topRight = pos.func_177967_a((facing.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.NORTH : EnumFacing.UP, radius).func_177967_a((facing.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.EAST : facing.func_176746_e(), radius);
        if (facing.func_176740_k() != EnumFacing.Axis.Y && radius > 0) {
            bottomLeft = bottomLeft.func_177967_a(EnumFacing.UP, radius - 1);
            topRight = topRight.func_177967_a(EnumFacing.UP, radius - 1);
        }
        if (currentTier == DrillTier.ARTIFACT && withDepth) {
            topRight = topRight.func_177967_a(facing.func_176734_d(), radius);
        }
        return (Pair<BlockPos, BlockPos>)Pair.of((Object)bottomLeft, (Object)topRight);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            final DrillTier drillTier = (DrillTier)DrillTier.getTierBraquet(this.getPowerFromStack(stack)).getLeft();
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemInfinityDrill.field_111210_e, "Tool modifier", (double)(2 + drillTier.getRadius()), 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemInfinityDrill.field_185050_h, "Tool modifier", -2.5, 0));
        }
        return multimap;
    }
    
    public void configuration(final Configuration config) {
        int i = 0;
        for (final DrillTier value : DrillTier.values()) {
            value.setPowerNeeded(Long.parseLong(config.getString(i + "_" + value.name, "general.infinity_drill.power_values", value.powerNeeded + "", "")));
            value.setRadius(config.getInt(i + "_" + value.name, "general.infinity_drill.radius", value.radius, 0, Integer.MAX_VALUE, ""));
            ++i;
        }
    }
    
    static {
        ItemInfinityDrill.mineableMaterials = new Material[] { Material.field_151574_g, Material.field_151571_B, Material.field_151592_s, Material.field_151577_b, Material.field_151578_c, Material.field_151588_w, Material.field_151573_f, Material.field_151598_x, Material.field_76233_E, Material.field_151576_e, Material.field_151595_p, Material.field_151597_y };
        ItemInfinityDrill.POWER_CONSUMPTION = 10000;
        ItemInfinityDrill.FUEL_CONSUMPTION = 3;
    }
    
    public enum DrillTier
    {
        POOR("poor", 0L, 0, TextFormatting.GRAY, 8158330), 
        COMMON("common", 4000000L, 1, TextFormatting.WHITE, 16777215), 
        UNCOMMON("uncommon", 16000000L, 2, TextFormatting.GREEN, 1894425), 
        RARE("rare", 80000000L, 3, TextFormatting.BLUE, 34815), 
        EPIC("epic", 480000000L, 4, TextFormatting.DARK_PURPLE, 14745855), 
        LEGENDARY("legendary", 3360000000L, 5, TextFormatting.GOLD, 16755200), 
        ARTIFACT("artifact", Long.MAX_VALUE, 6, TextFormatting.YELLOW, 16775303);
        
        private final String name;
        private final TextFormatting color;
        private final int textureColor;
        private long powerNeeded;
        private int radius;
        
        private DrillTier(final String name, final long powerNeeded, final int radius, final TextFormatting color, final int textureColor) {
            this.name = name;
            this.powerNeeded = powerNeeded;
            this.radius = radius;
            this.color = color;
            this.textureColor = textureColor;
        }
        
        public static Pair<DrillTier, DrillTier> getTierBraquet(final long power) {
            DrillTier lastTier = DrillTier.POOR;
            for (final DrillTier drillTier : values()) {
                if (power >= lastTier.getPowerNeeded() && power < drillTier.getPowerNeeded()) {
                    return (Pair<DrillTier, DrillTier>)Pair.of((Object)lastTier, (Object)drillTier);
                }
                lastTier = drillTier;
            }
            return (Pair<DrillTier, DrillTier>)Pair.of((Object)DrillTier.ARTIFACT, (Object)DrillTier.ARTIFACT);
        }
        
        public String getLocalizedName() {
            return new TextComponentTranslation("text.industrialforegoing.tooltip.infinitydrill." + this.name, new Object[0]).func_150260_c();
        }
        
        public String getName() {
            return this.name;
        }
        
        public long getPowerNeeded() {
            return this.powerNeeded;
        }
        
        public void setPowerNeeded(final long powerNeeded) {
            this.powerNeeded = powerNeeded;
        }
        
        public int getRadius() {
            return this.radius;
        }
        
        public void setRadius(final int radius) {
            this.radius = radius;
        }
        
        public TextFormatting getColor() {
            return this.color;
        }
        
        public int getTextureColor() {
            return this.textureColor;
        }
        
        public DrillTier getNext(final DrillTier maxTier) {
            DrillTier lastTier = DrillTier.POOR;
            for (final DrillTier drillTier : values()) {
                if (drillTier != DrillTier.POOR) {
                    if (lastTier == maxTier) {
                        return DrillTier.POOR;
                    }
                    if (this == lastTier) {
                        return drillTier;
                    }
                    lastTier = drillTier;
                }
            }
            return DrillTier.POOR;
        }
    }
    
    private class InfinityDrillCapabilityProvider implements ICapabilityProvider
    {
        private final FluidHandlerItemStack tank;
        private final InfinityDrillEnergyStorage energyStorage;
        
        private InfinityDrillCapabilityProvider(final ItemStack stack) {
            this.tank = new FluidHandlerItemStack(stack, 1000000) {
                public boolean canFillFluidType(final FluidStack fluid) {
                    return fluid != null && fluid.getFluid() != null && fluid.getFluid().equals(FluidsRegistry.BIOFUEL);
                }
                
                public boolean canDrainFluidType(final FluidStack fluid) {
                    return false;
                }
            };
            this.energyStorage = new InfinityDrillEnergyStorage() {
                @Override
                public long getLongEnergyStored() {
                    if (stack.func_77942_o()) {
                        return Math.min(stack.func_77978_p().func_74763_f("Energy"), DrillTier.ARTIFACT.getPowerNeeded());
                    }
                    return 0L;
                }
                
                @Override
                public void setEnergyStored(final long energy) {
                    if (!stack.func_77942_o()) {
                        stack.func_77982_d(new NBTTagCompound());
                    }
                    stack.func_77978_p().func_74772_a("Energy", Math.min(energy, DrillTier.ARTIFACT.getPowerNeeded()));
                }
            };
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY || capability == CapabilityEnergy.ENERGY;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                return (T)this.tank;
            }
            if (capability == CapabilityEnergy.ENERGY) {
                return (T)this.energyStorage;
            }
            return null;
        }
    }
    
    private class InfinityDrillEnergyStorage implements IEnergyStorage
    {
        private final long capacity;
        private long energy;
        
        public InfinityDrillEnergyStorage() {
            this.energy = 0L;
            this.capacity = DrillTier.ARTIFACT.getPowerNeeded();
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            final long stored = this.getLongEnergyStored();
            final int energyReceived = (int)Math.min(this.capacity - stored, Math.min(Long.MAX_VALUE, maxReceive));
            if (!simulate) {
                this.setEnergyStored(stored + energyReceived);
            }
            return energyReceived;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return 0;
        }
        
        public int getEnergyStored() {
            return (int)this.energy;
        }
        
        public void setEnergyStored(final long power) {
            this.energy = power;
        }
        
        public int getMaxEnergyStored() {
            return (this.capacity > 2147483647L) ? Integer.MAX_VALUE : ((int)this.capacity);
        }
        
        public boolean canExtract() {
            return false;
        }
        
        public boolean canReceive() {
            return true;
        }
        
        public long getLongEnergyStored() {
            return this.energy;
        }
    }
}
