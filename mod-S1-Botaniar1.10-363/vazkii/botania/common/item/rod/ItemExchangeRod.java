// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.client.core.handler.ItemsRemainingRenderHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import vazkii.botania.api.BotaniaAPI;
import java.util.Iterator;
import vazkii.botania.api.item.IBlockProvider;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.init.Blocks;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import java.util.ArrayList;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import vazkii.botania.common.block.BlockCamo;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.item.IWireframeCoordinateListProvider;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemExchangeRod extends ItemMod implements IManaUsingItem, IWireframeCoordinateListProvider
{
    private static final int RANGE = 3;
    private static final int COST = 40;
    private static final String TAG_BLOCK_NAME = "blockName";
    private static final String TAG_BLOCK_META = "blockMeta";
    private static final String TAG_TARGET_BLOCK_NAME = "targetBlockName";
    private static final String TAG_TARGET_BLOCK_META = "targetBlockMeta";
    private static final String TAG_SWAPPING = "swapping";
    private static final String TAG_SELECT_X = "selectX";
    private static final String TAG_SELECT_Y = "selectY";
    private static final String TAG_SELECT_Z = "selectZ";
    private static final String TAG_EXTRA_RANGE = "extraRange";
    
    public ItemExchangeRod() {
        super("exchangeRod");
        this.func_77625_d(1);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState wstate = world.func_180495_p(pos);
        if (player.func_70093_af()) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile == null && BlockCamo.isValidBlock(wstate)) {
                final Item item = Item.func_150898_a(wstate.func_177230_c());
                this.setBlock(stack, wstate.func_177230_c(), item.func_77614_k() ? wstate.func_177230_c().func_176201_c(wstate) : 0);
                player.func_184201_a((hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND, stack);
                this.displayRemainderCounter(player, stack);
                return EnumActionResult.SUCCESS;
            }
        }
        else if (this.canExchange(stack) && !ItemNBTHelper.getBoolean(stack, "swapping", false)) {
            final Block block = getBlock(stack);
            final int meta = getBlockMeta(stack);
            final List<BlockPos> swap = this.getBlocksToSwap(world, stack, block.func_176203_a(meta), pos, null);
            if (swap.size() > 0) {
                ItemNBTHelper.setBoolean(stack, "swapping", true);
                ItemNBTHelper.setInt(stack, "selectX", pos.func_177958_n());
                ItemNBTHelper.setInt(stack, "selectY", pos.func_177956_o());
                ItemNBTHelper.setInt(stack, "selectZ", pos.func_177952_p());
                this.setTargetBlock(stack, wstate.func_177230_c(), wstate.func_177230_c().func_176201_c(wstate));
                if (world.field_72995_K) {
                    player.func_184609_a(hand);
                }
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    @SubscribeEvent
    public void onLeftClick(final PlayerInteractEvent.LeftClickBlock event) {
        final ItemStack stack = event.getItemStack();
        if (!stack.func_190926_b() && stack.func_77973_b() == this && this.canExchange(stack) && ManaItemHandler.requestManaExactForTool(stack, event.getEntityPlayer(), 40, false) && this.exchange(event.getWorld(), event.getEntityPlayer(), event.getPos(), stack, getBlock(stack).func_176203_a(getBlockMeta(stack)))) {
            ManaItemHandler.requestManaExactForTool(stack, event.getEntityPlayer(), 40, true);
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int something, final boolean somethingelse) {
        if (!this.canExchange(stack) || !(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        final int extraRange = ItemNBTHelper.getInt(stack, "extraRange", 1);
        final int extraRangeNew = IManaProficiencyArmor.Helper.hasProficiency(player, stack) ? 3 : 1;
        if (extraRange != extraRangeNew) {
            ItemNBTHelper.setInt(stack, "extraRange", extraRangeNew);
        }
        final Block block = getBlock(stack);
        final int meta = getBlockMeta(stack);
        if (ItemNBTHelper.getBoolean(stack, "swapping", false)) {
            if (!ManaItemHandler.requestManaExactForTool(stack, player, 40, false)) {
                ItemNBTHelper.setBoolean(stack, "swapping", false);
                return;
            }
            final int x = ItemNBTHelper.getInt(stack, "selectX", 0);
            final int y = ItemNBTHelper.getInt(stack, "selectY", 0);
            final int z = ItemNBTHelper.getInt(stack, "selectZ", 0);
            final Block targetBlock = getTargetBlock(stack);
            final int targetMeta = getTargetBlockMeta(stack);
            final List<BlockPos> swap = this.getBlocksToSwap(world, stack, block.func_176203_a(meta), new BlockPos(x, y, z), targetBlock.func_176203_a(targetMeta));
            if (swap.size() == 0) {
                ItemNBTHelper.setBoolean(stack, "swapping", false);
                return;
            }
            final BlockPos coords = swap.get(world.field_73012_v.nextInt(swap.size()));
            final boolean exchange = this.exchange(world, player, coords, stack, block.func_176203_a(meta));
            if (exchange) {
                ManaItemHandler.requestManaExactForTool(stack, player, 40, true);
            }
            else {
                ItemNBTHelper.setBoolean(stack, "swapping", false);
            }
        }
    }
    
    public List<BlockPos> getBlocksToSwap(final World world, final ItemStack stack, final IBlockState swapState, final BlockPos pos, IBlockState targetState) {
        if (targetState == null) {
            targetState = world.func_180495_p(pos);
        }
        final List<BlockPos> coordsList = new ArrayList<BlockPos>();
        for (int effRange = 3 + ItemNBTHelper.getInt(stack, "extraRange", 1) - 1, offsetX = -effRange; offsetX <= effRange; ++offsetX) {
            for (int offsetY = -effRange; offsetY <= effRange; ++offsetY) {
                for (int offsetZ = -effRange; offsetZ <= effRange; ++offsetZ) {
                    final BlockPos pos_ = pos.func_177982_a(offsetX, offsetY, offsetZ);
                    final IBlockState currentState = world.func_180495_p(pos_);
                    if (currentState == targetState) {
                        if (currentState != swapState) {
                            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                                final BlockPos adjPos = pos_.func_177972_a(dir);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                if (!adjState.isSideSolid((IBlockAccess)world, adjPos, dir.func_176734_d())) {
                                    coordsList.add(pos_);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return coordsList;
    }
    
    public boolean exchange(final World world, final EntityPlayer player, final BlockPos pos, final ItemStack stack, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            return false;
        }
        final ItemStack placeStack = removeFromInventory(player, stack, state.func_177230_c(), state.func_177230_c().func_176201_c(state), false);
        if (!placeStack.func_190926_b()) {
            final IBlockState stateAt = world.func_180495_p(pos);
            final Block blockAt = stateAt.func_177230_c();
            if (!blockAt.isAir(world.func_180495_p(pos), (IBlockAccess)world, pos) && stateAt.func_185903_a(player, world, pos) > 0.0f && stateAt != state) {
                if (!world.field_72995_K) {
                    world.func_175655_b(pos, !player.field_71075_bZ.field_75098_d);
                    if (!player.field_71075_bZ.field_75098_d) {
                        removeFromInventory(player, stack, state.func_177230_c(), state.func_177230_c().func_176201_c(state), true);
                    }
                    world.func_180501_a(pos, state, 3);
                    state.func_177230_c().func_180633_a(world, pos, state, (EntityLivingBase)player, placeStack);
                }
                this.displayRemainderCounter(player, stack);
                return true;
            }
        }
        return false;
    }
    
    public boolean canExchange(final ItemStack stack) {
        final Block block = getBlock(stack);
        return block != null && block != Blocks.field_150350_a;
    }
    
    public static ItemStack removeFromInventory(final EntityPlayer player, final IItemHandler inv, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        final List<ItemStack> providers = new ArrayList<ItemStack>();
        for (int i = inv.getSlots() - 1; i >= 0; --i) {
            final ItemStack invStack = inv.getStackInSlot(i);
            if (!invStack.func_190926_b()) {
                final Item item = invStack.func_77973_b();
                if (item == Item.func_150898_a(block) && invStack.func_77952_i() == meta) {
                    return inv.extractItem(i, 1, !doit);
                }
                if (item instanceof IBlockProvider) {
                    providers.add(invStack);
                }
            }
        }
        for (final ItemStack provStack : providers) {
            final IBlockProvider prov = (IBlockProvider)provStack.func_77973_b();
            if (prov.provideBlock(player, stack, provStack, block, meta, doit)) {
                return new ItemStack(block, 1, meta);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack removeFromInventory(final EntityPlayer player, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        if (player.field_71075_bZ.field_75098_d) {
            return new ItemStack(block, 1, meta);
        }
        ItemStack outStack = removeFromInventory(player, (IItemHandler)BotaniaAPI.internalHandler.getBaublesInventoryWrapped(player), stack, block, meta, doit);
        if (outStack.func_190926_b()) {
            outStack = removeFromInventory(player, (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null), stack, block, meta, doit);
        }
        return outStack;
    }
    
    public static int getInventoryItemCount(final EntityPlayer player, final ItemStack stack, final Block block, final int meta) {
        if (player.field_71075_bZ.field_75098_d) {
            return -1;
        }
        final int baubleCount = getInventoryItemCount(player, (IItemHandler)BotaniaAPI.internalHandler.getBaublesInventoryWrapped(player), stack, block, meta);
        if (baubleCount == -1) {
            return -1;
        }
        final int count = getInventoryItemCount(player, (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null), stack, block, meta);
        if (count == -1) {
            return -1;
        }
        return count + baubleCount;
    }
    
    public static int getInventoryItemCount(final EntityPlayer player, final IItemHandler inv, final ItemStack stack, final Block block, final int meta) {
        if (player.field_71075_bZ.field_75098_d) {
            return -1;
        }
        int count = 0;
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack invStack = inv.getStackInSlot(i);
            if (!invStack.func_190926_b()) {
                final Item item = invStack.func_77973_b();
                if (item == Item.func_150898_a(block) && invStack.func_77952_i() == meta) {
                    count += invStack.func_190916_E();
                }
                if (item instanceof IBlockProvider) {
                    final IBlockProvider prov = (IBlockProvider)item;
                    final int provCount = prov.getBlockCount(player, stack, invStack, block, meta);
                    if (provCount == -1) {
                        return -1;
                    }
                    count += provCount;
                }
            }
        }
        return count;
    }
    
    public void displayRemainderCounter(final EntityPlayer player, final ItemStack stack) {
        final Block block = getBlock(stack);
        final int meta = getBlockMeta(stack);
        final int count = getInventoryItemCount(player, stack, block, meta);
        if (!player.field_70170_p.field_72995_K) {
            ItemsRemainingRenderHandler.set(new ItemStack(block, 1, meta), count);
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    private boolean setBlock(final ItemStack stack, final Block block, final int meta) {
        ItemNBTHelper.setString(stack, "blockName", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString());
        ItemNBTHelper.setInt(stack, "blockMeta", meta);
        return true;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack par1ItemStack) {
        final Block block = getBlock(par1ItemStack);
        final int meta = getBlockMeta(par1ItemStack);
        return super.func_77653_i(par1ItemStack) + ((block == null) ? "" : (" (" + TextFormatting.GREEN + new ItemStack(block, 1, meta).func_82833_r() + TextFormatting.RESET + ")"));
    }
    
    public static String getBlockName(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "blockName", "");
    }
    
    public static Block getBlock(final ItemStack stack) {
        final Block block = Block.func_149684_b(getBlockName(stack));
        return block;
    }
    
    public static int getBlockMeta(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "blockMeta", 0);
    }
    
    private void setTargetBlock(final ItemStack stack, final Block block, final int meta) {
        ItemNBTHelper.setString(stack, "targetBlockName", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString());
        ItemNBTHelper.setInt(stack, "targetBlockMeta", meta);
    }
    
    public static String getTargetBlockName(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "targetBlockName", "");
    }
    
    public static Block getTargetBlock(final ItemStack stack) {
        final Block block = Block.func_149684_b(getTargetBlockName(stack));
        return block;
    }
    
    public static int getTargetBlockMeta(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "targetBlockMeta", 0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BlockPos> getWireframesToDraw(final EntityPlayer player, final ItemStack stack) {
        final ItemStack holding = player.func_184614_ca();
        if (holding != stack || !this.canExchange(stack)) {
            return (List<BlockPos>)ImmutableList.of();
        }
        final Block block = getBlock(stack);
        final int meta = getBlockMeta(stack);
        final RayTraceResult pos = Minecraft.func_71410_x().field_71476_x;
        if (pos != null && pos.func_178782_a() != null) {
            BlockPos bPos = pos.func_178782_a();
            Block targetBlock = null;
            int targetMeta = 0;
            if (ItemNBTHelper.getBoolean(stack, "swapping", false)) {
                bPos = new BlockPos(ItemNBTHelper.getInt(stack, "selectX", 0), ItemNBTHelper.getInt(stack, "selectY", 0), ItemNBTHelper.getInt(stack, "selectZ", 0));
                targetBlock = getTargetBlock(stack);
                targetMeta = getTargetBlockMeta(stack);
            }
            if (!player.field_70170_p.func_175623_d(bPos)) {
                final List<BlockPos> coordsList = this.getBlocksToSwap(player.field_70170_p, stack, block.func_176203_a(meta), bPos, (targetBlock == null) ? null : targetBlock.func_176203_a(targetMeta));
                for (final BlockPos coords : coordsList) {
                    if (coords.equals((Object)bPos)) {
                        coordsList.remove(coords);
                        break;
                    }
                }
                return coordsList;
            }
        }
        return (List<BlockPos>)ImmutableList.of();
    }
    
    @Override
    public BlockPos getSourceWireframe(final EntityPlayer player, final ItemStack stack) {
        return null;
    }
}
