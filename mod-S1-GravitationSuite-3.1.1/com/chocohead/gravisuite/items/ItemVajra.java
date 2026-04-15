// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import net.minecraft.item.EnumRarity;
import net.minecraftforge.common.IRarity;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import net.minecraft.init.Blocks;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Enchantments;
import ic2.api.item.ElectricItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import com.chocohead.gravisuite.Gravisuite;
import ic2.core.IC2;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.init.Localization;
import net.minecraft.util.text.TextFormatting;
import ic2.core.util.StackUtil;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import ic2.core.ref.ItemName;
import java.util.EnumSet;
import ic2.core.item.tool.ToolClass;
import ic2.core.item.tool.HarvestLevel;
import ic2.core.item.tool.ItemElectricTool;

public class ItemVajra extends ItemElectricTool
{
    protected static final String NAME = "vajra";
    public static boolean accurateEnabled;
    
    public ItemVajra() {
        super((ItemName)null, 3333, HarvestLevel.Iridium, (Set)EnumSet.of(ToolClass.Pickaxe, ToolClass.Shovel, ToolClass.Axe));
        ((ItemVajra)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", "vajra"))).func_77655_b("vajra");
        this.maxCharge = 10000000;
        this.transferLimit = 60000;
        this.tier = 3;
        this.field_77864_a = 20000.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("gravisuite:vajra", (String)null));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (StackUtil.getOrCreateNbtData(stack).func_74767_n("accurate")) {
            tooltip.add(TextFormatting.GOLD + Localization.translate("gravisuite.vajra.silkTouch", new Object[] { TextFormatting.DARK_GREEN + Localization.translate("gravisuite.message.on") }));
        }
        else {
            tooltip.add(TextFormatting.GOLD + Localization.translate("gravisuite.vajra.silkTouch", new Object[] { TextFormatting.DARK_RED + Localization.translate("gravisuite.message.off") }));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (!world.field_72995_K && IC2.keyboard.isModeSwitchKeyDown(player)) {
            final ItemStack stack = StackUtil.get(player, hand);
            final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(stack);
            if (nbt.func_74767_n("accurate")) {
                nbt.func_74757_a("accurate", false);
                Gravisuite.messagePlayer(player, "gravisuite.vajra.silkTouch", TextFormatting.DARK_RED, Localization.translate("gravisuite.message.off"));
            }
            else if (ItemVajra.accurateEnabled) {
                nbt.func_74757_a("accurate", true);
                Gravisuite.messagePlayer(player, "gravisuite.vajra.silkTouch", TextFormatting.DARK_GREEN, Localization.translate("gravisuite.message.on"));
            }
            else {
                Gravisuite.messagePlayer(player, "gravisuite.vajra.silkTouchDisabled", TextFormatting.DARK_RED, new Object[0]);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        if (ItemVajra.accurateEnabled && StackUtil.getOrCreateNbtData(stack).func_74767_n("accurate")) {
            final World world = player.field_70170_p;
            if (!player.field_70170_p.field_72995_K && ElectricItem.manager.canUse(stack, this.operationEnergyCost)) {
                stack.func_77966_a(Enchantments.field_185306_r, 10);
                final IBlockState state = world.func_180495_p(pos);
                final Block block = state.func_177230_c();
                boolean didHarvest = false;
                if (!block.isAir(state, (IBlockAccess)world, pos) && block.canHarvestBlock((IBlockAccess)world, pos, player)) {
                    didHarvest = true;
                    int experience;
                    if (player instanceof EntityPlayerMP) {
                        experience = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, pos);
                        if (experience < 0) {
                            didHarvest = false;
                        }
                    }
                    else {
                        experience = 0;
                    }
                    if (didHarvest) {
                        block.func_176208_a(world, pos, state, player);
                        if (player.func_184812_l_()) {
                            if (block.removedByPlayer(state, world, pos, player, false)) {
                                block.func_176206_d(world, pos, state);
                            }
                        }
                        else {
                            if (block.removedByPlayer(state, world, pos, player, true)) {
                                block.func_176206_d(world, pos, state);
                                block.func_180657_a(world, player, pos, state, world.func_175625_s(pos), stack);
                                if (experience > 0) {
                                    block.func_180637_b(world, pos, experience);
                                }
                            }
                            stack.func_179548_a(world, state, pos, player);
                        }
                    }
                    if (didHarvest) {
                        ElectricItem.manager.use(stack, this.operationEnergyCost, (EntityLivingBase)player);
                        world.func_175718_b(2001, pos, Block.func_176210_f(state));
                        ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
                    }
                }
                final Map<Enchantment, Integer> enchants = EnchantmentHelper.func_82781_a(stack);
                enchants.remove(Enchantments.field_185306_r);
                EnchantmentHelper.func_82782_a((Map)enchants, stack);
                return didHarvest;
            }
        }
        return super.onBlockStartBreak(stack, pos, player);
    }
    
    protected ItemStack getStack(final IBlockState state) {
        final Item item = Item.func_150898_a(state.func_177230_c());
        return (item == null) ? null : new ItemStack(item, 1, item.func_77614_k() ? state.func_177230_c().func_176201_c(state) : 0);
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return state.func_177230_c() != Blocks.field_150357_h;
    }
    
    public boolean func_77644_a(final ItemStack itemstack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (attacker instanceof EntityPlayer) {
            if (ElectricItem.manager.use(itemstack, this.operationEnergyCost * 2.0, attacker)) {
                target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), 25.0f);
            }
            else {
                target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), 1.0f);
            }
        }
        return true;
    }
    
    @Nonnull
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    @Nonnull
    public IRarity getForgeRarity(@Nonnull final ItemStack itemStack) {
        return (IRarity)EnumRarity.EPIC;
    }
    
    static {
        ItemVajra.accurateEnabled = false;
    }
}
