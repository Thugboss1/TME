// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.base.FluidItemWrapper;
import mekanism.common.integration.forgeenergy.ForgeEnergyItemWrapper;
import mekanism.common.integration.tesla.TeslaItemWrapper;
import mekanism.common.capabilities.ItemCapabilityWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.config.MekanismConfig;
import java.util.UUID;
import mekanism.common.util.PipeUtils;
import mekanism.common.integration.ic2.IC2ItemManager;
import ic2.api.item.IElectricItemManager;
import mekanism.common.integration.redstoneflux.RFIntegration;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import mekanism.api.Coord4D;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.ActionResult;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import mekanism.common.Mekanism;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.security.ISecurityTile;
import mekanism.common.tile.TileEntityFluidTank;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import java.util.Map;
import mekanism.common.Upgrade;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.SecurityUtils;
import mekanism.client.MekanismClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import mekanism.common.frequency.Frequency;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.tier.FluidTankTier;
import mekanism.api.EnumColor;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import mekanism.common.tier.BaseTier;
import mekanism.common.util.LangUtils;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Optional;
import mekanism.common.base.IItemNetwork;
import mekanism.common.security.ISecurityItem;
import mekanism.common.base.ITierItem;
import mekanism.common.base.IFluidItemWrapper;
import cofh.redstoneflux.api.IEnergyContainerItem;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.ISustainedInventory;
import mekanism.common.base.IFactory;
import ic2.api.item.ISpecialElectricItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.item.ItemBlock;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2") })
public class ItemBlockMachine extends ItemBlock implements IEnergizedItem, ISpecialElectricItem, IFactory, ISustainedInventory, ISustainedTank, IEnergyContainerItem, IFluidItemWrapper, ITierItem, ISecurityItem, IItemNetwork
{
    public Block metaBlock;
    
