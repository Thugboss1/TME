// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import java.util.HashSet;
import com.google.common.collect.ImmutableSet;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraft.util.ActionResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxProvider;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxReceiver;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.common.IESaveData;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.common.util.RotationUtil;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.advancements.IEAdvancements;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.enchantment.EnchantmentDurability;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.Utils;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.ITool;

public class ItemIETool extends ItemIEBase implements ITool, IEItemInterfaces.IGuiItem, IEItemInterfaces.IItemDamageableIE
{
    public static final int HAMMER_META = 0;
    public static final int CUTTER_META = 1;
    public static final int VOLTMETER_META = 2;
    public static final int MANUAL_META = 3;
    
    public ItemIETool() {
        super("tool", 1, new String[] { "hammer", "wirecutter", "voltmeter", "manual" });
        this.canRepair = false;
    }
    
    @Override
    public int getGuiID(final ItemStack stack) {
        return (stack.func_77960_j() == 3) ? 64 : -1;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (ItemNBTHelper.hasKey(stack, "linkingPos")) {
            final int[] link = ItemNBTHelper.getIntArray(stack, "linkingPos");
            if (link != null && link.length > 3) {
                list.add(I18n.func_135052_a("desc.immersiveengineering.info.attachedToDim", new Object[] { link[1], link[2], link[3], link[0] }));
            }
        }
        if (stack.func_77960_j() == 0) {
            if (ItemNBTHelper.hasKey(stack, "multiblockPermission")) {
                final NBTTagList tagList = stack.func_77978_p().func_150295_c("multiblockPermission", 8);
                final String s = I18n.func_135052_a("desc.immersiveengineering.info.multiblocksAllowed", new Object[0]);
                if (!GuiScreen.func_146272_n()) {
                    list.add(s + " " + I18n.func_135052_a("desc.immersiveengineering.info.holdShift", new Object[0]));
                }
                else {
                    list.add(s);
                    for (int i = 0; i < tagList.func_74745_c(); ++i) {
                        list.add(TextFormatting.DARK_GRAY + " " + I18n.func_135052_a("desc.immersiveengineering.info.multiblock." + tagList.func_150307_f(i), new Object[0]));
                    }
                }
            }
            if (ItemNBTHelper.hasKey(stack, "multiblockInterdiction")) {
                final NBTTagList tagList = stack.func_77978_p().func_150295_c("multiblockInterdiction", 8);
                final String s = I18n.func_135052_a("desc.immersiveengineering.info.multiblockForbidden", new Object[0]);
                if (!GuiScreen.func_146272_n()) {
                    list.add(s + " " + I18n.func_135052_a("desc.immersiveengineering.info.holdShift", new Object[0]));
                }
                else {
                    list.add(s);
                    for (int i = 0; i < tagList.func_74745_c(); ++i) {
                        list.add(TextFormatting.DARK_GRAY + " " + I18n.func_135052_a("desc.immersiveengineering.info.multiblock." + tagList.func_150307_f(i), new Object[0]));
                    }
                }
            }
        }
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return stack.func_77960_j() < 2;
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack stack) {
        if (stack.func_77960_j() == 0 || stack.func_77960_j() == 1) {
            final ItemStack container = stack.func_77946_l();
            this.damageIETool(container, 1, Utils.RAND, null);
            return container;
        }
        return ItemStack.field_190927_a;
    }
    
