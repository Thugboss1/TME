// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Set;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.EnumAction;
import net.minecraftforge.common.IRarity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.common.capability.provider.CapabilityProviderMorphicTool;
import thecodex6824.thaumicaugmentation.common.capability.MorphicTool;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import thaumcraft.api.items.IWarpingGear;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemMorphicTool extends ItemTABase implements IWarpingGear
{
    private static final IMorphicTool NULL_TOOL;
    
    public ItemMorphicTool() {
        super(new String[0]);
        this.func_77625_d(1);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final CapabilityProviderMorphicTool tool = new CapabilityProviderMorphicTool(new MorphicTool());
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            tool.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)tool;
    }
    
    private IMorphicTool getTool(final ItemStack stack) {
        final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        return (tool != null) ? tool : ItemMorphicTool.NULL_TOOL;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)((MorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((MorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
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
    
    public int getWarp(final ItemStack stack, final EntityPlayer player) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        if (func.func_77973_b() instanceof IWarpingGear) {
            return Math.max(((IWarpingGear)func.func_77973_b()).getWarp(func, player) - 1, 0);
        }
        return 0;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return false;
    }
    
    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
        if (oldStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            oldStack = this.getTool(oldStack).getFunctionalStack();
        }
        if (newStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            newStack = this.getTool(newStack).getFunctionalStack();
        }
        return oldStack.func_77973_b().canContinueUsing(oldStack, newStack);
    }
    
    public boolean canDestroyBlockInCreative(final World world, final BlockPos pos, final ItemStack stack, final EntityPlayer player) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().canDestroyBlockInCreative(world, pos, func, player);
    }
    
    public boolean canDisableShield(final ItemStack stack, final ItemStack shield, final EntityLivingBase entity, final EntityLivingBase attacker) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().canDisableShield(func, shield, entity, attacker);
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().canHarvestBlock(state, func);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().doesSneakBypassUse(func, world, pos, player);
    }
    
    public ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack stack, final World world, final EntityLivingBase entity) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return (ImmutableMap<String, ITimeValue>)display.func_77973_b().getAnimationParameters(display, world, entity);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return (Multimap<String, AttributeModifier>)func.func_77973_b().getAttributeModifiers(slot, func);
    }
    
    public int getDamage(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getDamage(func);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_150893_a(func, state);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getDurabilityForDisplay(func);
    }
    
    @Nullable
    public FontRenderer getFontRenderer(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return display.func_77973_b().getFontRenderer(display);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return display.func_77973_b().getForgeRarity(display);
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getHarvestLevel(func, toolClass, player, blockState);
    }
    
    public String getHighlightTip(final ItemStack stack, final String displayName) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return display.func_77973_b().getHighlightTip(display, displayName);
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return false;
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        return 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 0;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        if (display.func_190926_b()) {
            return super.func_77653_i(stack);
        }
        return display.func_77973_b().func_77653_i(display);
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return display.func_77973_b().func_77661_b(display);
    }
    
    public int getMaxDamage(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getMaxDamage(func);
    }
    
    public int func_77626_a(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_77626_a(func);
    }
    
    public int getMetadata(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getMetadata(func);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        return display.func_77973_b().func_77613_e(display);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getRGBDurabilityForDisplay(func);
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().getToolClasses(func);
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        if (display.func_190926_b()) {
            return super.func_77667_c(stack);
        }
        return display.func_77973_b().func_77667_c(display);
    }
    
    public String func_77657_g(final ItemStack stack) {
        final ItemStack display = this.getTool(stack).getDisplayStack();
        if (display.func_190926_b()) {
            return super.func_77657_g(stack);
        }
        return display.func_77973_b().func_77657_g(display);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_77636_d(func);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_77644_a(func, target, attacker);
    }
    
    public boolean isBookEnchantable(final ItemStack stack, final ItemStack book) {
        return false;
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean isDamaged(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().isDamaged(func);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public boolean isShield(final ItemStack stack, @Nullable final EntityLivingBase entity) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().isShield(func, entity);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer playerIn, final EntityLivingBase target, final EnumHand hand) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_111207_a(func, playerIn, target, hand);
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().func_179218_a(func, worldIn, state, pos, entityLiving);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        final ItemStack func = this.getTool(itemstack).getFunctionalStack();
        return func.func_77973_b().onBlockStartBreak(func, pos, player);
    }
    
    public boolean onDroppedByPlayer(final ItemStack item, final EntityPlayer player) {
        final ItemStack func = this.getTool(item).getFunctionalStack();
        return func.func_77973_b().onDroppedByPlayer(func, player);
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().onEntitySwing(entityLiving, func);
    }
    
    private static void setStackWithoutAnnoyingNoise(final EntityLivingBase entity, final EnumHand hand, final ItemStack stack) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (hand == EnumHand.MAIN_HAND) {
                player.field_71071_by.field_70462_a.set(player.field_71071_by.field_70461_c, (Object)stack);
            }
            else if (hand == EnumHand.OFF_HAND) {
                player.field_71071_by.field_184439_c.set(0, (Object)stack);
            }
        }
        else {
            entity.func_184611_a(hand, stack);
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack func = this.getTool(playerIn.func_184586_b(handIn)).getFunctionalStack();
        if (func.func_190926_b()) {
            return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
        }
        final ItemStack old = playerIn.func_184586_b(handIn);
        setStackWithoutAnnoyingNoise((EntityLivingBase)playerIn, handIn, func);
        final ActionResult<ItemStack> innerResult = (ActionResult<ItemStack>)func.func_77973_b().func_77659_a(worldIn, playerIn, handIn);
        ((IMorphicTool)old.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).setFunctionalStack((ItemStack)innerResult.func_188398_b());
        final ActionResult<ItemStack> result = (ActionResult<ItemStack>)new ActionResult(innerResult.func_188397_a(), (Object)old);
        setStackWithoutAnnoyingNoise((EntityLivingBase)playerIn, handIn, old);
        if (result.func_188397_a() == EnumActionResult.SUCCESS && playerIn.func_184600_cs() != null) {
            playerIn.func_184602_cy();
            playerIn.func_184598_c(playerIn.func_184600_cs());
        }
        return result;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack func = this.getTool(player.func_184586_b(hand)).getFunctionalStack();
        if (func.func_190926_b()) {
            return super.func_180614_a(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
        }
        final ItemStack old = player.func_184586_b(hand);
        setStackWithoutAnnoyingNoise((EntityLivingBase)player, hand, func);
        final EnumActionResult result = func.func_77973_b().func_180614_a(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
        ((IMorphicTool)old.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).setFunctionalStack(player.func_184586_b(hand));
        setStackWithoutAnnoyingNoise((EntityLivingBase)player, hand, old);
        return result;
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        final ItemStack ret = func.func_77973_b().func_77654_b(func, worldIn, entityLiving);
        ((IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).setFunctionalStack(ret);
        return stack;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack func = this.getTool(player.func_184586_b(hand)).getFunctionalStack();
        if (func.func_190926_b()) {
            return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
        }
        final ItemStack old = player.func_184586_b(hand);
        setStackWithoutAnnoyingNoise((EntityLivingBase)player, hand, func);
        final EnumActionResult result = func.func_77973_b().onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
        ((IMorphicTool)old.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).setFunctionalStack(player.func_184586_b(hand));
        setStackWithoutAnnoyingNoise((EntityLivingBase)player, hand, old);
        return result;
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving, final int timeLeft) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        func.func_77973_b().func_77615_a(func, worldIn, entityLiving, timeLeft);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        func.func_77973_b().func_77663_a(func, worldIn, entityIn, itemSlot, isSelected);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        func.func_77973_b().onUsingTick(func, player, count);
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().onLeftClickEntity(func, player, entity);
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        if (trace.length < 4 || (!trace[3].getClassName().equals("net.minecraft.server.management.PlayerInteractionManager") && !trace[3].getClassName().equals("net.minecraft.client.multiplayer.PlayerControllerMP"))) {
            final ItemStack func = this.getTool(stack).getFunctionalStack();
            func.func_77973_b().setDamage(func, damage);
        }
    }
    
    public boolean shouldCauseBlockBreakReset(ItemStack oldStack, ItemStack newStack) {
        if (oldStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            oldStack = this.getTool(oldStack).getFunctionalStack();
        }
        if (newStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            newStack = this.getTool(newStack).getFunctionalStack();
        }
        return oldStack.func_77973_b().shouldCauseBlockBreakReset(oldStack, newStack);
    }
    
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, final boolean slotChanged) {
        if (oldStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            oldStack = this.getTool(oldStack).getFunctionalStack();
        }
        if (newStack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
            newStack = this.getTool(newStack).getFunctionalStack();
        }
        return oldStack.func_77973_b().shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        return func.func_77973_b().showDurabilityBar(func);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final ItemStack func = this.getTool(stack).getFunctionalStack();
        func.func_77973_b().func_77624_a(func, worldIn, (List)tooltip, flagIn);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("ta_special:morphic_tool", "inventory"));
    }
    
    static {
        NULL_TOOL = new MorphicTool() {
            @Override
            public NBTTagCompound serializeNBT() {
                return null;
            }
            
            @Override
            public void deserializeNBT(final NBTTagCompound nbt) {
            }
            
            @Override
            public void setFunctionalStack(final ItemStack stack) {
            }
            
            @Override
            public void setDisplayStack(final ItemStack stack) {
            }
            
            @Override
            public ItemStack getFunctionalStack() {
                return ItemStack.field_190927_a;
            }
            
            @Override
            public ItemStack getDisplayStack() {
                return ItemStack.field_190927_a;
            }
        };
    }
}