    public ItemBlockMachine(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
        this.setNoRepair();
        this.func_77625_d(1);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack itemstack) {
        if (BlockStateMachine.MachineType.get(itemstack) != null) {
            return this.func_77658_a() + "." + BlockStateMachine.MachineType.get(itemstack).blockName;
        }
        return "null";
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack itemstack) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(itemstack);
        if (type == BlockStateMachine.MachineType.BASIC_FACTORY || type == BlockStateMachine.MachineType.ADVANCED_FACTORY || type == BlockStateMachine.MachineType.ELITE_FACTORY) {
            final BaseTier tier = type.factoryTier.getBaseTier();
            final RecipeType recipeType = this.getRecipeTypeOrNull(itemstack);
            if (recipeType != null) {
                final String langKey = "tile." + tier.getSimpleName() + recipeType.getTranslationKey() + "Factory";
                if (LangUtils.canLocalize(langKey)) {
                    return LangUtils.localize(langKey);
                }
                return tier.getLocalizedName() + " " + recipeType.getLocalizedName() + " " + super.func_77653_i(itemstack);
            }
        }
        else if (type == BlockStateMachine.MachineType.FLUID_TANK) {
            return LangUtils.localize("tile.FluidTank" + this.getBaseTier(itemstack).getSimpleName() + ".name");
        }
        return super.func_77653_i(itemstack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(itemstack);
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            if (type == BlockStateMachine.MachineType.FLUID_TANK) {
                final FluidStack fluidStack = this.getFluidStack(itemstack);
                if (fluidStack != null) {
                    final int amount = this.getFluidStack(itemstack).amount;
                    final String amountStr = (amount == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : (amount + "mB");
                    list.add(EnumColor.AQUA + LangUtils.localizeFluidStack(fluidStack) + ": " + EnumColor.GREY + amountStr);
                }
                else {
                    list.add(EnumColor.DARK_RED + LangUtils.localize("gui.empty") + ".");
                }
                final int cap = FluidTankTier.values()[this.getBaseTier(itemstack).ordinal()].getStorage();
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + ((cap == Integer.MAX_VALUE) ? LangUtils.localize("gui.infinite") : (cap + " mB")));
            }
            if (type == BlockStateMachine.MachineType.QUANTUM_ENTANGLOPORTER) {
                final Frequency.Identity freq = Frequency.Identity.load(ItemDataUtils.getCompound(itemstack, "entangleporter_frequency"));
                if (freq != null) {
                    list.add(EnumColor.INDIGO + LangUtils.localize("gui.frequency") + ": " + EnumColor.GREY + freq.name);
                    list.add(EnumColor.INDIGO + LangUtils.localize("gui.mode") + ": " + EnumColor.GREY + LangUtils.localize("gui." + (freq.publicFreq ? "public" : "private")));
                }
            }
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.and") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.modeSwitchKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDesc") + ".");
        }
        else if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.modeSwitchKey)) {
            if (this.hasSecurity(itemstack)) {
                list.add(SecurityUtils.getOwnerDisplay((EntityPlayer)Minecraft.func_71410_x().field_71439_g, MekanismClient.clientUUIDMap.get(this.getOwnerUUID(itemstack))));
                list.add(EnumColor.GREY + LangUtils.localize("gui.security") + ": " + SecurityUtils.getSecurityDisplay(itemstack, Side.CLIENT));
                if (SecurityUtils.isOverridden(itemstack, Side.CLIENT)) {
                    list.add(EnumColor.RED + "(" + LangUtils.localize("gui.overridden") + ")");
                }
            }
            if (type == BlockStateMachine.MachineType.BASIC_FACTORY || type == BlockStateMachine.MachineType.ADVANCED_FACTORY || type == BlockStateMachine.MachineType.ELITE_FACTORY) {
                final RecipeType recipeType = this.getRecipeTypeOrNull(itemstack);
                if (recipeType != null) {
                    list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.recipeType") + ": " + EnumColor.GREY + recipeType.getLocalizedName());
                }
            }
            if (type == BlockStateMachine.MachineType.FLUID_TANK) {
                list.add(EnumColor.INDIGO + LangUtils.localizeWithFormat("mekanism.tooltip.portableTank.bucketMode", LangUtils.transYesNo(this.getBucketMode(itemstack))));
            }
            if (type.isElectric) {
                list.add(EnumColor.BRIGHT_GREEN + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack), this.getMaxEnergy(itemstack)));
            }
            if (this.hasTank(itemstack) && type != BlockStateMachine.MachineType.FLUID_TANK) {
                final FluidStack fluidStack = this.getFluidStack(itemstack);
                if (fluidStack != null) {
                    list.add(EnumColor.PINK + LangUtils.localizeFluidStack(fluidStack) + ": " + EnumColor.GREY + this.getFluidStack(itemstack).amount + "mB");
                }
            }
            if (type != BlockStateMachine.MachineType.CHARGEPAD && type != BlockStateMachine.MachineType.LOGISTICAL_SORTER) {
                list.add(EnumColor.AQUA + LangUtils.localize("tooltip.inventory") + ": " + EnumColor.GREY + LangUtils.transYesNo(this.getInventory(itemstack) != null && this.getInventory(itemstack).func_74745_c() != 0));
            }
            if (type.supportsUpgrades && ItemDataUtils.hasData(itemstack, "upgrades")) {
                final Map<Upgrade, Integer> upgrades = Upgrade.buildMap(ItemDataUtils.getDataMap(itemstack));
                for (final Map.Entry<Upgrade, Integer> entry : upgrades.entrySet()) {
                    list.add(entry.getKey().getColor() + "- " + entry.getKey().getName() + (entry.getKey().canMultiply() ? (": " + EnumColor.GREY + "x" + entry.getValue()) : ""));
                }
            }
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(type.getDescription(), itemstack));
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, @Nonnull final BlockPos pos, @Nonnull final EnumHand hand, @Nonnull final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(stack);
        if (type == BlockStateMachine.MachineType.FLUID_TANK && this.getBucketMode(stack)) {
            return EnumActionResult.PASS;
        }
        return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        boolean place = true;
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(stack);
        if (type == BlockStateMachine.MachineType.DIGITAL_MINER) {
            final BlockPos.MutableBlockPos testPos = new BlockPos.MutableBlockPos();
            for (int xPos = -1; xPos <= 1; ++xPos) {
                for (int yPos = 0; yPos <= 1; ++yPos) {
                    for (int zPos = -1; zPos <= 1; ++zPos) {
                        testPos.func_181079_c(pos.func_177958_n() + xPos, pos.func_177956_o() + yPos, pos.func_177952_p() + zPos);
                        final Block b = world.func_180495_p((BlockPos)testPos).func_177230_c();
                        if (!world.func_175701_a((BlockPos)testPos) || !world.func_175668_a((BlockPos)testPos, false) || !b.func_176200_f((IBlockAccess)world, (BlockPos)testPos)) {
                            place = false;
                        }
                    }
                }
            }
        }
        else if (type == BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR || type == BlockStateMachine.MachineType.SEISMIC_VIBRATOR) {
            final BlockPos abovePos = pos.func_177984_a();
            if (!world.func_175701_a(abovePos) || !world.func_180495_p(abovePos).func_177230_c().func_176200_f((IBlockAccess)world, abovePos)) {
                place = false;
            }
        }
        if (place && super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state)) {
            final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityFluidTank) {
                final TileEntityFluidTank tile = (TileEntityFluidTank)tileEntity;
                tile.tier = FluidTankTier.values()[this.getBaseTier(stack).ordinal()];
                tile.fluidTank.setCapacity(tile.tier.getStorage());
            }
            if (tileEntity instanceof ISecurityTile) {
                final ISecurityTile security = (ISecurityTile)tileEntity;
                security.getSecurity().setOwnerUUID(this.getOwnerUUID(stack));
                if (this.hasSecurity(stack)) {
                    security.getSecurity().setMode(this.getSecurity(stack));
                }
                if (this.getOwnerUUID(stack) == null) {
                    security.getSecurity().setOwnerUUID(player.func_110124_au());
                }
            }
            if (tileEntity instanceof IUpgradeTile && ItemDataUtils.hasData(stack, "upgrades")) {
                ((IUpgradeTile)tileEntity).getComponent().read(ItemDataUtils.getDataMap(stack));
            }
            if (tileEntity instanceof ISideConfiguration) {
                final ISideConfiguration config = (ISideConfiguration)tileEntity;
                if (ItemDataUtils.hasData(stack, "sideDataStored")) {
                    config.getConfig().read(ItemDataUtils.getDataMap(stack));
                    config.getEjector().read(ItemDataUtils.getDataMap(stack));
                }
            }
            if (tileEntity instanceof ISustainedData && stack.func_77978_p() != null) {
                ((ISustainedData)tileEntity).readSustainedData(stack);
            }
            if (tileEntity instanceof IRedstoneControl && ItemDataUtils.hasData(stack, "controlType")) {
                ((IRedstoneControl)tileEntity).setControlType(IRedstoneControl.RedstoneControl.values()[ItemDataUtils.getInt(stack, "controlType")]);
            }
            if (tileEntity instanceof TileEntityFactory) {
                final TileEntityFactory factory = (TileEntityFactory)tileEntity;
                final RecipeType recipeType = this.getRecipeTypeOrNull(stack);
                if (recipeType != null) {
                    factory.setRecipeType(recipeType);
                }
                world.func_175685_c(pos, tileEntity.func_145838_q(), true);
                Mekanism.packetHandler.sendUpdatePacket(tileEntity);
            }
            if (tileEntity instanceof ISustainedTank && this.hasTank(stack) && this.getFluidStack(stack) != null) {
                ((ISustainedTank)tileEntity).setFluidStack(this.getFluidStack(stack), new Object[0]);
            }
            if (tileEntity instanceof ISustainedInventory) {
                ((ISustainedInventory)tileEntity).setInventory(this.getInventory(stack), new Object[0]);
            }
            if (tileEntity instanceof TileEntityElectricBlock) {
                ((TileEntityElectricBlock)tileEntity).electricityStored = this.getEnergy(stack);
            }
            if (!world.field_72995_K && tileEntity instanceof TileEntityQuantumEntangloporter && ItemDataUtils.hasData(stack, "entangleporter_frequency")) {
                final Frequency.Identity freq = Frequency.Identity.load(ItemDataUtils.getCompound(stack, "entangleporter_frequency"));
                if (freq != null) {
                    ((TileEntityQuantumEntangloporter)tileEntity).setFrequency(freq.name, freq.publicFreq);
                }
            }
            return true;
        }
        return false;
    }
    
    public boolean tryPlaceContainedLiquid(final World world, final ItemStack itemstack, final BlockPos pos) {
        if (this.getFluidStack(itemstack) == null || !this.getFluidStack(itemstack).getFluid().canBePlacedInWorld()) {
            return false;
        }
        final Material material = world.func_180495_p(pos).func_185904_a();
        final boolean flag = !material.func_76220_a();
        if (!world.func_175623_d(pos) && !flag) {
            return false;
        }
        if (world.field_73011_w.func_177500_n() && this.getFluidStack(itemstack).getFluid() == FluidRegistry.WATER) {
            world.func_184148_a((EntityPlayer)null, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
            for (int l = 0; l < 8; ++l) {
                world.func_175688_a(EnumParticleTypes.SMOKE_LARGE, pos.func_177958_n() + Math.random(), pos.func_177956_o() + Math.random(), pos.func_177952_p() + Math.random(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
        else {
            if (!world.field_72995_K && flag && !material.func_76224_d()) {
                world.func_175655_b(pos, true);
            }
            world.func_180501_a(pos, MekanismUtils.getFlowingBlock(this.getFluidStack(itemstack).getFluid()).func_176223_P(), 3);
        }
        return true;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(itemstack);
        if (BlockStateMachine.MachineType.get(itemstack) == BlockStateMachine.MachineType.PERSONAL_CHEST) {
            if (!world.field_72995_K) {
                if (this.getOwnerUUID(itemstack) == null) {
                    this.setOwnerUUID(itemstack, entityplayer.func_110124_au());
                }
                if (SecurityUtils.canAccess(entityplayer, itemstack)) {
                    MekanismUtils.openItemGui(entityplayer, hand, 19);
                }
                else {
                    SecurityUtils.displayNoAccess(entityplayer);
                }
            }
        }
        else if (type == BlockStateMachine.MachineType.FLUID_TANK && this.getBucketMode(itemstack)) {
            if (SecurityUtils.canAccess(entityplayer, itemstack)) {
                final RayTraceResult pos = this.func_77621_a(world, entityplayer, !entityplayer.func_70093_af());
                if (pos != null && pos.field_72313_a == RayTraceResult.Type.BLOCK) {
                    final Coord4D coord = new Coord4D(pos.func_178782_a(), world);
                    if (!world.field_73011_w.canMineBlock(entityplayer, coord.getPos())) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
                    }
                    if (!entityplayer.func_70093_af()) {
                        if (!entityplayer.func_175151_a(coord.getPos(), pos.field_178784_b, itemstack)) {
                            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
                        }
                        final FluidStack fluid = MekanismUtils.getFluid(world, coord, false);
                        if (fluid != null && (this.getFluidStack(itemstack) == null || this.getFluidStack(itemstack).isFluidEqual(fluid))) {
                            final int needed = this.getCapacity(itemstack) - ((this.getFluidStack(itemstack) != null) ? this.getFluidStack(itemstack).amount : 0);
                            if (fluid.amount > needed) {
                                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
                            }
                            if (this.getFluidStack(itemstack) == null) {
                                this.setFluidStack(fluid, itemstack);
                            }
                            else {
                                final FluidStack fluidStack;
                                final FluidStack newStack = fluidStack = this.getFluidStack(itemstack);
                                fluidStack.amount += fluid.amount;
                                this.setFluidStack(newStack, itemstack);
                            }
                            world.func_175698_g(coord.getPos());
                        }
                    }
                    else {
                        final FluidStack stored = this.getFluidStack(itemstack);
                        if (stored == null || stored.amount < 1000) {
                            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
                        }
                        final Coord4D trans = coord.offset(pos.field_178784_b);
                        if (!entityplayer.func_175151_a(trans.getPos(), pos.field_178784_b, itemstack)) {
                            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
                        }
                        if (this.tryPlaceContainedLiquid(world, itemstack, trans.getPos()) && !entityplayer.field_71075_bZ.field_75098_d) {
                            final FluidStack copy;
                            final FluidStack newStack = copy = stored.copy();
                            copy.amount -= 1000;
                            this.setFluidStack((newStack.amount > 0) ? newStack : null, itemstack);
                        }
                    }
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
            }
            SecurityUtils.displayNoAccess(entityplayer);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
    }
    
    public int getRecipeType(final ItemStack itemStack) {
        if (itemStack.func_77978_p() == null) {
            return 0;
        }
        return itemStack.func_77978_p().func_74762_e("recipeType");
    }
    
    @Nullable
    public RecipeType getRecipeTypeOrNull(final ItemStack itemStack) {
        final int recipeType = this.getRecipeType(itemStack);
        if (recipeType < RecipeType.values().length) {
            return RecipeType.values()[recipeType];
        }
        return null;
    }
    
    public void setRecipeType(final int type, final ItemStack itemStack) {
        if (itemStack.func_77978_p() == null) {
            itemStack.func_77982_d(new NBTTagCompound());
        }
        itemStack.func_77978_p().func_74768_a("recipeType", type);
    }
    
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (data[0] instanceof ItemStack) {
            ItemDataUtils.setList((ItemStack)data[0], "Items", nbtTags);
        }
    }
    
    public NBTTagList getInventory(final Object... data) {
        if (data[0] instanceof ItemStack) {
            return ItemDataUtils.getList((ItemStack)data[0], "Items");
        }
        return null;
    }
    
    public void setFluidStack(final FluidStack fluidStack, final Object... data) {
        if (data[0] instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)data[0];
            if (fluidStack == null || fluidStack.amount == 0) {
                ItemDataUtils.removeData(itemStack, "fluidTank");
            }
            else {
                ItemDataUtils.setCompound(itemStack, "fluidTank", fluidStack.writeToNBT(new NBTTagCompound()));
            }
        }
    }
    
    public FluidStack getFluidStack(final Object... data) {
        if (!(data[0] instanceof ItemStack)) {
            return null;
        }
        final ItemStack itemStack = (ItemStack)data[0];
        if (!ItemDataUtils.hasData(itemStack, "fluidTank")) {
            return null;
        }
        return FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "fluidTank"));
    }
    
    public boolean hasTank(final Object... data) {
        if (!(data[0] instanceof ItemStack) || !(((ItemStack)data[0]).func_77973_b() instanceof ISustainedTank)) {
            return false;
        }
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get((ItemStack)data[0]);
        return type == BlockStateMachine.MachineType.ELECTRIC_PUMP || type == BlockStateMachine.MachineType.FLUID_TANK || type == BlockStateMachine.MachineType.FLUIDIC_PLENISHER;
    }
    
    public void setBucketMode(final ItemStack itemStack, final boolean bucketMode) {
        ItemDataUtils.setBoolean(itemStack, "bucketMode", bucketMode);
    }
    
    public boolean getBucketMode(final ItemStack itemStack) {
        return ItemDataUtils.getBoolean(itemStack, "bucketMode");
    }
    
    public double getEnergy(final ItemStack itemStack) {
        if (!BlockStateMachine.MachineType.get(itemStack).isElectric) {
            return 0.0;
        }
        return ItemDataUtils.getDouble(itemStack, "energyStored");
    }
    
    public void setEnergy(final ItemStack itemStack, final double amount) {
        if (!BlockStateMachine.MachineType.get(itemStack).isElectric) {
            return;
        }
        ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
    }
    
    public double getMaxEnergy(final ItemStack itemStack) {
        final BlockStateMachine.MachineType machineType = BlockStateMachine.MachineType.get(Block.func_149634_a(itemStack.func_77973_b()), itemStack.func_77952_i());
        if (machineType.isFactory()) {
            final RecipeType recipeType = this.getRecipeTypeOrNull(itemStack);
            final int tierProcess = machineType.factoryTier.processes;
            final double baseMaxEnergy = tierProcess * ((recipeType == null) ? 1.0 : Math.max(0.5 * recipeType.getEnergyStorage(), recipeType.getEnergyUsage()));
            return MekanismUtils.getMaxEnergy(itemStack, baseMaxEnergy);
        }
        return MekanismUtils.getMaxEnergy(itemStack, machineType.getStorage());
    }
    
    public double getMaxTransfer(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) * 0.005;
    }
    
    public boolean canReceive(final ItemStack itemStack) {
        return BlockStateMachine.MachineType.get(itemStack).isElectric;
    }
    
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canReceive(theItem)) {
            final double energyNeeded = this.getMaxEnergy(theItem) - this.getEnergy(theItem);
            final double toReceive = Math.min(RFIntegration.fromRF(energy), energyNeeded);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) + toReceive);
            }
            return RFIntegration.toRF(toReceive);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canSend(theItem)) {
            final double energyRemaining = this.getEnergy(theItem);
            final double toSend = Math.min(RFIntegration.fromRF(energy), energyRemaining);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) - toSend);
            }
            return RFIntegration.toRF(toSend);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getEnergy(theItem));
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getMaxEnergy(theItem));
    }
    
    @Optional.Method(modid = "ic2")
    public IElectricItemManager getManager(final ItemStack itemStack) {
        return (IElectricItemManager)IC2ItemManager.getManager(this);
    }
    
    public FluidStack getFluid(final ItemStack container) {
        return this.getFluidStack(container);
    }
    
    public int getCapacity(final ItemStack container) {
        return FluidTankTier.values()[this.getBaseTier(container).ordinal()].getStorage();
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (BlockStateMachine.MachineType.get(container) != BlockStateMachine.MachineType.FLUID_TANK || resource == null) {
            return 0;
        }
        if (this.getBaseTier(container) == BaseTier.CREATIVE) {
            this.setFluidStack(PipeUtils.copy(resource, Integer.MAX_VALUE), container);
            return resource.amount;
        }
        final FluidStack stored = this.getFluidStack(container);
        if (stored != null && stored.getFluid() != resource.getFluid()) {
            return 0;
        }
        int toFill;
        if (stored == null) {
            toFill = Math.min(resource.amount, this.getCapacity(container));
        }
        else {
            toFill = Math.min(resource.amount, this.getCapacity(container) - stored.amount);
        }
        if (doFill) {
            final int fillAmount = toFill + ((stored == null) ? 0 : stored.amount);
            this.setFluidStack(PipeUtils.copy(resource, fillAmount), container);
        }
        return toFill;
    }
    
    public FluidStack drain(final ItemStack container, final int maxDrain, final boolean doDrain) {
        if (BlockStateMachine.MachineType.get(container) == BlockStateMachine.MachineType.FLUID_TANK) {
            final FluidStack stored = this.getFluidStack(container);
            if (stored != null) {
                final FluidStack toDrain = PipeUtils.copy(stored, Math.min(stored.amount, maxDrain));
                if (doDrain && this.getBaseTier(container) != BaseTier.CREATIVE) {
                    final FluidStack fluidStack = stored;
                    fluidStack.amount -= toDrain.amount;
                    this.setFluidStack((stored.amount > 0) ? stored : null, container);
                }
                return toDrain;
            }
        }
        return null;
    }
    
    public BaseTier getBaseTier(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return BaseTier.BASIC;
        }
        return BaseTier.values()[itemstack.func_77978_p().func_74762_e("tier")];
    }
    
    public void setBaseTier(final ItemStack itemstack, final BaseTier tier) {
        if (!itemstack.func_77942_o()) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        itemstack.func_77978_p().func_74768_a("tier", tier.ordinal());
    }
    
    public UUID getOwnerUUID(final ItemStack stack) {
        if (ItemDataUtils.hasData(stack, "ownerUUID")) {
            return UUID.fromString(ItemDataUtils.getString(stack, "ownerUUID"));
        }
        return null;
    }
    
    public void setOwnerUUID(final ItemStack stack, final UUID owner) {
        if (owner == null) {
            ItemDataUtils.removeData(stack, "ownerUUID");
            return;
        }
        ItemDataUtils.setString(stack, "ownerUUID", owner.toString());
    }
    
    public ISecurityTile.SecurityMode getSecurity(final ItemStack stack) {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return ISecurityTile.SecurityMode.PUBLIC;
        }
        return ISecurityTile.SecurityMode.values()[ItemDataUtils.getInt(stack, "security")];
    }
    
    public void setSecurity(final ItemStack stack, final ISecurityTile.SecurityMode mode) {
        ItemDataUtils.setInt(stack, "security", mode.ordinal());
    }
    
    public boolean hasSecurity(final ItemStack stack) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(stack);
        return type != BlockStateMachine.MachineType.LASER && type != BlockStateMachine.MachineType.CHARGEPAD && type != BlockStateMachine.MachineType.TELEPORTER && type != BlockStateMachine.MachineType.QUANTUM_ENTANGLOPORTER;
    }
    
    public boolean hasOwner(final ItemStack stack) {
        return this.hasSecurity(stack);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ItemCapabilityWrapper(stack, new ItemCapabilityWrapper.ItemCapability[] { new TeslaItemWrapper(), new ForgeEnergyItemWrapper(), new FluidItemWrapper() }) {
            @Override
            public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                    return BlockStateMachine.MachineType.get(this.itemStack) == BlockStateMachine.MachineType.FLUID_TANK;
                }
                return super.hasCapability(capability, facing);
            }
        };
    }
    
    public void handlePacketData(final ItemStack stack, final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer() && BlockStateMachine.MachineType.get(stack) == BlockStateMachine.MachineType.FLUID_TANK) {
            final boolean state = dataStream.readBoolean();
            this.setBucketMode(stack, state);
        }
    }
}
