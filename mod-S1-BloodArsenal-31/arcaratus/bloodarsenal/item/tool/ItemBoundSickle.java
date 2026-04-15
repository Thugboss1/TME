// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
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
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import java.util.Collection;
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
import net.minecraftforge.common.IShearable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.state.IBlockState;
import arcaratus.bloodarsenal.registry.Constants;
import WayofTime.bloodmagic.client.IMeshProvider;

public class ItemBoundSickle extends ItemBoundTool implements IMeshProvider
{
    private final int RANGE = 3;
    
    public ItemBoundSickle() {
        super("sickle", 5.0f, Constants.Item.SICKLE_EFFECTIVE_ON);
    }
    
    public boolean func_150897_b(final IBlockState state) {
        return state.func_177230_c() instanceof IPlantable || state.func_177230_c() instanceof IShearable;
    }
    
    @Override
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return (state.func_177230_c() instanceof IPlantable) ? this.field_77864_a : super.func_150893_a(stack, state);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        final boolean silkTouch = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, itemStack) > 0;
        final int fortuneLvl = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack);
        if (!world.field_72995_K) {
            final Iterable<BlockPos.MutableBlockPos> positions = BlockPos.func_177975_b(pos.func_177982_a(-3, -3, -3), pos.func_177982_a(3, 3, 3));
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            final int damage = 0;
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
                if (blockState.func_185887_b(world, (BlockPos)blockPos) == -1.0f) {
                    continue;
                }
                final float strengthVsBlock = this.func_150893_a(itemStack, blockState);
                if (strengthVsBlock <= 1.1f || !world.canMineBlockBody(player, (BlockPos)blockPos)) {
                    continue;
                }
                if (silkTouch) {
                    if (block instanceof IShearable) {
                        drops.addAll((Collection)((IShearable)block).onSheared(itemStack, (IBlockAccess)world, (BlockPos)blockPos, fortuneLvl));
                    }
                    else if (block.canSilkHarvest(world, (BlockPos)blockPos, world.func_180495_p((BlockPos)blockPos), player)) {
                        drops.add((Object)new ItemStack(block, 1, block.func_176201_c(blockState)));
                    }
                    else {
                        final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, (BlockPos)blockPos, blockState, fortuneLvl);
                        drops.addAll((Collection)itemDrops);
                    }
                }
                else {
                    final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, (BlockPos)blockPos, blockState, fortuneLvl);
                    drops.addAll((Collection)itemDrops);
                }
                world.func_175698_g((BlockPos)blockPos);
                BloodArsenalUtils.dropStacks(drops, world, (BlockPos)blockPos);
                drops.clear();
            }
            itemStack.func_96631_a(damage, ItemBoundSickle.field_77697_d, (EntityPlayerMP)player);
        }
        return false;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        return true;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState block, final BlockPos pos, final EntityLivingBase entityLiving) {
        return true;
    }
    
    @Override
    protected void onBoundRelease(final ItemStack itemStack, final World world, final EntityPlayer player, final int charge) {
        if (world.field_72995_K) {
            return;
        }
        final boolean silkTouch = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, itemStack) > 0;
        final int fortuneLvl = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack);
        final int range = charge / 3;
        final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final BlockPos playerPos = player.func_180425_c();
        for (int i = -range; i <= range; ++i) {
            for (int j = 0; j <= 2 * range; ++j) {
                for (int k = -range; k <= range; ++k) {
                    final BlockPos blockPos = playerPos.func_177982_a(i, j, k);
                    final IBlockState blockState = world.func_180495_p(blockPos);
                    final Block block = blockState.func_177230_c();
                    if (!block.isAir(blockState, (IBlockAccess)world, blockPos)) {
                        if (Constants.Item.SICKLE_EFFECTIVE_ON.contains(block)) {
                            final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, blockPos, blockState, player);
                            if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
                                if (event.getResult() != Event.Result.DENY) {
                                    if (blockState.func_185887_b(world, blockPos) != -1.0f && world.canMineBlockBody(player, blockPos)) {
                                        if (silkTouch) {
                                            if (block instanceof IShearable) {
                                                drops.addAll((Collection)((IShearable)block).onSheared(itemStack, (IBlockAccess)world, blockPos, fortuneLvl));
                                            }
                                            else if (block.canSilkHarvest(world, blockPos, world.func_180495_p(blockPos), player)) {
                                                drops.add((Object)new ItemStack(block, 1, block.func_176201_c(blockState)));
                                            }
                                            else {
                                                final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                                                block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, blockPos, blockState, fortuneLvl);
                                                drops.addAll((Collection)itemDrops);
                                            }
                                        }
                                        else {
                                            final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                                            block.getDrops((NonNullList)itemDrops, (IBlockAccess)world, blockPos, blockState, fortuneLvl);
                                            drops.addAll((Collection)itemDrops);
                                        }
                                        world.func_175698_g(blockPos);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemStack, world, (Entity)player, (int)(Math.pow(charge, 3.0) / 2.7)));
        world.func_72876_a((Entity)player, (double)playerPos.func_177958_n(), (double)playerPos.func_177956_o(), (double)playerPos.func_177952_p(), 0.1f, false);
        BloodArsenalUtils.dropStacks(drops, world, playerPos.func_177982_a(0, 1, 0));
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
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBoundSickle.field_111210_e, "Weapon modifier", this.getActivated(stack) ? 6.0 : 2.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBoundSickle.field_185050_h, "Tool modifier", -3.0, 0));
        }
        return multimap;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("bound_sickle");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=true");
        variants.accept("active=false");
    }
}
