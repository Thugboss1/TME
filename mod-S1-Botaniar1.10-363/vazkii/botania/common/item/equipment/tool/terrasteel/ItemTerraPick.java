// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.terrasteel;

import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.mana.IManaGivingItem;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.common.item.ItemTemperanceStone;
import vazkii.botania.common.item.relic.ItemThorRing;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.common.item.relic.ItemLokiRing;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.material.Material;
import java.util.List;
import vazkii.botania.api.item.ISequentialBreaker;
import vazkii.botania.api.mana.IManaItem;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelPick;

public class ItemTerraPick extends ItemManasteelPick implements IManaItem, ISequentialBreaker
{
    private static final String TAG_ENABLED = "enabled";
    private static final String TAG_MANA = "mana";
    private static final String TAG_TIPPED = "tipped";
    private static final int MAX_MANA = Integer.MAX_VALUE;
    private static final int MANA_PER_DAMAGE = 100;
    private static final List<Material> MATERIALS;
    public static final int[] LEVELS;
    private static final int[] CREATIVE_MANA;
    
    public ItemTerraPick() {
        super(BotaniaAPI.terrasteelToolMaterial, "terraPick");
        this.func_185043_a(new ResourceLocation("botania", "tipped"), (itemStack, world, entityLivingBase) -> isTipped(itemStack) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("botania", "enabled"), (itemStack, world, entityLivingBase) -> isEnabled(itemStack) ? 1.0f : 0.0f);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (final int mana : ItemTerraPick.CREATIVE_MANA) {
                final ItemStack stack = new ItemStack((Item)this);
                setMana(stack, mana);
                list.add((Object)stack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String rank = I18n.func_135052_a("botania.rank" + getLevel(par1ItemStack), new Object[0]);
        final String rankFormat = I18n.func_135052_a("botaniamisc.toolRank", new Object[] { rank });
        stacks.add(rankFormat.replaceAll("&", "§"));
        if (this.getMana(par1ItemStack) == Integer.MAX_VALUE) {
            stacks.add(TextFormatting.RED + I18n.func_135052_a("botaniamisc.getALife", new Object[0]));
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        this.getMana(stack);
        final int level = getLevel(stack);
        if (level != 0) {
            this.setEnabled(stack, !isEnabled(stack));
            if (!world.field_72995_K) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraPickMode, SoundCategory.PLAYERS, 0.5f, 0.4f);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Nonnull
    @Override
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float sx, final float sy, final float sz) {
        return player.func_70093_af() ? super.func_180614_a(player, world, pos, hand, side, sx, sy, sz) : EnumActionResult.PASS;
    }
    
    @Override
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        super.func_77663_a(par1ItemStack, world, par3Entity, par4, par5);
        if (isEnabled(par1ItemStack)) {
            final int level = getLevel(par1ItemStack);
            if (level == 0) {
                this.setEnabled(par1ItemStack, false);
            }
            else if (par3Entity instanceof EntityPlayer && !((EntityPlayer)par3Entity).field_82175_bq) {
                this.addMana(par1ItemStack, -level);
            }
        }
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final RayTraceResult raycast = ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, true, 10.0);
        if (!player.field_70170_p.field_72995_K && raycast != null) {
            this.breakOtherBlock(player, stack, pos, pos, raycast.field_178784_b);
            ItemLokiRing.breakOnAllCursors(player, (Item)this, stack, pos, raycast.field_178784_b);
        }
        return false;
    }
    
    @Override
    public int getManaPerDmg() {
        return 100;
    }
    
    @Override
    public void breakOtherBlock(final EntityPlayer player, final ItemStack stack, final BlockPos pos, final BlockPos originPos, final EnumFacing side) {
        if (!isEnabled(stack)) {
            return;
        }
        final World world = player.field_70170_p;
        final Material mat = world.func_180495_p(pos).func_185904_a();
        if (!ItemTerraPick.MATERIALS.contains(mat)) {
            return;
        }
        if (world.func_175623_d(pos)) {
            return;
        }
        final int fortune = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack);
        final boolean silk = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0;
        final boolean thor = !ItemThorRing.getThorRing(player).func_190926_b();
        final boolean doX = thor || side.func_82601_c() == 0;
        final boolean doY = thor || side.func_96559_d() == 0;
        final boolean doZ = thor || side.func_82599_e() == 0;
        final int origLevel = getLevel(stack);
        int level = origLevel + (thor ? 1 : 0);
        if (ItemTemperanceStone.hasTemperanceActive(player) && level > 2) {
            level = 2;
        }
        final int range = level - 1;
        final int rangeY = Math.max(1, range);
        if (range == 0 && level != 1) {
            return;
        }
        final Vec3i beginDiff = new Vec3i(doX ? (-range) : 0, doY ? -1 : 0, doZ ? (-range) : 0);
        final Vec3i endDiff = new Vec3i(doX ? range : 0, doY ? (rangeY * 2 - 1) : 0, doZ ? range : 0);
        ToolCommons.removeBlocksInIteration(player, stack, world, pos, beginDiff, endDiff, state -> ItemTerraPick.MATERIALS.contains(state.func_185904_a()), isTipped(stack));
        if (origLevel == 5) {
            PlayerHelper.grantCriterion((EntityPlayerMP)player, new ResourceLocation("botania", "challenge/rank_ss_pick"), "code_triggered");
        }
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public static boolean isTipped(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "tipped", false);
    }
    
    public static void setTipped(final ItemStack stack) {
        ItemNBTHelper.setBoolean(stack, "tipped", true);
    }
    
    public static boolean isEnabled(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "enabled", false);
    }
    
    void setEnabled(final ItemStack stack, final boolean enabled) {
        ItemNBTHelper.setBoolean(stack, "enabled", enabled);
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    @Override
    public int getMana(final ItemStack stack) {
        return getMana_(stack);
    }
    
    public static int getMana_(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    public static int getLevel(final ItemStack stack) {
        final int mana = getMana_(stack);
        for (int i = ItemTerraPick.LEVELS.length - 1; i > 0; --i) {
            if (mana >= ItemTerraPick.LEVELS[i]) {
                return i;
            }
        }
        return 0;
    }
    
    @Override
    public int getMaxMana(final ItemStack stack) {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, Integer.MAX_VALUE));
    }
    
    @Override
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    @Override
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return !(otherStack.func_77973_b() instanceof IManaGivingItem);
    }
    
    @Override
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    @Override
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    @Override
    public boolean isNoExport(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @Override
    public boolean disposeOfTrashBlocks(final ItemStack stack) {
        return isTipped(stack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack before, @Nonnull final ItemStack after, final boolean slotChanged) {
        return after.func_77973_b() != this || isEnabled(before) != isEnabled(after);
    }
    
    static {
        MATERIALS = Arrays.asList(Material.field_151576_e, Material.field_151573_f, Material.field_151588_w, Material.field_151592_s, Material.field_76233_E, Material.field_151574_g, Material.field_151577_b, Material.field_151578_c, Material.field_151595_p, Material.field_151597_y, Material.field_151596_z, Material.field_151571_B);
        LEVELS = new int[] { 0, 20000, 2000000, 20000000, 300000000, 2000000000 };
        CREATIVE_MANA = new int[] { 19999, 1999999, 19999999, 299999999, 1999999999, 2147483646 };
    }
}
