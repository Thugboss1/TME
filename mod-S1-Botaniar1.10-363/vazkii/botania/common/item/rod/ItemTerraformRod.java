// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.api.subtile.ISpecialFlower;
import net.minecraft.block.BlockFlower;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.item.IBlockProvider;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemTerraformRod extends ItemMod implements IManaUsingItem, IBlockProvider
{
    private static final int COST_PER = 55;
    private static final List<String> validBlocks;
    
    public ItemTerraformRod() {
        super("terraformRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        if (count != this.func_77626_a(stack) && count % 10 == 0 && living instanceof EntityPlayer) {
            this.terraform(stack, living.field_70170_p, (EntityPlayer)living);
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    private void terraform(final ItemStack par1ItemStack, final World world, final EntityPlayer player) {
        final int range = IManaProficiencyArmor.Helper.hasProficiency(player, par1ItemStack) ? 22 : 16;
        final BlockPos startCenter = new BlockPos((Entity)player).func_177977_b();
        if (startCenter.func_177956_o() < world.func_181545_F()) {
            return;
        }
        final List<CoordsWithBlock> blocks = new ArrayList<CoordsWithBlock>();
        for (final BlockPos pos : BlockPos.func_177975_b(startCenter.func_177982_a(-range, -range, -range), startCenter.func_177982_a(range, range, range))) {
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c() == Blocks.field_150350_a) {
                continue;
            }
            if (Item.func_150898_a(state.func_177230_c()) == Items.field_190931_a) {
                continue;
            }
            final int[] oreIDs;
            final int[] ids = oreIDs = OreDictionary.getOreIDs(new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state)));
            final int length = oreIDs.length;
            int j = 0;
            while (j < length) {
                final int id = oreIDs[j];
                if (ItemTerraformRod.validBlocks.contains(OreDictionary.getOreName(id))) {
                    final List<BlockPos> airBlocks = new ArrayList<BlockPos>();
                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                        final BlockPos pos_ = pos.func_177972_a(dir);
                        final Block block_ = world.func_180495_p(pos_).func_177230_c();
                        if (block_.isAir(world.func_180495_p(pos_), (IBlockAccess)world, pos_) || block_.func_176200_f((IBlockAccess)world, pos_) || (block_ instanceof BlockFlower && !(block_ instanceof ISpecialFlower)) || block_ == Blocks.field_150398_cm) {
                            airBlocks.add(pos_);
                        }
                    }
                    if (airBlocks.isEmpty()) {
                        break;
                    }
                    if (pos.func_177956_o() > startCenter.func_177956_o()) {
                        blocks.add(new CoordsWithBlock(pos, Blocks.field_150350_a));
                        break;
                    }
                    for (final BlockPos coords : airBlocks) {
                        if (world.func_180495_p(coords.func_177977_b()).func_177230_c() != Blocks.field_150350_a) {
                            blocks.add(new CoordsWithBlock(coords, Blocks.field_150346_d));
                        }
                    }
                    break;
                }
                else {
                    ++j;
                }
            }
        }
        final int cost = 55 * blocks.size();
        if (world.field_72995_K || ManaItemHandler.requestManaExactForTool(par1ItemStack, player, cost, true)) {
            if (!world.field_72995_K) {
                for (final CoordsWithBlock block : blocks) {
                    world.func_175656_a((BlockPos)block, block.block.func_176223_P());
                }
            }
            if (!blocks.isEmpty()) {
                for (int i = 0; i < 10; ++i) {
                    world.func_184148_a(player, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187755_eF, SoundCategory.BLOCKS, 1.0f, 0.4f);
                }
                for (int i = 0; i < 120; ++i) {
                    Botania.proxy.sparkleFX(startCenter.func_177958_n() - range + range * 2 * Math.random(), startCenter.func_177956_o() + 2 + (Math.random() - 0.5) * 2.0, startCenter.func_177952_p() - range + range * 2 * Math.random(), 0.35f, 0.2f, 0.05f, 2.0f, 5);
                }
            }
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean provideBlock(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        return block == Blocks.field_150346_d && meta == 0 && (!doit || ManaItemHandler.requestManaExactForTool(requestor, player, 75, true));
    }
    
    @Override
    public int getBlockCount(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta) {
        if (block == Blocks.field_150346_d && meta == 0) {
            return -1;
        }
        return 0;
    }
    
    static {
        validBlocks = (List)ImmutableList.of((Object)"stone", (Object)"dirt", (Object)"grass", (Object)"sand", (Object)"gravel", (Object)"hardenedClay", (Object)"snowLayer", (Object)"mycelium", (Object)"podzol", (Object)"sandstone", (Object)"blockDiorite", (Object)"stoneDiorite", (Object[])new String[] { "blockGranite", "stoneGranite", "blockAndesite", "stoneAndesite", "marble", "blockMarble", "limestone", "blockLimestone" });
    }
    
    private static class CoordsWithBlock extends BlockPos
    {
        private final Block block;
        
        private CoordsWithBlock(final BlockPos pos, final Block block) {
            super(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            this.block = block;
        }
    }
}
