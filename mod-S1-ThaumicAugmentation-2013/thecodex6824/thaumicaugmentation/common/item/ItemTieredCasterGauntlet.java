// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.SideOnly;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.api.event.CastEvent;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import net.minecraft.util.ActionResult;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectExchangeCompat;
import thaumcraft.common.items.casters.foci.FocusEffectExchange;
import java.lang.reflect.InvocationTargetException;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import thaumcraft.common.lib.utils.BlockUtils;
import net.minecraft.world.IBlockAccess;
import thaumcraft.api.casters.CasterTriggerRegistry;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import thaumcraft.api.casters.IInteractWithCaster;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import thaumcraft.common.world.aura.AuraChunk;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumcraft.common.lib.network.misc.PacketAuraToClient;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thaumcraft.common.world.aura.AuraHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.EnumAction;
import thaumcraft.api.casters.IFocusBlockPicker;
import thaumcraft.api.casters.FocusEngine;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.FocusPackage;
import thaumcraft.api.casters.IFocusElement;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import thaumcraft.common.items.casters.ItemFocus;
import thaumcraft.api.casters.ICaster;
import net.minecraft.item.Item;
import thaumcraft.common.items.casters.CasterManager;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import java.util.TreeMap;
import thaumcraft.api.aura.AuraHelper;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import thaumcraft.api.items.IWarpingGear;
import thecodex6824.thaumicaugmentation.api.item.ITieredCaster;
import thecodex6824.thaumicaugmentation.api.item.IDyeableItem;
import thaumcraft.api.items.IArchitect;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemTieredCasterGauntlet extends ItemTABase implements IArchitect, IDyeableItem, ITieredCaster, IWarpingGear
{
    protected static final DecimalFormat VIS_FORMATTER;
    protected static final Method CASTER_IS_ON_COOLDOWN;
    protected static final float EPSILON = 1.0E-5f;
    
    public ItemTieredCasterGauntlet() {
        super(new String[] { "thaumium", "void" });
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("thaumicaugmentation", "focus"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                return ItemTieredCasterGauntlet.this.isStoringFocus(stack) ? 1.0f : 0.0f;
            }
        });
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final SimpleCapabilityProvider<IAugmentableItem> provider = new SimpleCapabilityProvider<IAugmentableItem>(new AugmentableItem(3), CapabilityAugmentableItem.AUGMENTABLE_ITEM);
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    public boolean consumeVis(final ItemStack stack, final EntityPlayer user, float amount, final boolean crafting, final boolean simulate) {
        if (stack.func_77960_j() == 0 || TAConfig.voidseerArea.getValue() <= 1) {
            if (amount <= AuraHelper.getVis(user.func_130014_f_(), user.func_180425_c())) {
                amount -= AuraHelper.drainVis(user.func_130014_f_(), user.func_180425_c(), amount, simulate);
                return amount <= 1.0E-5f;
            }
            return false;
        }
        else {
            final int voidseerArea = TAConfig.voidseerArea.getValue();
            float totalVis = 0.0f;
            final TreeMap<Float, BlockPos> visAmounts = new TreeMap<Float, BlockPos>((f1, f2) -> Float.compare(f1, f2));
            for (int x = -voidseerArea / 2; x < (int)Math.ceil(voidseerArea / 2.0); ++x) {
                for (int z = -voidseerArea / 2; z < (int)Math.ceil(voidseerArea / 2.0); ++z) {
                    final BlockPos loc = user.func_180425_c().func_177982_a(x * 16, 0, z * 16);
                    if (user.func_130014_f_().func_175668_a(loc, true)) {
                        final float vis = AuraHelper.getVis(user.func_130014_f_(), loc);
                        totalVis += vis;
                        visAmounts.put(vis, loc);
                    }
                }
            }
            if (totalVis >= amount) {
                float step = amount / visAmounts.size();
                float drawn = 0.0f;
                int index = 0;
                for (final Map.Entry<Float, BlockPos> entry : visAmounts.entrySet()) {
                    final float actuallyDrawn = AuraHelper.drainVis(user.func_130014_f_(), (BlockPos)entry.getValue(), step, false);
                    drawn += actuallyDrawn;
                    if (actuallyDrawn < step) {
                        step = (amount - drawn) / (visAmounts.size() - (index + 1));
                    }
                    ++index;
                }
                return Math.abs(drawn - amount) <= 1.0E-5f;
            }
            return false;
        }
    }
    
    public float getConsumptionModifier(final ItemStack stack, final EntityPlayer user, final boolean crafting) {
        float baseModifier = 1.0f;
        if (user != null) {
            baseModifier -= CasterManager.getTotalVisDiscount(user);
        }
        if (stack.func_77973_b() == this) {
            baseModifier -= this.getCasterVisDiscount(stack);
        }
        return Math.max(baseModifier, 0.1f);
    }
    
    public Item getFocus(final ItemStack stack) {
        final ItemStack focusStack = this.getFocusStack(stack);
        if (focusStack != null && !focusStack.func_190926_b()) {
            return focusStack.func_77973_b();
        }
        return null;
    }
    
    public ItemStack getFocusStack(final ItemStack stack) {
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("storedFocus")) {
            return new ItemStack(stack.func_77978_p().func_74775_l("storedFocus"));
        }
        return null;
    }
    
    protected boolean isStoringFocus(final ItemStack stack) {
        return stack.func_77973_b() instanceof ICaster && ((ICaster)stack.func_77973_b()).getFocus(stack) instanceof ItemFocus;
    }
    
    public void setFocus(final ItemStack stack, final ItemStack focus) {
        if (focus == null || focus.func_190926_b()) {
            stack.func_77978_p().func_82580_o("storedFocus");
        }
        else {
            stack.func_77983_a("storedFocus", (NBTBase)focus.func_77955_b(new NBTTagCompound()));
        }
    }
    
    public float getCasterVisDiscount(final ItemStack stack) {
        if (stack.func_77973_b() != this) {
            return 0.0f;
        }
        switch (stack.func_77960_j()) {
            case 0: {
                return (float)TAConfig.gauntletVisDiscounts.getValue()[0];
            }
            case 1: {
                return (float)TAConfig.gauntletVisDiscounts.getValue()[1];
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public float getCasterCooldownModifier(final ItemStack stack) {
        if (stack.func_77973_b() != this) {
            return 1.0f;
        }
        switch (stack.func_77960_j()) {
            case 0: {
                return (float)TAConfig.gauntletCooldownModifiers.getValue()[0];
            }
            case 1: {
                return (float)TAConfig.gauntletCooldownModifiers.getValue()[1];
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public ArrayList<BlockPos> getArchitectBlocks(final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        if (this.isStoringFocus(stack)) {
            final FocusPackage fPackage = ItemFocus.getPackage(this.getFocusStack(stack));
            if (fPackage != null) {
                for (final IFocusElement element : fPackage.nodes) {
                    if (element instanceof IArchitect) {
                        return ((IArchitect)element).getArchitectBlocks(stack, world, pos, side, player);
                    }
                }
            }
        }
        return null;
    }
    
    public RayTraceResult getArchitectMOP(final ItemStack stack, final World world, final EntityLivingBase user) {
        if (this.isStoringFocus(stack)) {
            final FocusPackage fPackage = ItemFocus.getPackage(this.getFocusStack(stack));
            if (fPackage != null && FocusEngine.doesPackageContainElement(fPackage, "thaumcraft.PLAN")) {
                return ((IArchitect)FocusEngine.getElement("thaumcraft.PLAN")).getArchitectMOP(stack, world, user);
            }
        }
        return null;
    }
    
    public ItemStack getPickedBlock(final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack ret = null;
        if (this.isStoringFocus(stack)) {
            final ItemStack focus = this.getFocusStack(stack);
            final FocusPackage fPackage = ItemFocus.getPackage(focus);
            if (fPackage != null && focus.func_77942_o() && focus.func_77978_p().func_150297_b("pickedBlock", 10)) {
                for (final IFocusElement element : fPackage.nodes) {
                    if (element instanceof IFocusBlockPicker) {
                        ret = ItemStack.field_190927_a;
                        try {
                            ret = new ItemStack(focus.func_77978_p().func_74775_l("pickedBlock"));
                        }
                        catch (final Exception ex) {}
                    }
                }
            }
        }
        return ret;
    }
    
    public boolean showAxis(final ItemStack stack, final World world, final EntityPlayer player, final EnumFacing side, final IArchitect.EnumAxis axis) {
        if (this.isStoringFocus(stack)) {
            final FocusPackage fPackage = ItemFocus.getPackage(this.getFocusStack(stack));
            if (fPackage != null) {
                for (final IFocusElement element : fPackage.nodes) {
                    if (element instanceof IArchitect) {
                        return ((IArchitect)element).showAxis(stack, world, player, side, axis);
                    }
                }
            }
        }
        return false;
    }
    
    public int getWarp(final ItemStack stack, final EntityPlayer player) {
        return (stack.func_77973_b() == this && stack.func_77960_j() == 1) ? 2 : 0;
    }
    
    public int getDefaultDyedColorForMeta(final int meta) {
        return (meta < TAConfig.defaultGauntletColors.getValue().length) ? TAConfig.defaultGauntletColors.getValue()[meta] : 0;
    }
    
    public int getDyedColor(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (stack.func_77978_p().func_150297_b("color", 3)) {
            return stack.func_77978_p().func_74762_e("color");
        }
        stack.func_77978_p().func_74768_a("color", this.getDefaultDyedColorForMeta(stack.func_77960_j()));
        return stack.func_77978_p().func_74762_e("color");
    }
    
    public void setDyedColor(final ItemStack stack, final int color) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("color", color);
    }
    
    public boolean useBlockHighlight(final ItemStack stack) {
        return false;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        if (oldStack.func_77973_b() instanceof ICaster && newStack.func_77973_b() instanceof ICaster && this.isStoringFocus(oldStack) && this.isStoringFocus(newStack)) {
            final ItemStack oldFocus = ((ICaster)oldStack.func_77973_b()).getFocusStack(oldStack);
            final ItemStack newFocus = ((ICaster)newStack.func_77973_b()).getFocusStack(newStack);
            return (oldFocus == null && newFocus != null) || (oldFocus != null && newFocus == null) || (oldFocus != null && newFocus != null && ((ItemFocus)oldFocus.func_77973_b()).getSortingHelper(oldFocus).hashCode() != ((ItemFocus)newFocus.func_77973_b()).getSortingHelper(newFocus).hashCode());
        }
        return oldStack.func_77973_b() != newStack.func_77973_b() || oldStack.func_77960_j() != newStack.func_77960_j();
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                return TAMaterials.RARITY_ARCANE;
            }
            case 1: {
                return TAMaterials.RARITY_ELDRITCH;
            }
            default: {
                return TAMaterials.RARITY_ARCANE;
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity.field_70173_aa % 10 == 0 && entity instanceof EntityPlayerMP) {
            for (final ItemStack held : entity.func_184214_aD()) {
                if (held != null && !held.func_190926_b() && held.func_77973_b() instanceof ICaster) {
                    final AuraChunk chunk = AuraHandler.getAuraChunk(world.field_73011_w.getDimension(), entity.field_70176_ah, entity.field_70164_aj);
                    if (chunk == null) {
                        continue;
                    }
                    TANetwork.INSTANCE.sendTo((IMessage)new PacketAuraToClient(chunk), (EntityPlayerMP)entity);
                }
            }
        }
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof IInteractWithCaster && ((IInteractWithCaster)state.func_177230_c()).onCasterRightClick(world, stack, player, pos, side, hand)) {
            return EnumActionResult.SUCCESS;
        }
        if (state.func_177230_c() == Blocks.field_150383_bp && (int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) > 0 && this.getDyedColor(stack) != this.getDefaultDyedColorForMeta(stack.func_77960_j())) {
            this.setDyedColor(stack, this.getDefaultDyedColorForMeta(stack.func_77960_j()));
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)((int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) - 1)));
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187624_K, SoundCategory.BLOCKS, 0.5f, 1.0f);
            return EnumActionResult.SUCCESS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IInteractWithCaster && ((IInteractWithCaster)tile).onCasterRightClick(world, stack, player, pos, side, hand)) {
            return EnumActionResult.SUCCESS;
        }
        if (CasterTriggerRegistry.hasTrigger(state)) {
            return CasterTriggerRegistry.performTrigger(world, stack, player, pos, side, state) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (this.isStoringFocus(stack)) {
            final ItemStack focus = this.getFocusStack(stack);
            final FocusPackage fPackage = ItemFocus.getPackage(focus);
            if (fPackage != null) {
                for (final IFocusElement element : fPackage.nodes) {
                    if (element instanceof IFocusBlockPicker && player.func_70093_af() && world.func_175625_s(pos) == null) {
                        if (!world.field_72995_K) {
                            ItemStack toStore = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
                            try {
                                if (!state.func_177230_c().isAir(state, (IBlockAccess)world, pos)) {
                                    final ItemStack toCopy = BlockUtils.getSilkTouchDrop(state);
                                    if (toCopy != null && !toCopy.func_190926_b()) {
                                        toStore = toCopy.func_77946_l();
                                    }
                                }
                            }
                            catch (final Exception ex) {}
                            focus.func_77978_p().func_74782_a("pickedBlock", (NBTBase)toStore.func_77955_b(new NBTTagCompound()));
                            return EnumActionResult.SUCCESS;
                        }
                        player.func_184609_a(hand);
                        return EnumActionResult.PASS;
                    }
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    protected boolean isCasterOnCooldown(final EntityLivingBase entity) {
        try {
            return (boolean)ItemTieredCasterGauntlet.CASTER_IS_ON_COOLDOWN.invoke(null, entity);
        }
        catch (final InvocationTargetException | IllegalAccessException ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to invoke Thaumcraft's CasterManager#isOnCooldown", true);
            return true;
        }
    }
    
    protected void fixFoci(final FocusPackage p) {
        for (int i = 0; i < p.nodes.size(); ++i) {
            if (p.nodes.get(i).getClass().equals(FocusEffectExchange.class)) {
                p.nodes.set(i, new FocusEffectExchangeCompat(p.nodes.get(i)));
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack caster = player.func_184586_b(hand);
        if (!this.isStoringFocus(caster) || this.isCasterOnCooldown((EntityLivingBase)player)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ItemStack focus = this.getFocusStack(caster);
        final FocusPackage core = ItemFocus.getPackage(focus).copy((EntityLivingBase)player);
        if (player.func_70093_af()) {
            for (final IFocusElement element : core.nodes) {
                if (element instanceof IFocusBlockPicker && player.func_70093_af()) {
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)caster);
                }
            }
        }
        final float visCost = ((ItemFocus)focus.func_77973_b()).getVisCost(focus) * this.getConsumptionModifier(caster, player, false);
        final CastEvent.Pre preEvent = new CastEvent.Pre((EntityLivingBase)player, caster, new FocusWrapper(core, (int)(((ItemFocus)focus.func_77973_b()).getActivationTime(focus) * this.getCasterCooldownModifier(caster)), visCost));
        MinecraftForge.EVENT_BUS.post((Event)preEvent);
        if (world.field_72995_K) {
            CasterManager.setCooldown((EntityLivingBase)player, preEvent.getFocus().getCooldown());
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)caster);
        }
        if (!preEvent.isCanceled() && this.consumeVis(caster, player, preEvent.getFocus().getVisCost(), false, false)) {
            this.fixFoci(core);
            FocusEngine.castFocusPackage((EntityLivingBase)player, core, true);
            CasterManager.setCooldown((EntityLivingBase)player, preEvent.getFocus().getCooldown());
            MinecraftForge.EVENT_BUS.post((Event)new CastEvent.Post((EntityLivingBase)player, caster, preEvent.getFocus()));
            player.func_184609_a(hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)caster);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)caster);
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
            }
            if (nbt.func_150297_b("item", 10)) {
                stack.func_77982_d(nbt.func_74775_l("item"));
            }
            else if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                nbt.func_82580_o("cap");
                if (!nbt.func_82582_d()) {
                    stack.func_77982_d(nbt);
                }
            }
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)nbt.func_74775_l("cap"));
            }
        }
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            if (this.subItemNames.length > 0) {
                for (int i = 0; i < this.subItemNames.length; ++i) {
                    final ItemStack toAdd = new ItemStack((Item)this, 1, i);
                    toAdd.func_77982_d(new NBTTagCompound());
                    this.setDyedColor(toAdd, this.getDefaultDyedColorForMeta(i));
                    if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                        toAdd.func_77978_p().func_74782_a("cap", (NBTBase)((AugmentableItem)toAdd.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).serializeNBT());
                    }
                    items.add((Object)toAdd);
                }
            }
            else {
                super.func_150895_a(tab, items);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final int color = this.getDyedColor(stack);
        if (color != this.getDefaultDyedColorForMeta(stack.func_77960_j())) {
            if (flag.func_194127_a()) {
                tooltip.add(new TextComponentTranslation("item.color", new Object[] { TextFormatting.GRAY + String.format("#%06X", color) }).func_150254_d());
            }
            else {
                tooltip.add(TextFormatting.ITALIC + new TextComponentTranslation("item.dyed", new Object[0]).func_150254_d());
            }
        }
        if (this.isStoringFocus(stack)) {
            final ItemStack focus = this.getFocusStack(stack);
            final float visCost = ((ItemFocus)focus.func_77973_b()).getVisCost(focus);
            if (visCost > 0.0f) {
                tooltip.add(TextFormatting.ITALIC + "" + TextFormatting.AQUA + new TextComponentTranslation("tc.vis.cost", new Object[0]).func_150254_d() + " " + TextFormatting.RESET + ItemTieredCasterGauntlet.VIS_FORMATTER.format(visCost) + " " + new TextComponentTranslation("item.Focus.cost1", new Object[0]).func_150254_d());
            }
            tooltip.add(TextFormatting.BOLD + "" + TextFormatting.ITALIC + "" + TextFormatting.GREEN + focus.func_82833_r());
            ((ItemFocus)focus.func_77973_b()).addFocusInformation(focus, world, (List)tooltip, flag);
        }
    }
    
    static {
        VIS_FORMATTER = new DecimalFormat("#######.#");
        Method cooldown = null;
        try {
            cooldown = CasterManager.class.getDeclaredMethod("isOnCooldown", EntityLivingBase.class);
            cooldown.setAccessible(true);
        }
        catch (final Exception ex) {
            ThaumicAugmentation.getLogger().error("Failed to access Thaumcraft's CasterManager#isOnCooldown");
            throw new RuntimeException(ex);
        }
        CASTER_IS_ON_COOLDOWN = cooldown;
    }
}
