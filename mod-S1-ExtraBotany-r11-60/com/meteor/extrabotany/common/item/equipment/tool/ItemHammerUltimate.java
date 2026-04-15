// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import com.google.common.collect.Sets;
import net.minecraft.init.Blocks;
import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.IManaGivingItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.block.Block;
import java.util.HashSet;
import net.minecraft.block.material.Material;
import java.util.List;
import vazkii.botania.api.item.ISequentialBreaker;
import vazkii.botania.api.mana.IManaItem;

public class ItemHammerUltimate extends ItemHammer implements IManaItem, ISequentialBreaker
{
    private static final List<Material> MATERIALS;
    private static final String TAG_ENABLED = "enabled";
    private static final String TAG_MANA = "mana";
    private static final String TAG_REPAIRUPGRADE = "repair";
    private static final String TAG_DAMAGEUPGRADE = "damage";
    private static final String TAG_RANGE = "range";
    private static final int MAX_MANA = 50000;
    private static final int MANA_PER_DAMAGE = 80;
    private static HashSet<Block> effectiveAgainst;
    
    public ItemHammerUltimate() {
        super("ultimatehammer", ExtraBotanyAPI.ultimateHammer);
        this.func_77656_e(3000);
        this.func_185043_a(new ResourceLocation("extrabotany", "enabled"), (itemStack, world, entityLivingBase) -> isEnabled(itemStack) ? 1.0f : 0.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String repair = I18n.func_135052_a("extrabotany.repairupgrade" + this.getRepair(par1ItemStack), new Object[0]);
        final String attack = I18n.func_135052_a("extrabotany.damageupgrade" + this.getAttack(par1ItemStack), new Object[0]);
        final String range = I18n.func_135052_a("extrabotany.rangeupgrade", new Object[0]);
        if (this.getAttack(par1ItemStack) > 0) {
            stacks.add(attack);
        }
        if (this.getRepair(par1ItemStack) > 0) {
            stacks.add(repair);
        }
        if (hasRange(par1ItemStack)) {
            stacks.add(range);
        }
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (hasRange(stack)) {
            this.setEnabled(stack, !isEnabled(stack));
            if (!world.field_72995_K) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraPickMode, SoundCategory.PLAYERS, 0.5f, 0.4f);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float sx, final float sy, final float sz) {
        return player.func_70093_af() ? super.func_180614_a(player, world, pos, hand, side, sx, sy, sz) : EnumActionResult.PASS;
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public static void setRepair(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "repair", mana);
    }
    
    public int getRepair(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "repair", 0);
    }
    
