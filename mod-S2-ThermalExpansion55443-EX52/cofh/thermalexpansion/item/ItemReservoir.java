// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import cofh.core.util.helpers.ColorHelper;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalexpansion.render.item.ModelReservoir;
import codechicken.lib.model.bakery.generation.IBakery;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.core.util.capabilities.FluidContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.nbt.NBTBase;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.stats.StatList;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.RayTracer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.init.Items;
import com.google.common.collect.Iterables;
import cofh.core.util.helpers.BaublesHelper;
import cofh.core.util.CoreUtils;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.common.Optional;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.api.item.IMultiModeItem;
import cofh.api.fluid.IFluidContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IColorableItem;
import baubles.api.IBauble;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class ItemReservoir extends ItemMulti implements IInitializer, IBauble, IColorableItem, IEnchantableItem, IFluidContainerItem, IMultiModeItem, IBakeryProvider
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int BUCKET_FILL = 0;
    public static final int BUCKET_EMPTY = 1;
    public static final int CAPACITY_BASE = 10000;
    public static final int CREATIVE = 32000;
    public static final int[] CAPACITY;
    public static boolean enable;
    public static ItemStack reservoirBasic;
    public static ItemStack reservoirHardened;
    public static ItemStack reservoirReinforced;
    public static ItemStack reservoirSignalum;
    public static ItemStack reservoirResonant;
    public static ItemStack reservoirCreative;
    
    public ItemReservoir() {
        super("thermalexpansion");
        this.func_77655_b("reservoir");
        this.func_77637_a(ThermalExpansion.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.reservoir.a.0"));
        tooltip.add(StringHelper.localizeFormat("info.thermalexpansion.reservoir.a." + (this.getMode(stack) + 1), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        if (this.isActive(stack)) {
            tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.reservoir.d.2"));
            tooltip.add(StringHelper.getDeactivationText("info.thermalexpansion.reservoir.c.1"));
        }
        else {
            tooltip.add(StringHelper.getActivationText("info.thermalexpansion.reservoir.c.0"));
        }
        tooltip.add(StringHelper.localizeFormat("info.thermalexpansion.reservoir.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null) {
            final String color = fluid.getFluid().getRarity().field_77937_e.toString();
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + color + fluid.getFluid().getLocalizedName(fluid) + "§7");
            if (isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": " + StringHelper.formatNumber((long)fluid.amount) + " / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + StringHelper.localize("info.cofh.empty"));
            if (isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": 0 / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemReservoir.enable && this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    items.add((Object)new ItemStack((Item)this, 1, metadata));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)new ItemStack((Item)this, 1, metadata));
                }
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (ServerHelper.isClientWorld(world) || CoreUtils.isFakePlayer(entity) || !this.isActive(stack)) {
            return;
        }
        final Iterable<ItemStack> equipment = Iterables.concat(entity.func_184209_aF(), BaublesHelper.getBaubles(entity));
        for (final ItemStack equipmentStack : equipment) {
            if (!equipmentStack.equals(stack)) {
                if (equipmentStack.func_77973_b() == Items.field_151133_ar) {
                    continue;
                }
                if (!FluidHelper.isFluidHandler(equipmentStack)) {
                    continue;
                }
                final IFluidHandlerItem handler = FluidUtil.getFluidHandler(equipmentStack);
                if (handler == null || this.getFluid(stack) == null) {
                    continue;
                }
                this.drain(stack, handler.fill(new FluidStack(this.getFluid(stack), Math.min(this.getFluidAmount(stack), 1000)), true), true);
            }
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y) && super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return ItemHelper.getItemDamage(stack) != 32000;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || !ItemHelper.areItemStacksEqualIgnoreTags(oldStack, newStack, new String[] { "Fluid" }));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !isCreative(stack) && this.getFluidAmount(stack) > 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return MathHelper.clamp(1.0 - this.getFluidAmount(stack) / (double)this.getCapacity(stack), 0.0, 1.0);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, @Nonnull final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (player.func_70093_af()) {
            if (this.setActiveState(stack, !this.isActive(stack))) {
                if (this.isActive(stack)) {
                    player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.8f);
                }
                else {
                    player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.5f);
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (this.getMode(stack) == 0) {
            return this.doBucketFill(stack, world, player, hand);
        }
        if (this.getMode(stack) == 1) {
            return this.doBucketEmpty(stack, world, player, hand);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    ActionResult<ItemStack> doBucketFill(final ItemStack stack, @Nonnull final World world, @Nonnull final EntityPlayer player, @Nonnull final EnumHand hand) {
        if (this.getSpace(stack) < 1000) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        final RayTraceResult traceResult = RayTracer.retrace(player, true);
        if (traceResult == null || traceResult.field_178784_b == null || traceResult.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        final BlockPos pos = traceResult.func_178782_a();
        if (world.func_175660_a(player, pos) && player.func_175151_a(pos, traceResult.field_178784_b, stack)) {
            final FluidActionResult result = FluidUtil.tryPickUpFluid(stack, player, world, pos, traceResult.field_178784_b);
            if (result.isSuccess() && !player.field_71075_bZ.field_75098_d) {
                player.func_71029_a(StatList.func_188057_b((Item)this));
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)result.getResult());
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    ActionResult<ItemStack> doBucketEmpty(final ItemStack stack, @Nonnull final World world, @Nonnull final EntityPlayer player, @Nonnull final EnumHand hand) {
        if (this.getFluidAmount(stack) < 1000) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        final RayTraceResult traceResult = this.func_77621_a(world, player, false);
        if (traceResult == null || traceResult.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        final BlockPos pos = traceResult.func_178782_a();
        if (world.func_175660_a(player, pos)) {
            final BlockPos targetPos = pos.func_177972_a(traceResult.field_178784_b);
            if (player.func_175151_a(targetPos, traceResult.field_178784_b.func_176734_d(), stack)) {
                final FluidActionResult result = FluidUtil.tryPlaceFluid(player, world, targetPos, stack, new FluidStack(this.getFluid(stack), 1000));
                if (result.isSuccess() && !player.field_71075_bZ.field_75098_d) {
                    player.func_71029_a(StatList.func_188057_b((Item)this));
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)result.getResult());
                }
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    public boolean setActiveState(final ItemStack stack, final boolean state) {
        if (this.getFluid(stack) != null) {
            stack.func_77978_p().func_74757_a("Active", state);
            return true;
        }
        stack.func_77978_p().func_74757_a("Active", false);
        return false;
    }
    
    public int getFluidAmount(final ItemStack stack) {
        final FluidStack fluid = this.getFluid(stack);
        return (fluid == null) ? 0 : fluid.amount;
    }
    
    public int getSpace(final ItemStack stack) {
        return this.getCapacity(stack) - this.getFluidAmount(stack);
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final World world = player.field_70170_p;
        if (ServerHelper.isClientWorld(world) || !this.isActive(stack)) {
            return;
        }
        final Iterable<ItemStack> equipment = Iterables.concat(player.func_184209_aF(), BaublesHelper.getBaubles((Entity)player));
        for (final ItemStack equipmentStack : equipment) {
            if (!equipmentStack.equals(stack)) {
                if (equipmentStack.func_77973_b() == Items.field_151133_ar) {
                    continue;
                }
                if (!FluidHelper.isFluidHandler(equipmentStack)) {
                    continue;
                }
                final IFluidHandlerItem handler = FluidUtil.getFluidHandler(equipmentStack);
                if (handler == null || this.getFluid(stack) == null) {
                    continue;
                }
                this.drain(stack, handler.fill(new FluidStack(this.getFluid(stack), Math.min(this.getFluidAmount(stack), 1000)), true), true);
            }
        }
    }
    
    public boolean willAutoSync(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public FluidStack getFluid(final ItemStack container) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        if (!container.func_77978_p().func_74764_b("Fluid")) {
            return null;
        }
        return FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
    }
    
    public int getCapacity(final ItemStack stack) {
        if (!ItemReservoir.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemReservoir.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        if (resource == null || resource.amount <= 0) {
            return 0;
        }
        final int capacity = this.getCapacity(container);
        if (ItemHelper.getItemDamage(container) == 32000) {
            if (doFill) {
                final NBTTagCompound fluidTag = resource.writeToNBT(new NBTTagCompound());
                fluidTag.func_74768_a("Amount", capacity - 1000);
                container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
            }
            return resource.amount;
        }
        if (!doFill) {
            if (!container.func_77978_p().func_74764_b("Fluid")) {
                return Math.min(capacity, resource.amount);
            }
            final FluidStack stack = FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
            if (stack == null) {
                return Math.min(capacity, resource.amount);
            }
            if (!stack.isFluidEqual(resource)) {
                return 0;
            }
            return Math.min(capacity - stack.amount, resource.amount);
        }
        else if (!container.func_77978_p().func_74764_b("Fluid")) {
            final NBTTagCompound fluidTag = resource.writeToNBT(new NBTTagCompound());
            if (capacity < resource.amount) {
                fluidTag.func_74768_a("Amount", capacity);
                container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
                return capacity;
            }
            fluidTag.func_74768_a("Amount", resource.amount);
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
            return resource.amount;
        }
        else {
            final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
            final FluidStack stack2 = FluidStack.loadFluidStackFromNBT(fluidTag);
            if (!stack2.isFluidEqual(resource)) {
                return 0;
            }
            int filled = capacity - stack2.amount;
            if (resource.amount < filled) {
                final FluidStack fluidStack = stack2;
                fluidStack.amount += resource.amount;
                filled = resource.amount;
            }
            else {
                stack2.amount = capacity;
            }
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)stack2.writeToNBT(fluidTag));
            return filled;
        }
    }
    
    public FluidStack drain(final ItemStack container, final int maxDrain, final boolean doDrain) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        if (!container.func_77978_p().func_74764_b("Fluid") || maxDrain == 0) {
            return null;
        }
        final FluidStack stack = FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
        if (stack == null) {
            return null;
        }
        final boolean creative = isCreative(container);
        final int drained = creative ? maxDrain : Math.min(stack.amount, maxDrain);
        if (doDrain && !creative) {
            if (maxDrain >= stack.amount) {
                container.func_77978_p().func_82580_o("Fluid");
                return stack;
            }
            final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
            fluidTag.func_74768_a("Amount", fluidTag.func_74762_e("Amount") - drained);
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
        }
        stack.amount = drained;
        return stack;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        switch (this.getMode(stack)) {
            case 0: {
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187630_M, SoundCategory.PLAYERS, 0.6f, 1.0f);
                break;
            }
            case 1: {
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187624_K, SoundCategory.PLAYERS, 0.6f, 1.0f);
                break;
            }
        }
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalexpansion.reservoir.d." + this.getMode(stack), new Object[0]));
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidContainerItemWrapper(stack, (IFluidContainerItem)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final ModelResourceLocation loc = new ModelResourceLocation(this.getRegistryName(), "inventory");
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> loc);
        ModelRegistryHelper.register(loc, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerItemKeyGenerator((Item)this, stack -> {
            final int colour = ColorHelper.hasColor0(stack) ? 1 : 0;
            final int active = this.isActive(stack) ? 1 : 0;
            final int mode = this.getMode(stack);
            String fluid_hash = "none";
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid")) {
                final FluidStack fluid = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
                if (fluid != null) {
                    fluid_hash = Integer.toString(FluidHelper.getFluidHash(fluid));
                }
            }
            return String.format("%s|%s,color0=%s,mode=%s_%s,fluid=%s", this.getRegistryName(), stack.func_77960_j(), colour, active, mode, fluid_hash);
        });
    }
    
    public IBakery getBakery() {
        return (IBakery)ModelReservoir.INSTANCE;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("reservoir"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemReservoir.reservoirBasic = this.addEntryItem(0, "standard0", ItemReservoir.CAPACITY[0], EnumRarity.COMMON);
        ItemReservoir.reservoirHardened = this.addEntryItem(1, "standard1", ItemReservoir.CAPACITY[1], EnumRarity.COMMON);
        ItemReservoir.reservoirReinforced = this.addEntryItem(2, "standard2", ItemReservoir.CAPACITY[2], EnumRarity.UNCOMMON);
        ItemReservoir.reservoirSignalum = this.addEntryItem(3, "standard3", ItemReservoir.CAPACITY[3], EnumRarity.UNCOMMON);
        ItemReservoir.reservoirResonant = this.addEntryItem(4, "standard4", ItemReservoir.CAPACITY[4], EnumRarity.RARE);
        ItemReservoir.reservoirCreative = this.addEntryItem(32000, "creative", ItemReservoir.CAPACITY[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemReservoir.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemReservoir.reservoirBasic, new Object[] { " R ", "IXI", " Y ", 'I', "ingotCopper", 'R', "ingotTin", 'X', Items.field_151133_ar, 'Y', ItemMaterial.redstoneServo });
        RecipeHelper.addShapedUpgradeRecipe(ItemReservoir.reservoirHardened, new Object[] { " R ", "IXI", " Y ", 'I', "ingotInvar", 'R', "blockGlass", 'X', ItemReservoir.reservoirBasic, 'Y', "ingotCopper" });
        RecipeHelper.addShapedUpgradeRecipe(ItemReservoir.reservoirReinforced, new Object[] { " R ", "IXI", " Y ", 'I', "ingotElectrum", 'R', "blockGlassHardened", 'X', ItemReservoir.reservoirHardened, 'Y', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(ItemReservoir.reservoirSignalum, new Object[] { " R ", "IXI", " Y ", 'I', "ingotSignalum", 'R', "dustCryotheum", 'X', ItemReservoir.reservoirReinforced, 'Y', "ingotElectrum" });
        RecipeHelper.addShapedUpgradeRecipe(ItemReservoir.reservoirResonant, new Object[] { " R ", "IXI", " Y ", 'I', "ingotEnderium", 'R', "dustPyrotheum", 'X', ItemReservoir.reservoirSignalum, 'Y', "ingotSignalum" });
        RecipeHelper.addColorRecipe(ItemReservoir.reservoirBasic, new Object[] { ItemReservoir.reservoirBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemReservoir.reservoirHardened, new Object[] { ItemReservoir.reservoirHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemReservoir.reservoirReinforced, new Object[] { ItemReservoir.reservoirReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemReservoir.reservoirSignalum, new Object[] { ItemReservoir.reservoirSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemReservoir.reservoirResonant, new Object[] { ItemReservoir.reservoirResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemReservoir.reservoirBasic, new Object[] { ItemReservoir.reservoirBasic });
        RecipeHelper.addColorRemoveRecipe(ItemReservoir.reservoirHardened, new Object[] { ItemReservoir.reservoirHardened });
        RecipeHelper.addColorRemoveRecipe(ItemReservoir.reservoirReinforced, new Object[] { ItemReservoir.reservoirReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemReservoir.reservoirSignalum, new Object[] { ItemReservoir.reservoirSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemReservoir.reservoirResonant, new Object[] { ItemReservoir.reservoirResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Reservoir";
        ItemReservoir.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        int capacity = 10000;
        final String comment = "Adjust this value to change the amount of Fluid (in mB) stored by a Basic Reservoir. This base value will scale with item level.";
        capacity = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 2000, capacity * 10, comment);
        for (int i = 0; i < ItemReservoir.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemReservoir.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int capacity) {
        ItemReservoir.typeMap.put(metadata, (Object)new TypeEntry(name, capacity));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int capacity, final EnumRarity rarity) {
        this.addEntry(metadata, name, capacity);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemReservoir.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 4, 9, 16, 25 };
        ItemReservoir.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int capacity;
        
        TypeEntry(final String name, final int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }
}
