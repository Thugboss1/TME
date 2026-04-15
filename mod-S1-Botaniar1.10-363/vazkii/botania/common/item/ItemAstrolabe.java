// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.init.Blocks;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import vazkii.botania.common.item.rod.ItemExchangeRod;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import vazkii.botania.api.item.IBlockProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import vazkii.botania.client.core.handler.ItemsRemainingRenderHandler;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemAstrolabe extends ItemMod
{
    private static final String TAG_BLOCK_NAME = "blockName";
    private static final String TAG_BLOCK_META = "blockMeta";
    private static final String TAG_SIZE = "size";
    
    public ItemAstrolabe() {
        super("astrolabe");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        final IBlockState state = worldIn.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final int meta = block.func_176201_c(state);
        if (!playerIn.func_70093_af()) {
            final boolean did = this.placeAllBlocks(stack, playerIn);
            if (did) {
                this.displayRemainderCounter(playerIn, stack);
                if (!worldIn.field_72995_K) {
                    playerIn.func_184609_a(hand);
                }
            }
            return did ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (this.setBlock(stack, block, meta)) {
            this.displayRemainderCounter(playerIn, stack);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            final int newSize = 3;
            setSize(stack, newSize);
            ItemsRemainingRenderHandler.set(stack, newSize + "x" + newSize);
            world.func_184133_a(player, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.5f, 1.0f);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public boolean placeAllBlocks(final ItemStack stack, final EntityPlayer player) {
        final List<BlockPos> blocksToPlace = getBlocksToPlace(stack, player);
        if (!hasBlocks(stack, player, blocksToPlace)) {
            return false;
        }
        final int size = getSize(stack);
        final int cost = size * 320;
        if (!ManaItemHandler.requestManaExact(stack, player, cost, false)) {
            return false;
        }
        final ItemStack stackToPlace = new ItemStack(getBlock(stack), 1, getBlockMeta(stack));
        for (final BlockPos coords : blocksToPlace) {
            this.placeBlockAndConsume(player, stack, stackToPlace, coords);
        }
        ManaItemHandler.requestManaExact(stack, player, cost, true);
        return true;
    }
    
    private void placeBlockAndConsume(final EntityPlayer player, final ItemStack requestor, final ItemStack blockToPlace, final BlockPos coords) {
        if (blockToPlace.func_77973_b() == null) {
            return;
        }
        final Block block = Block.func_149634_a(blockToPlace.func_77973_b());
        final int meta = blockToPlace.func_77952_i();
        final IBlockState state = block.func_176203_a(meta);
        player.field_70170_p.func_180501_a(coords, state, 3);
        player.field_70170_p.func_175718_b(2001, coords, Block.func_176210_f(state));
        if (player.field_71075_bZ.field_75098_d) {
            return;
        }
        final List<ItemStack> stacksToCheck = new ArrayList<ItemStack>();
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = player.field_71071_by.func_70301_a(i);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() == blockToPlace.func_77973_b() && stackInSlot.func_77952_i() == blockToPlace.func_77952_i()) {
                stackInSlot.func_190918_g(1);
                return;
            }
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof IBlockProvider) {
                stacksToCheck.add(stackInSlot);
            }
        }
        for (final ItemStack providerStack : stacksToCheck) {
            final IBlockProvider prov = (IBlockProvider)providerStack.func_77973_b();
            if (prov.provideBlock(player, requestor, providerStack, block, meta, false)) {
                prov.provideBlock(player, requestor, providerStack, block, meta, true);
            }
        }
    }
    
    public static boolean hasBlocks(final ItemStack stack, final EntityPlayer player, final List<BlockPos> blocks) {
        if (player.field_71075_bZ.field_75098_d) {
            return true;
        }
        final Block block = getBlock(stack);
        final int meta = getBlockMeta(stack);
        final ItemStack reqStack = new ItemStack(block, 1, meta);
        final int required = blocks.size();
        int current = 0;
        final List<ItemStack> stacksToCheck = new ArrayList<ItemStack>();
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = player.field_71071_by.func_70301_a(i);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() == reqStack.func_77973_b() && stackInSlot.func_77952_i() == reqStack.func_77952_i()) {
                current += stackInSlot.func_190916_E();
                if (current >= required) {
                    return true;
                }
            }
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof IBlockProvider) {
                stacksToCheck.add(stackInSlot);
            }
        }
        for (final ItemStack providerStack : stacksToCheck) {
            final IBlockProvider prov = (IBlockProvider)providerStack.func_77973_b();
            final int count = prov.getBlockCount(player, stack, providerStack, block, meta);
            if (count == -1) {
                return true;
            }
            current += count;
            if (current >= required) {
                return true;
            }
        }
        return false;
    }
    
    public static List<BlockPos> getBlocksToPlace(final ItemStack stack, final EntityPlayer player) {
        final List<BlockPos> coords = new ArrayList<BlockPos>();
        final RayTraceResult rtr = ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, true, 5.0);
        if (rtr != null) {
            BlockPos pos = rtr.func_178782_a();
            final IBlockState state = player.field_70170_p.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (block.func_176200_f((IBlockAccess)player.field_70170_p, pos)) {
                pos = pos.func_177977_b();
            }
            final int range = (getSize(stack) ^ 0x1) / 2;
            final EnumFacing dir = rtr.field_178784_b;
            final EnumFacing rotationDir = EnumFacing.func_176733_a((double)player.field_70177_z);
            final boolean pitchedVertically = player.field_70125_A > 70.0f || player.field_70125_A < -70.0f;
            final boolean axisX = rotationDir.func_176740_k() == EnumFacing.Axis.X;
            final boolean axisZ = rotationDir.func_176740_k() == EnumFacing.Axis.Z;
            final int xOff = (axisZ || pitchedVertically) ? range : 0;
            final int yOff = pitchedVertically ? 0 : range;
            final int zOff = (axisX || pitchedVertically) ? range : 0;
            for (int x = -xOff; x < xOff + 1; ++x) {
                for (int y = 0; y < yOff * 2 + 1; ++y) {
                    for (int z = -zOff; z < zOff + 1; ++z) {
                        final int xp = pos.func_177958_n() + x + dir.func_82601_c();
                        final int yp = pos.func_177956_o() + y + dir.func_96559_d();
                        final int zp = pos.func_177952_p() + z + dir.func_82599_e();
                        final BlockPos newPos = new BlockPos(xp, yp, zp);
                        final IBlockState state2 = player.field_70170_p.func_180495_p(newPos);
                        final Block block2 = state2.func_177230_c();
                        if (player.field_70170_p.func_175723_af().func_177746_a(newPos) && (block2.isAir(state2, (IBlockAccess)player.field_70170_p, newPos) || block2.func_176200_f((IBlockAccess)player.field_70170_p, newPos))) {
                            coords.add(newPos);
                        }
                    }
                }
            }
        }
        return coords;
    }
    
    public void displayRemainderCounter(final EntityPlayer player, final ItemStack stack) {
        final Block block = getBlock(stack);
        final int meta = getBlockMeta(stack);
        final int count = ItemExchangeRod.getInventoryItemCount(player, stack, block, meta);
        if (!player.field_70170_p.field_72995_K) {
            ItemsRemainingRenderHandler.set(new ItemStack(block, 1, meta), count);
        }
    }
    
    private boolean setBlock(final ItemStack stack, final Block block, final int meta) {
        if (Item.func_150898_a(block) != Items.field_190931_a) {
            ItemNBTHelper.setString(stack, "blockName", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString());
            ItemNBTHelper.setInt(stack, "blockMeta", meta);
            return true;
        }
        return false;
    }
    
    private static void setSize(final ItemStack stack, final int size) {
        ItemNBTHelper.setInt(stack, "size", size | 0x1);
    }
    
    public static int getSize(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "size", 3) | 0x1;
    }
    
    public static Block getBlock(final ItemStack stack) {
        final Block block = Block.func_149684_b(getBlockName(stack));
        if (block == null) {
            return Blocks.field_150350_a;
        }
        return block;
    }
    
    public static String getBlockName(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "blockName", "");
    }
    
    public static int getBlockMeta(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "blockMeta", 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List par3List, final ITooltipFlag flags) {
        final Block block = getBlock(par1ItemStack);
        final int size = getSize(par1ItemStack);
        par3List.add(size + " x " + size);
        if (block != null && block != Blocks.field_150350_a) {
            par3List.add(new ItemStack(block, 1, getBlockMeta(par1ItemStack)).func_82833_r());
        }
    }
}