    public static void setAttack(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "damage", mana);
    }
    
    public int getAttack(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "damage", 0);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (this.getAttack(stack) > 0 && ManaItemHandler.requestManaExact(stack, (EntityPlayer)attacker, 80 * this.getAttack(stack) - this.getRepair(stack) * 15, true)) {
            if (this.getAttack(stack) > 1) {
                target.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 100, 1));
            }
            if (this.getAttack(stack) > 3) {
                target.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 100, 1));
            }
            if (this.getAttack(stack) > 5) {
                target.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 100, 2));
            }
            if (this.getAttack(stack) > 7) {
                target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 100, 2));
            }
            if (this.getAttack(stack) > 9) {
                attacker.func_70691_i(4.0f);
            }
            target.func_70097_a(DamageSource.field_76376_m, 2.0f * this.getAttack(stack));
        }
        return true;
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    public int getMana(final ItemStack stack) {
        return getMana_(stack);
    }
    
    public static int getMana_(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    public int getMaxMana(final ItemStack stack) {
        return 50000;
    }
    
    public static boolean hasRange(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "range", false);
    }
    
    public void setRange(final ItemStack stack, final boolean enabled) {
        ItemNBTHelper.setBoolean(stack, "range", enabled);
    }
    
    public static boolean isEnabled(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "enabled", false);
    }
    
    void setEnabled(final ItemStack stack, final boolean enabled) {
        ItemNBTHelper.setBoolean(stack, "enabled", enabled);
    }
    
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, 50000));
    }
    
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return !(otherStack.func_77973_b() instanceof IManaGivingItem);
    }
    
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    public boolean isNoExport(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        if (!world.field_72995_K && par3Entity.field_70173_aa % (40 - this.getRepair(par1ItemStack) * 10) == 0 && ManaItemHandler.requestManaExact(par1ItemStack, (EntityPlayer)par3Entity, getManaPerDamage() - this.getRepair(par1ItemStack) * 5, true) && par1ItemStack.func_77952_i() > 0) {
            par1ItemStack.func_77964_b(par1ItemStack.func_77952_i() - 1);
        }
    }
    
    public static int getManaPerDamage() {
        return 80;
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return (Set<String>)ImmutableSet.of((Object)"pickaxe", (Object)"spade", (Object)"axe");
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final RayTraceResult raycast = ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, true, 10.0);
        if (!player.field_70170_p.field_72995_K && raycast != null) {
            this.breakOtherBlock(player, stack, pos, pos, raycast.field_178784_b);
        }
        return false;
    }
    
    public void breakOtherBlock(final EntityPlayer player, final ItemStack stack, final BlockPos pos, final BlockPos originPos, final EnumFacing side) {
        if (!isEnabled(stack)) {
            return;
        }
        final World world = player.field_70170_p;
        final Material mat = world.func_180495_p(pos).func_185904_a();
        if (!ItemHammerUltimate.MATERIALS.contains(mat)) {
            return;
        }
        if (world.func_175623_d(pos)) {
            return;
        }
        final int fortune = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack);
        final boolean silk = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0;
        final boolean doX = side.func_82601_c() == 0;
        final boolean doY = side.func_96559_d() == 0;
        final boolean doZ = side.func_82599_e() == 0;
        final int level = 2;
        final int range = level - 1;
        final int rangeY = Math.max(1, range);
        final Vec3i beginDiff = new Vec3i(doX ? (-range) : 0, doY ? -1 : 0, doZ ? (-range) : 0);
        final Vec3i endDiff = new Vec3i(doX ? range : 0, doY ? (rangeY * 2 - 1) : 0, doZ ? range : 0);
        ToolCommons.removeBlocksInIteration(player, stack, world, pos, beginDiff, endDiff, state -> ItemHammerUltimate.MATERIALS.contains(state.func_185904_a()), silk);
        stack.func_77972_a(8, (EntityLivingBase)player);
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return ItemHammerUltimate.effectiveAgainst.contains(blockIn.func_177230_c()) || super.func_150897_b(blockIn);
    }
    
    public boolean disposeOfTrashBlocks(final ItemStack arg0) {
        return false;
    }
    
    static {
        MATERIALS = Arrays.asList(Material.field_151576_e, Material.field_151573_f, Material.field_151588_w, Material.field_151592_s, Material.field_76233_E, Material.field_151574_g, Material.field_151577_b, Material.field_151578_c, Material.field_151595_p, Material.field_151597_y, Material.field_151596_z, Material.field_151571_B);
        ItemHammerUltimate.effectiveAgainst = Sets.newHashSet((Object[])new Block[] { Blocks.field_150344_f, Blocks.field_150342_X, Blocks.field_150364_r, Blocks.field_150363_s, (Block)Blocks.field_150486_ae, Blocks.field_150423_aK, Blocks.field_150428_aP, Blocks.field_150440_ba, Blocks.field_150468_ap, Blocks.field_150471_bO, Blocks.field_150452_aw, Blocks.field_150408_cc, Blocks.field_150365_q, Blocks.field_150347_e, Blocks.field_150319_E, Blocks.field_150484_ah, Blocks.field_150482_ag, (Block)Blocks.field_150334_T, Blocks.field_150318_D, Blocks.field_150340_R, Blocks.field_150352_o, Blocks.field_150432_aD, Blocks.field_150339_S, Blocks.field_150366_p, Blocks.field_150368_y, Blocks.field_150369_x, Blocks.field_150439_ay, Blocks.field_150341_Y, Blocks.field_150424_aL, Blocks.field_150403_cj, Blocks.field_150448_aq, Blocks.field_150450_ax, Blocks.field_150322_A, Blocks.field_180395_cM, Blocks.field_150348_b, (Block)Blocks.field_150333_U, Blocks.field_150430_aB, Blocks.field_150456_au, Blocks.field_150435_aG, Blocks.field_150346_d, Blocks.field_150458_ak, (Block)Blocks.field_150349_c, Blocks.field_150351_n, (Block)Blocks.field_150391_bh, (Block)Blocks.field_150354_m, Blocks.field_150433_aE, Blocks.field_150431_aC, Blocks.field_150425_aM, Blocks.field_185774_da });
    }
}
