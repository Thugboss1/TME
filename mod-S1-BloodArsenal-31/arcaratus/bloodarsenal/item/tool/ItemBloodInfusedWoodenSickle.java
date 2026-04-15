// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import java.util.Collection;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.registry.Constants;

public class ItemBloodInfusedWoodenSickle extends Wooden
{
    private final int RANGE = 1;
    
    public ItemBloodInfusedWoodenSickle() {
        super("sickle", 1.6f, Constants.Item.SICKLE_EFFECTIVE_ON);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (!Constants.Item.SICKLE_EFFECTIVE_ON.contains(state.func_177230_c())) {
            return false;
        }
        final boolean silkTouch = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, itemStack) > 0;
        final int fortuneLvl = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack);
        if (!world.field_72995_K) {
            final Iterable<BlockPos.MutableBlockPos> positions = BlockPos.func_177975_b(pos.func_177982_a(-1, -1, -1), pos.func_177982_a(1, 1, 1));
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            int damage = 0;
            for (final BlockPos.MutableBlockPos blockPos : positions) {
                final IBlockState blockState = world.func_180495_p((BlockPos)blockPos);
                final Block block = blockState.func_177230_c();
                if (block.isAir(blockState, (IBlockAccess)world, (BlockPos)blockPos)) {
                    continue;
                }
                if (!Constants.Item.SICKLE_EFFECTIVE_ON.contains(block)) {
                    continue;
                }
                final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, (BlockPos)blockPos, blockState, player);
                if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                    continue;
                }
                if (event.getResult() == Event.Result.DENY) {
                    continue;
                }
                if (blockState.func_185887_b(world, (BlockPos)blockPos) == -1.0f || !world.canMineBlockBody(player, (BlockPos)blockPos)) {
                    continue;
                }
                if (silkTouch) {
                    if (block instanceof IShearable) {
                        drops.addAll((Collection)((IShearable)block).onSheared(itemStack, (IBlockAccess)world, (BlockPos)blockPos, fortuneLvl));
                        ++damage;
                    }
                    else if (block.canSilkHarvest(world, (BlockPos)blockPos, world.func_180495_p((BlockPos)blockPos), player)) {
                        drops.add((Object)new ItemStack(block, 1, block.func_176201_c(blockState)));
                        ++damage;
                    }
                    else {
                        final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, (BlockPos)blockPos, blockState, fortuneLvl);
                        drops.addAll((Collection)itemDrops);
                        ++damage;
                    }
                }
                else {
                    final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, (BlockPos)blockPos, blockState, fortuneLvl);
                    drops.addAll((Collection)itemDrops);
                    ++damage;
                }
                world.func_175698_g((BlockPos)blockPos);
                BloodArsenalUtils.dropStacks(drops, world, (BlockPos)blockPos);
                drops.clear();
            }
            itemStack.func_96631_a(damage, ItemBloodInfusedWoodenSickle.field_77697_d, (EntityPlayerMP)player);
        }
        return false;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack itemStack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, itemStack)) {
            return EnumActionResult.FAIL;
        }
        final int hook = ForgeEventFactory.onHoeUse(itemStack, player, world, pos);
        if (hook != 0) {
            return (hook > 0) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (facing != EnumFacing.DOWN && world.func_175623_d(pos.func_177984_a())) {
            if (block == Blocks.field_150349_c || block == Blocks.field_185774_da) {
                BloodArsenalUtils.tillBlock(itemStack, player, world, pos, Blocks.field_150458_ak.func_176223_P());
                return EnumActionResult.SUCCESS;
            }
            if (block == Blocks.field_150346_d) {
                switch ((BlockDirt.DirtType)iblockstate.func_177229_b((IProperty)BlockDirt.field_176386_a)) {
                    case DIRT: {
                        BloodArsenalUtils.tillBlock(itemStack, player, world, pos, Blocks.field_150458_ak.func_176223_P());
                        return EnumActionResult.SUCCESS;
                    }
                    case COARSE_DIRT: {
                        BloodArsenalUtils.tillBlock(itemStack, player, world, pos, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT));
                        return EnumActionResult.SUCCESS;
                    }
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedWoodenSickle.field_111210_e, "Weapon modifier", 1.75, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedWoodenSickle.field_185050_h, "Tool modifier", -1.2, 0));
        }
        return multimap;
    }
}
