// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import java.util.Locale;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import java.util.List;
import java.util.Collections;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.api.subtile.ISpecialFlower;
import net.minecraft.block.BlockBush;
import java.util.ArrayList;
import vazkii.botania.api.item.IHornHarvestable;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumAction;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;

public class ItemGrassHorn extends ItemMod
{
    private static final int SUBTYPES = 3;
    
    public ItemGrassHorn() {
        super("grassHorn");
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_185043_a(new ResourceLocation("botania", "vuvuzela"), (stack, worldIn, entityIn) -> stack.func_82833_r().toLowerCase(Locale.ROOT).contains("vuvuzela") ? 1.0f : 0.0f);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 3; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 3, "grassHorn");
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int time) {
        if (!player.field_70170_p.field_72995_K) {
            if (time != this.func_77626_a(stack) && time % 5 == 0) {
                breakGrass(player.field_70170_p, stack, stack.func_77952_i(), new BlockPos((Entity)player));
            }
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187679_dF, SoundCategory.BLOCKS, 1.0f, 0.001f);
        }
    }
    
    public static void breakGrass(final World world, final ItemStack stack, final int stackDmg, final BlockPos srcPos) {
        final IHornHarvestable.EnumHornType type = IHornHarvestable.EnumHornType.getTypeForMeta(stackDmg);
        final int range = 12 - stackDmg * 3;
        final int rangeY = 3 + stackDmg * 4;
        final List<BlockPos> coords = new ArrayList<BlockPos>();
        for (final BlockPos pos : BlockPos.func_177980_a(srcPos.func_177982_a(-range, -rangeY, -range), srcPos.func_177982_a(range, rangeY, range))) {
            final Block block = world.func_180495_p(pos).func_177230_c();
            if (block instanceof IHornHarvestable) {
                if (!((IHornHarvestable)block).canHornHarvest(world, pos, stack, type)) {
                    continue;
                }
            }
            else if ((stackDmg != 0 || block instanceof BlockBush || block instanceof ISpecialFlower) && (stackDmg != 1 || !block.isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos)) && (stackDmg != 2 || block != Blocks.field_150431_aC)) {
                continue;
            }
            coords.add(pos);
        }
        Collections.shuffle(coords, world.field_73012_v);
        for (int count = Math.min(coords.size(), 32 + stackDmg * 16), i = 0; i < count; ++i) {
            final BlockPos currCoords = coords.get(i);
            final IBlockState state = world.func_180495_p(currCoords);
            final Block block2 = state.func_177230_c();
            if (block2 instanceof IHornHarvestable && ((IHornHarvestable)block2).hasSpecialHornHarvest(world, currCoords, stack, type)) {
                ((IHornHarvestable)block2).harvestByHorn(world, currCoords, stack, type);
            }
            else {
                block2.func_176226_b(world, currCoords, state, 0);
                world.func_175698_g(currCoords);
                if (ConfigHandler.blockBreakParticles) {
                    world.func_175718_b(2001, currCoords, Block.func_176210_f(state));
                }
            }
        }
    }
}
