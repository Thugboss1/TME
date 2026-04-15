// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import ic2.core.item.type.CellType;
import net.minecraftforge.fluids.FluidRegistry;
import ic2.core.util.LiquidUtil;
import ic2.core.item.upgrade.ItemUpgradeModule;
import ic2.core.IC2;
import net.minecraft.tileentity.TileEntity;
import ic2.core.block.reactor.tileentity.TileEntityNuclearReactorElectric;
import net.minecraft.item.Item;
import ic2.core.IC2Potion;
import ic2.core.item.armor.ItemArmorHazmat;
import ic2.core.item.type.IRadioactiveItemType;
import ic2.core.block.BlockSheet;
import ic2.core.ref.BlockName;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPistonBase;
import ic2.api.recipe.Recipes;
import ic2.core.ref.FluidName;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import ic2.core.util.Util;
import net.minecraft.util.ActionResult;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import ic2.core.util.StackUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import ic2.core.ref.ItemName;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import ic2.core.ref.TeBlock;

public class ItemHandlers
{
    public static ItemMulti.IItemRightClickHandler cfPowderApply;
    public static ItemMulti.IItemRightClickHandler scrapBoxUnpack;
    public static ItemMulti.IItemUseHandler resinUse;
    public static ItemMulti.IItemUpdateHandler radioactiveUpdate;
    public static TeBlock.ITePlaceHandler reactorChamberPlace;
    public static ItemMulti.IItemRightClickHandler openAdvancedUpgradeGUI;
    public static ItemMulti.IItemUseHandler emptyCellFill;
    
