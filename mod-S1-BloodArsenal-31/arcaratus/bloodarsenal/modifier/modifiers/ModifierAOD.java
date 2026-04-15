// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.Set;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumAction;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierAOD extends Modifier
{
    public ModifierAOD() {
        super("aod", Constants.Modifiers.AOD_COUNTER.length, EnumModifierType.ABILITY, EnumAction.BOW);
    }
    
    @Override
    public void onRelease(final ItemStack itemStack, final World world, final EntityPlayer player, final int charge, final int level) {
        if (world.field_72995_K) {
            return;
        }
        final boolean silkTouch = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, itemStack) > 0;
        final int fortuneLvl = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack);
        final int range = charge * (level + 1) / this.getMaxLevel();
        final Item item = itemStack.func_77973_b();
        final String name = (String)item.getToolClasses(itemStack).toArray()[0];
        final BlockPos playerPos = player.func_180425_c();
        final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
        final int cost = (int)(Math.pow(charge, 3.0) * (level + 1) / 2.7);
        if (name.equals("sword")) {
            final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(playerPos.func_177982_a(-range, 0, -range), playerPos.func_177982_a(range, 2 * range, range)));
            final double damage = (level + 1) * 2;
            for (final EntityLivingBase living : entities) {
                if (living == player) {
                    continue;
                }
                living.func_70097_a(DamageSource.field_76377_j, (float)(damage * ((level + 1) / this.getMaxLevel())));
                living.func_70652_k((Entity)player);
                NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemStack, world, (Entity)player, cost));
                modifiable.incrementModifierTracker(itemStack, this);
            }
            return;
        }
        final Set<Block> effectiveOn = BloodArsenalUtils.getEffectiveBlocksForTool(name);
        final Set<Material> materialEffOn = BloodArsenalUtils.getEffectiveMaterialsForTool(name);
        final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final boolean hasSmelting = modifiable.hasModifier("smelting");
        for (int i = -range; i <= range; ++i) {
            for (int j = 0; j <= 2 * range; ++j) {
                for (int k = -range; k <= range; ++k) {
                    final BlockPos blockPos = playerPos.func_177982_a(i, j, k);
                    final IBlockState blockState = world.func_180495_p(blockPos);
                    if (!blockState.func_177230_c().isAir(blockState, (IBlockAccess)world, blockPos)) {
                        for (final Material material : materialEffOn) {
                            if (blockState.func_185904_a() != material) {
                                continue;
                            }
                        }
                        if (effectiveOn.contains(blockState.func_177230_c())) {
                            final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, blockPos, blockState, player);
                            if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
                                if (event.getResult() != Event.Result.DENY) {
                                    if (blockState.func_185887_b(world, blockPos) != -1.0f) {
                                        final float strengthVsBlock = itemStack.func_150997_a(blockState);
                                        if (strengthVsBlock > 1.1f && world.canMineBlockBody(player, blockPos)) {
                                            if (silkTouch && blockState.func_177230_c().canSilkHarvest(world, blockPos, world.func_180495_p(blockPos), player)) {
                                                drops.add((Object)new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState)));
                                            }
                                            else if (hasSmelting) {
                                                final ItemStack blockStack = new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState));
                                                final ItemStack resultStack = FurnaceRecipes.func_77602_a().func_151395_a(blockStack);
                                                if (!resultStack.func_190926_b()) {
                                                    final boolean hasFortune = StasisModifiable.getModifiableFromStack(itemStack).hasModifier("fortunate");
                                                    if (level > 0 && hasFortune) {
                                                        final int fortune = ModifierAOD.random.nextInt(EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack) + 2) - 1;
                                                        drops.add((Object)ItemHandlerHelper.copyStackWithSize(resultStack, resultStack.func_190916_E() * (fortune + 1)));
                                                        modifiable.incrementModifierTracker(itemStack, this);
                                                    }
                                                    else if (level == 0 && !(resultStack.func_77973_b() instanceof ItemBlock)) {
                                                        drops.add((Object)new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState)));
                                                    }
                                                    else {
                                                        drops.add((Object)ItemHandlerHelper.copyStackWithSize(resultStack, resultStack.func_190916_E()));
                                                        modifiable.incrementModifierTracker(itemStack, this, 1.0);
                                                    }
                                                }
                                                else {
                                                    drops.add((Object)new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState)));
                                                }
                                            }
                                            else {
                                                final NonNullList<ItemStack> itemDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                                                blockState.func_177230_c().getDrops((NonNullList)itemDrops, (IBlockAccess)world, blockPos, world.func_180495_p(blockPos), fortuneLvl);
                                                drops.addAll((Collection)itemDrops);
                                            }
                                            world.func_175698_g(blockPos);
                                            modifiable.incrementModifierTracker(itemStack, this, 1.0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemStack, world, (Entity)player, cost));
        world.func_72876_a((Entity)player, (double)playerPos.func_177958_n(), (double)playerPos.func_177956_o(), (double)playerPos.func_177952_p(), 0.1f, false);
        BloodArsenalUtils.dropStacks(drops, world, playerPos.func_177982_a(0, 1, 0));
    }
}
