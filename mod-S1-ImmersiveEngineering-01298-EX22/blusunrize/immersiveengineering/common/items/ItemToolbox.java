// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration2;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.function.BiPredicate;
import blusunrize.immersiveengineering.api.tool.ToolboxHandler;
import com.google.common.collect.Sets;
import blusunrize.immersiveengineering.common.Config;
import java.util.Set;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class ItemToolbox extends ItemInternalStorage implements IEItemInterfaces.IGuiItem
{
    public static final int SLOT_COUNT = 23;
    
    public ItemToolbox() {
        super("toolbox", 1, new String[0]);
        ToolboxHandler.addToolType(new Predicate<ItemStack>() {
            final Set<String> set = Sets.newHashSet((Object[])Config.IEConfig.Tools.toolbox_tools);
            
            @Override
            public boolean test(final ItemStack stack) {
                return this.set.contains(stack.func_77973_b().getRegistryName().toString());
            }
        });
        ToolboxHandler.addFoodType(new Predicate<ItemStack>() {
            final Set<String> set = Sets.newHashSet((Object[])Config.IEConfig.Tools.toolbox_foods);
            
            @Override
            public boolean test(final ItemStack stack) {
                return this.set.contains(stack.func_77973_b().getRegistryName().toString());
            }
        });
        ToolboxHandler.addWiringType(new BiPredicate<ItemStack, World>() {
            final Set<String> set = Sets.newHashSet((Object[])Config.IEConfig.Tools.toolbox_wiring);
            
            @Override
            public boolean test(final ItemStack stack, final World world) {
                return this.set.contains(stack.func_77973_b().getRegistryName().toString());
            }
        });
    }
    
    @Override
    public int getGuiID(final ItemStack stack) {
        return 66;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            CommonProxy.openGuiForItem(player, (hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(side);
        }
        if (stack.func_190916_E() != 0 && player.func_175151_a(pos, side, stack) && world.func_190527_a((Block)IEContent.blockMetalDecoration2, pos, false, side, (Entity)null)) {
            final IBlockState toolbox = IEContent.blockMetalDecoration2.func_176203_a(BlockTypes_MetalDecoration2.TOOLBOX.getMeta());
            if (world.func_180501_a(pos, toolbox, 3)) {
                IEContent.blockMetalDecoration2.onIEBlockPlacedBy(world, pos, toolbox, side, hitX, hitY, hitZ, (EntityLivingBase)player, stack);
                final SoundType soundtype = world.func_180495_p(pos).func_177230_c().getSoundType(world.func_180495_p(pos), world, pos, (Entity)player);
                world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 23;
    }
}