    private void damageIETool(final ItemStack stack, int amount, final Random rand, @Nullable final EntityPlayer player) {
        if (amount <= 0) {
            return;
        }
        for (int unbreakLevel = EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), i = 0; unbreakLevel > 0 && i < amount; ++i) {
            if (EnchantmentDurability.func_92097_a(stack, unbreakLevel, rand)) {
                --amount;
            }
        }
        if (amount <= 0) {
            return;
        }
        int curDamage = ItemNBTHelper.getInt(stack, "Damage");
        curDamage += amount;
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193132_s.func_193158_a((EntityPlayerMP)player, stack, curDamage);
        }
        if (curDamage >= ((stack.func_77960_j() == 0) ? Config.IEConfig.Tools.hammerDurabiliy : Config.IEConfig.Tools.cutterDurabiliy)) {
            if (player != null) {
                player.func_70669_a(stack);
                player.func_71029_a(StatList.func_188059_c((Item)this));
            }
            stack.func_190918_g(1);
            return;
        }
        ItemNBTHelper.setInt(stack, "Damage", curDamage);
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    @Override
    public int getMaxDamageIE(final ItemStack stack) {
        if (stack.func_77960_j() == 0) {
            return Config.IEConfig.Tools.hammerDurabiliy;
        }
        if (stack.func_77960_j() == 1) {
            return Config.IEConfig.Tools.cutterDurabiliy;
        }
        return 0;
    }
    
    @Override
    public int getItemDamageIE(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "Damage");
    }
    
    public boolean func_77616_k(@Nonnull final ItemStack stack) {
        return stack.func_77960_j() == 0 || stack.func_77960_j() == 1;
    }
    
    public int func_77619_b() {
        return 14;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (stack.func_77960_j() == 0 || stack.func_77960_j() == 1) {
            return enchantment == Enchantments.field_185305_q || enchantment == Enchantments.field_185307_s || enchantment == Enchantments.field_185296_A;
        }
        return super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        if ((itemstack.func_77960_j() == 0 || itemstack.func_77960_j() == 1) && player != null && !player.field_70170_p.field_72995_K && !player.field_71075_bZ.field_75098_d) {
            final IBlockState state = player.field_70170_p.func_180495_p(pos);
            boolean effective = false;
            for (final String tool : this.getToolClasses(itemstack)) {
                if (state.func_177230_c().isToolEffective(tool, state)) {
                    effective = true;
                    break;
                }
            }
            this.damageIETool(itemstack, effective ? 1 : 2, player.func_70681_au(), player);
        }
        return false;
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77960_j() == 0) {
            String[] permittedMultiblocks = null;
            String[] interdictedMultiblocks = null;
            if (ItemNBTHelper.hasKey(stack, "multiblockPermission")) {
                final NBTTagList list = stack.func_77978_p().func_150295_c("multiblockPermission", 8);
                permittedMultiblocks = new String[list.func_74745_c()];
                for (int i = 0; i < permittedMultiblocks.length; ++i) {
                    permittedMultiblocks[i] = list.func_150307_f(i);
                }
            }
            if (ItemNBTHelper.hasKey(stack, "multiblockInterdiction")) {
                final NBTTagList list = stack.func_77978_p().func_150295_c("multiblockInterdiction", 8);
                interdictedMultiblocks = new String[list.func_74745_c()];
                for (int i = 0; i < interdictedMultiblocks.length; ++i) {
                    interdictedMultiblocks[i] = list.func_150307_f(i);
                }
            }
            for (final MultiblockHandler.IMultiblock mb : MultiblockHandler.getMultiblocks()) {
                if (mb.isBlockTrigger(world.func_180495_p(pos))) {
                    boolean b = permittedMultiblocks == null;
                    if (permittedMultiblocks != null) {
                        for (final String s : permittedMultiblocks) {
                            if (mb.getUniqueName().equalsIgnoreCase(s)) {
                                b = true;
                            }
                        }
                    }
                    if (!b) {
                        break;
                    }
                    if (interdictedMultiblocks != null) {
                        for (final String s : interdictedMultiblocks) {
                            if (mb.getUniqueName().equalsIgnoreCase(s)) {
                                b = false;
                            }
                        }
                    }
                    if (!b) {
                        break;
                    }
                    if (MultiblockHandler.fireMultiblockFormationEventPre(player, mb, pos, stack).isCanceled()) {
                        continue;
                    }
                    if (mb.createStructure(world, pos, side, player)) {
                        if (player instanceof EntityPlayerMP) {
                            IEAdvancements.TRIGGER_MULTIBLOCK.trigger((EntityPlayerMP)player, mb, stack);
                        }
                        return EnumActionResult.SUCCESS;
                    }
                    continue;
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        TileEntity tileEntity = world.func_175625_s(pos);
        if (stack.func_77960_j() == 0) {
            if (!(tileEntity instanceof IEBlockInterfaces.IDirectionalTile) && !(tileEntity instanceof IEBlockInterfaces.IHammerInteraction) && !(tileEntity instanceof IEBlockInterfaces.IConfigurableSides)) {
                return RotationUtil.rotateBlock(world, pos, side) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
            }
        }
        else if (stack.func_77960_j() == 1 && tileEntity instanceof IImmersiveConnectable) {
            final TargetingInfo target = new TargetingInfo(side, hitX, hitY, hitZ);
            final BlockPos masterPos = ((IImmersiveConnectable)tileEntity).getConnectionMaster(null, target);
            tileEntity = world.func_175625_s(masterPos);
            if (!(tileEntity instanceof IImmersiveConnectable)) {
                return EnumActionResult.PASS;
            }
            if (!world.field_72995_K) {
                final IImmersiveConnectable nodeHere = (IImmersiveConnectable)tileEntity;
                final boolean cut = ImmersiveNetHandler.INSTANCE.clearAllConnectionsFor(Utils.toCC(nodeHere), world, target);
                IESaveData.setDirty(world.field_73011_w.getDimension());
                if (cut) {
                    final int nbtDamage = ItemNBTHelper.getInt(stack, "Damage") + 1;
                    if (nbtDamage < Config.IEConfig.Tools.cutterDurabiliy) {
                        ItemNBTHelper.setInt(stack, "Damage", nbtDamage);
                    }
                    else {
                        player.func_70669_a(stack);
                        player.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                    }
                }
            }
            return EnumActionResult.SUCCESS;
        }
        else if (stack.func_77960_j() == 2 && !world.field_72995_K) {
            if (!player.func_70093_af() && (tileEntity instanceof IFluxReceiver || tileEntity instanceof IFluxProvider)) {
                int max = 0;
                int stored = 0;
                if (tileEntity instanceof IFluxReceiver) {
                    max = ((IFluxReceiver)tileEntity).getMaxEnergyStored(side);
                    stored = ((IFluxReceiver)tileEntity).getEnergyStored(side);
                }
                else {
                    max = ((IFluxProvider)tileEntity).getMaxEnergyStored(side);
                    stored = ((IFluxProvider)tileEntity).getEnergyStored(side);
                }
                if (max > 0) {
                    ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.energyStorage", new Object[] { stored, max }));
                }
                return EnumActionResult.SUCCESS;
            }
            if (player.func_70093_af() && tileEntity instanceof IImmersiveConnectable) {
                if (!ItemNBTHelper.hasKey(stack, "linkingPos")) {
                    ItemNBTHelper.setIntArray(stack, "linkingPos", new int[] { world.field_73011_w.getDimension(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() });
                }
                else {
                    final int[] array = ItemNBTHelper.getIntArray(stack, "linkingPos");
                    final BlockPos linkPos = new BlockPos(array[1], array[2], array[3]);
                    final TileEntity tileEntityLinkingPos = world.func_175625_s(linkPos);
                    if (array[0] == world.field_73011_w.getDimension()) {
                        final IImmersiveConnectable nodeHere2 = (IImmersiveConnectable)tileEntity;
                        final IImmersiveConnectable nodeLink = (IImmersiveConnectable)tileEntityLinkingPos;
                        if (nodeLink != null) {
                            final Set<ImmersiveNetHandler.AbstractConnection> connections = ImmersiveNetHandler.INSTANCE.getIndirectEnergyConnections(Utils.toCC(nodeLink), world, true);
                            for (final ImmersiveNetHandler.AbstractConnection con : connections) {
                                if (Utils.toCC(nodeHere2).equals((Object)con.end)) {
                                    player.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.averageLoss", new Object[] { Utils.formatDouble(con.getAverageLossRate() * 100.0f, "###.000") }));
                                }
                            }
                        }
                    }
                    ItemNBTHelper.remove(stack, "linkingPos");
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        return !player.field_70170_p.field_72995_K && stack.func_77960_j() == 0 && RotationUtil.rotateEntity((Entity)entity, player);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return stack.func_77960_j() == 0;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77960_j() == 3) {
            if (world.field_72995_K) {
                CommonProxy.openGuiForItem(player, (hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (stack.func_77960_j() == 1) {
            if (!world.field_72995_K) {
                final double reachDistance = player.func_110140_aT().func_111151_a(EntityPlayer.REACH_DISTANCE).func_111126_e();
                final ImmersiveNetHandler.Connection target = ApiUtils.getTargetConnection(world, player, null, reachDistance);
                if (target != null) {
                    ImmersiveNetHandler.INSTANCE.removeConnectionAndDrop(target, world, player.func_180425_c());
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public int getHarvestLevel(final ItemStack stack, @Nonnull final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        if (this.getToolClasses(stack).contains(toolClass)) {
            return 2;
        }
        return -1;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "Damage") > 0;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final double max = this.getMaxDamageIE(stack);
        return ItemNBTHelper.getInt(stack, "Damage") / max;
    }
    
    @Nonnull
    public Set<String> getToolClasses(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        return (Set<String>)((meta == 0) ? ImmutableSet.of((Object)"IE_HAMMER") : ((meta == 1) ? ImmutableSet.of((Object)"IE_WIRECUTTER") : new HashSet<String>()));
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        for (final String type : this.getToolClasses(stack)) {
            if (state.func_177230_c().isToolEffective(type, state)) {
                return 6.0f;
            }
        }
        return super.func_150893_a(stack, state);
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return item.func_77960_j() != 3;
    }
    
    public boolean canHarvestBlock(@Nonnull final IBlockState state, final ItemStack stack) {
        if (stack.func_77960_j() == 0) {
            if (state.func_177230_c() instanceof BlockIEBase) {
                if (((BlockIEBase)state.func_177230_c()).allowHammerHarvest(state)) {
                    return true;
                }
            }
            else if (state.func_177230_c().isToolEffective("IE_HAMMER", state)) {
                return true;
            }
        }
        else if (stack.func_77960_j() == 1) {
            if (state.func_177230_c() instanceof BlockIEBase) {
                if (((BlockIEBase)state.func_177230_c()).allowWirecutterHarvest(state)) {
                    return true;
                }
            }
            else if (state.func_177230_c().isToolEffective("IE_WIRECUTTER", state)) {
                return true;
            }
        }
        return super.canHarvestBlock(state, stack);
    }
}
