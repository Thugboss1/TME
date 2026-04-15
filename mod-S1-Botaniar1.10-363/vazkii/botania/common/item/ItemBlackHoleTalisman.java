// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.client.core.handler.ModelHandler;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.client.core.handler.ItemsRemainingRenderHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.item.IBlockProvider;

public class ItemBlackHoleTalisman extends ItemMod implements IBlockProvider
{
    private static final String TAG_BLOCK_NAME = "blockName";
    private static final String TAG_BLOCK_META = "blockMeta";
    private static final String TAG_BLOCK_COUNT = "blockCount";
    
    public ItemBlackHoleTalisman() {
        super("blackHoleTalisman");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (getBlock(stack) != null && player.func_70093_af()) {
            final int dmg = stack.func_77952_i();
            stack.func_77964_b(~dmg & 0x1);
            player.func_184185_a(SoundEvents.field_187604_bf, 0.3f, 0.1f);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final IBlockState state = world.func_180495_p(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if (Item.func_150898_a(state.func_177230_c()) != Items.field_190931_a && this.setBlock(stack, state.func_177230_c(), state.func_177230_c().func_176201_c(state))) {
            return EnumActionResult.SUCCESS;
        }
        final Block bBlock = getBlock(stack);
        final int bmeta = getBlockMeta(stack);
        if (bBlock == null) {
            return EnumActionResult.PASS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            if (!world.field_72995_K) {
                final IItemHandler inv = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
                final ItemStack toAdd = new ItemStack(bBlock, 1, bmeta);
                final int maxSize = toAdd.func_77976_d();
                toAdd.func_190920_e(remove(stack, maxSize));
                final ItemStack remainder = ItemHandlerHelper.insertItemStacked(inv, toAdd, false);
                if (!remainder.func_190926_b()) {
                    this.add(stack, remainder.func_190916_E());
                }
            }
            return EnumActionResult.SUCCESS;
        }
        if (player.field_71075_bZ.field_75098_d || getBlockCount(stack) > 0) {
            final ItemStack toUse = new ItemStack(bBlock, 1, bmeta);
            final ItemStack saveHeldItem = player.func_184586_b(hand);
            player.func_184611_a(hand, toUse);
            final EnumActionResult result = Item.func_150898_a(bBlock).func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
            player.func_184611_a(hand, saveHeldItem);
            if (result == EnumActionResult.SUCCESS) {
                remove(stack, 1);
                ItemsRemainingRenderHandler.set(toUse, getBlockCount(stack));
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public void func_77663_a(final ItemStack itemstack, final World world, final Entity entity, final int slot, final boolean selected) {
        final Block block = getBlock(itemstack);
        if (!entity.field_70170_p.field_72995_K && itemstack.func_77952_i() == 1 && block != null && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final int meta = getBlockMeta(itemstack);
            int highest = -1;
            final int[] counts = new int[player.field_71071_by.func_70302_i_() - player.field_71071_by.field_70460_b.size()];
            for (int i = 0; i < counts.length; ++i) {
                final ItemStack stack = player.field_71071_by.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    if (Item.func_150898_a(block) == stack.func_77973_b() && stack.func_77952_i() == meta) {
                        counts[i] = stack.func_190916_E();
                        if (highest == -1) {
                            highest = i;
                        }
                        else {
                            highest = ((counts[i] > counts[highest] && highest > 8) ? i : highest);
                        }
                    }
                }
            }
            if (highest != -1) {
                for (int i = 0; i < counts.length; ++i) {
                    final int count = counts[i];
                    if (count != 0) {
                        this.add(itemstack, count);
                        player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                    }
                }
            }
        }
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack par1ItemStack) {
        final Block block = getBlock(par1ItemStack);
        final int meta = getBlockMeta(par1ItemStack);
        final ItemStack stack = new ItemStack(block, 1, meta);
        return super.func_77653_i(par1ItemStack) + (stack.func_190926_b() ? "" : (" (" + TextFormatting.GREEN + stack.func_82833_r() + TextFormatting.RESET + ")"));
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        final int count = getBlockCount(itemStack);
        if (count == 0) {
            return ItemStack.field_190927_a;
        }
        final int extract = Math.min(64, count);
        final ItemStack copy = itemStack.func_77946_l();
        remove(copy, extract);
        final int dmg = copy.func_77952_i();
        if (dmg == 1) {
            copy.func_77964_b(0);
        }
        return copy;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return !this.getContainerItem(stack).func_190926_b();
    }
    
    private boolean setBlock(final ItemStack stack, final Block block, final int meta) {
        if (Item.func_150898_a(block) != Items.field_190931_a && (getBlock(stack) == null || getBlockCount(stack) == 0)) {
            ItemNBTHelper.setString(stack, "blockName", block.getRegistryName().toString());
            ItemNBTHelper.setInt(stack, "blockMeta", meta);
            return true;
        }
        return false;
    }
    
    private void add(final ItemStack stack, final int count) {
        final int current = getBlockCount(stack);
        setCount(stack, current + count);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final Block block = getBlock(par1ItemStack);
        if (block != null) {
            final int count = getBlockCount(par1ItemStack);
            stacks.add(count + " " + I18n.func_135052_a(new ItemStack(block, 1, getBlockMeta(par1ItemStack)).func_77977_a() + ".name", new Object[0]));
        }
        if (par1ItemStack.func_77952_i() == 1) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.active", new Object[0]), stacks);
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.inactive", new Object[0]), stacks);
        }
    }
    
    void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    private static void setCount(final ItemStack stack, final int count) {
        ItemNBTHelper.setInt(stack, "blockCount", count);
    }
    
    public static int remove(final ItemStack stack, final int count) {
        final int current = getBlockCount(stack);
        setCount(stack, Math.max(current - count, 0));
        return Math.min(current, count);
    }
    
    public static String getBlockName(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "blockName", "");
    }
    
    @Nullable
    public static Block getBlock(final ItemStack stack) {
        return Block.func_149684_b(getBlockName(stack));
    }
    
    public static int getBlockMeta(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "blockMeta", 0);
    }
    
    public static int getBlockCount(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "blockCount", 0);
    }
    
    @Override
    public boolean provideBlock(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        final Block stored = getBlock(stack);
        final int storedMeta = getBlockMeta(stack);
        if (stored == block && storedMeta == meta) {
            final int count = getBlockCount(stack);
            if (count > 0) {
                if (doit) {
                    setCount(stack, count - 1);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getBlockCount(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta) {
        final Block stored = getBlock(stack);
        final int storedMeta = getBlockMeta(stack);
        if (stored == block && storedMeta == meta) {
            return getBlockCount(stack);
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "blackHoleTalisman");
    }
}