    public static ItemMulti.IItemUseHandler getFluidPlacer(final Block type) {
        return new ItemMulti.IItemUseHandler() {
            @Override
            public EnumActionResult onUse(final ItemStack stack, final EntityPlayer player, BlockPos pos, final EnumHand hand, final EnumFacing side) {
                assert stack.func_77973_b() == ItemName.misc_resource.getInstance();
                final World world = player.func_130014_f_();
                if (!world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
                    pos = pos.func_177972_a(side);
                }
                if (player.func_175151_a(pos, side, stack) && world.func_190527_a(type, pos, false, side, (Entity)null)) {
                    final IBlockState placedState = type.getStateForPlacement(world, pos, side, 0.0f, 0.0f, 0.0f, 0, (EntityLivingBase)player, hand);
                    world.func_175656_a(pos, placedState);
                    final SoundType sound = placedState.func_177230_c().getSoundType(placedState, world, pos, (Entity)player);
                    world.func_184133_a(player, pos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
                    StackUtil.consumeOrError(player, hand, 1);
                    return EnumActionResult.SUCCESS;
                }
                return EnumActionResult.FAIL;
            }
        };
    }
    
    static {
        ItemHandlers.cfPowderApply = new ItemMulti.IItemRightClickHandler() {
            @Override
            public ActionResult<ItemStack> onRightClick(ItemStack stack, final EntityPlayer player, final EnumHand hand) {
                final RayTraceResult position = Util.traceBlocks(player, true);
                if (position == null) {
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
                }
                if (position.field_72313_a == RayTraceResult.Type.BLOCK) {
                    final World world = player.func_130014_f_();
                    if (!world.canMineBlockBody(player, position.func_178782_a())) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
                    }
                    if (world.func_180495_p(position.func_178782_a()).func_177230_c() == Blocks.field_150355_j) {
                        stack = StackUtil.decSize(stack);
                        world.func_175656_a(position.func_178782_a(), FluidName.construction_foam.getInstance().getBlock().func_176223_P());
                        new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
        };
        ItemHandlers.scrapBoxUnpack = new ItemMulti.IItemRightClickHandler() {
            @Override
            public ActionResult<ItemStack> onRightClick(ItemStack stack, final EntityPlayer player, final EnumHand hand) {
                if (!player.func_130014_f_().field_72995_K) {
                    final ItemStack drop = Recipes.scrapboxDrops.getDrop(stack, false);
                    if (drop != null && player.func_71019_a(drop, false) != null && !player.field_71075_bZ.field_75098_d) {
                        stack = StackUtil.decSize(stack);
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
        };
        ItemHandlers.resinUse = new ItemMulti.IItemUseHandler() {
            @Override
            public EnumActionResult onUse(final ItemStack stack, final EntityPlayer player, BlockPos pos, final EnumHand hand, final EnumFacing side) {
                final World world = player.func_130014_f_();
                final IBlockState state = world.func_180495_p(pos);
                if (state.func_177230_c() == Blocks.field_150331_J && state.func_177229_b((IProperty)BlockPistonBase.field_176387_N) == side) {
                    final IBlockState newState = Blocks.field_150320_F.func_176223_P().func_177226_a((IProperty)BlockPistonBase.field_176387_N, (Comparable)side).func_177226_a((IProperty)BlockPistonBase.field_176320_b, state.func_177229_b((IProperty)BlockPistonBase.field_176320_b));
                    world.func_180501_a(pos, newState, 3);
                    if (!player.field_71075_bZ.field_75098_d) {
                        StackUtil.consumeOrError(player, hand, 1);
                    }
                    return EnumActionResult.SUCCESS;
                }
                if (side != EnumFacing.UP) {
                    return EnumActionResult.PASS;
                }
                pos = pos.func_177984_a();
                if (!state.func_177230_c().isAir(state, (IBlockAccess)world, pos) || !BlockName.sheet.getInstance().func_176198_a(world, pos, side)) {
                    return EnumActionResult.PASS;
                }
                world.func_175656_a(pos, BlockName.sheet.getBlockState(BlockSheet.SheetType.resin));
                if (!player.field_71075_bZ.field_75098_d) {
                    StackUtil.consumeOrError(player, hand, 1);
                }
                return EnumActionResult.PASS;
            }
        };
        ItemHandlers.radioactiveUpdate = new ItemMulti.IItemUpdateHandler() {
            @Override
            public void onUpdate(final ItemStack stack, final World world, final Entity rawEntity, final int slotIndex, final boolean isCurrentItem) {
                final Item item = stack.func_77973_b();
                if (item == null || !(item instanceof ItemMulti)) {
                    return;
                }
                final Object rawType = ((ItemMulti)item).getType(stack);
                if (!(rawType instanceof IRadioactiveItemType)) {
                    return;
                }
                final IRadioactiveItemType type = (IRadioactiveItemType)rawType;
                if (!(rawEntity instanceof EntityLivingBase)) {
                    return;
                }
                final EntityLivingBase entity = (EntityLivingBase)rawEntity;
                if (ItemArmorHazmat.hasCompleteHazmat(entity)) {
                    return;
                }
                IC2Potion.radiation.applyTo(entity, type.getRadiationDuration() * 20, type.getRadiationAmplifier());
            }
        };
        ItemHandlers.reactorChamberPlace = new TeBlock.ITePlaceHandler() {
            @Override
            public boolean canReplace(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
                int count = 0;
                for (final EnumFacing dir : EnumFacing.field_82609_l) {
                    final TileEntity te = world.func_175625_s(pos.func_177972_a(dir));
                    if (te instanceof TileEntityNuclearReactorElectric) {
                        ++count;
                    }
                }
                return count == 1;
            }
        };
        ItemHandlers.openAdvancedUpgradeGUI = new ItemMulti.IItemRightClickHandler() {
            @Override
            public ActionResult<ItemStack> onRightClick(final ItemStack stack, final EntityPlayer player, final EnumHand hand) {
                assert stack.func_77973_b() == ItemName.upgrade.getInstance();
                if (IC2.platform.isSimulating()) {
                    IC2.platform.launchGui(player, ((ItemUpgradeModule)stack.func_77973_b()).getInventory(player, stack));
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
            }
        };
        ItemHandlers.emptyCellFill = new ItemMulti.IItemUseHandler() {
            @Override
            public EnumActionResult onUse(final ItemStack stack, final EntityPlayer player, BlockPos pos, final EnumHand hand, final EnumFacing side) {
                assert stack.func_77973_b() == ItemName.cell.getInstance();
                final World world = player.func_130014_f_();
                final RayTraceResult position = Util.traceBlocks(player, true);
                if (position == null) {
                    return EnumActionResult.FAIL;
                }
                if (position.field_72313_a == RayTraceResult.Type.BLOCK) {
                    pos = position.func_178782_a();
                    if (!world.canMineBlockBody(player, pos)) {
                        return EnumActionResult.FAIL;
                    }
                    if (!player.func_175151_a(pos, position.field_178784_b, player.func_184586_b(hand))) {
                        return EnumActionResult.FAIL;
                    }
                    final LiquidUtil.LiquidData data = LiquidUtil.getLiquid(world, pos);
                    if (data != null && data.isSource) {
                        if (data.liquid == FluidRegistry.WATER && StackUtil.storeInventoryItem(ItemName.cell.getItemStack(CellType.water), player, true)) {
                            world.func_175698_g(pos);
                            StackUtil.consumeOrError(player, hand, 1);
                            StackUtil.storeInventoryItem(ItemName.cell.getItemStack(CellType.water), player, false);
                            return EnumActionResult.SUCCESS;
                        }
                        if (data.liquid == FluidRegistry.LAVA && StackUtil.storeInventoryItem(ItemName.cell.getItemStack(CellType.lava), player, true)) {
                            world.func_175698_g(pos);
                            StackUtil.consumeOrError(player, hand, 1);
                            StackUtil.storeInventoryItem(ItemName.cell.getItemStack(CellType.lava), player, false);
                            return EnumActionResult.SUCCESS;
                        }
                    }
                }
                return EnumActionResult.PASS;
            }
        };
    }
}
