// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool;

import java.util.Arrays;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import vazkii.botania.common.item.equipment.tool.terrasteel.ItemTerraPick;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemTool;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.item.equipment.tool.elementium.ItemElementiumPick;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import java.util.List;

public final class ToolCommons
{
    public static final List<Material> materialsPick;
    public static final List<Material> materialsShovel;
    public static final List<Material> materialsAxe;
    
    public static void damageItem(final ItemStack stack, final int dmg, final EntityLivingBase entity, final int manaPerDamage) {
        final int manaToRequest = dmg * manaPerDamage;
        final boolean manaRequested = entity instanceof EntityPlayer && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)entity, manaToRequest, true);
        if (!manaRequested) {
            stack.func_77972_a(dmg, entity);
        }
    }
    
    public static void removeBlocksInIteration(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos centerPos, final Vec3i startDelta, final Vec3i endDelta, final Predicate<IBlockState> filter, final boolean dispose) {
        for (final BlockPos iterPos : BlockPos.func_177980_a(centerPos.func_177971_a(startDelta), centerPos.func_177971_a(endDelta))) {
            if (iterPos.equals((Object)centerPos)) {
                continue;
            }
            removeBlockWithDrops(player, stack, world, iterPos, filter, dispose);
        }
    }
    
    public static void removeBlockWithDrops(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final Predicate<IBlockState> filter, final boolean dispose) {
        removeBlockWithDrops(player, stack, world, pos, filter, dispose, true);
    }
    
    public static void removeBlockWithDrops(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final Predicate<IBlockState> filter, final boolean dispose, final boolean particles) {
        if (!world.func_175667_e(pos)) {
            return;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!world.field_72995_K && filter.test(state) && !block.isAir(state, (IBlockAccess)world, pos) && state.func_185903_a(player, world, pos) > 0.0f && block.canHarvestBlock((IBlockAccess)player.field_70170_p, pos, player)) {
            final int exp = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, pos);
            if (exp == -1) {
                return;
            }
            if (!player.field_71075_bZ.field_75098_d) {
                final TileEntity tile = world.func_175625_s(pos);
                if (block.removedByPlayer(state, world, pos, player, true)) {
                    block.func_176206_d(world, pos, state);
                    if (!dispose || !ItemElementiumPick.isDisposable(block)) {
                        block.func_180657_a(world, player, pos, state, tile, stack);
                        block.func_180637_b(world, pos, exp);
                    }
                }
                damageItem(stack, 1, (EntityLivingBase)player, 80);
            }
            else {
                world.func_175698_g(pos);
            }
            if (particles && ConfigHandler.blockBreakParticles && ConfigHandler.blockBreakParticlesTool) {
                world.func_175718_b(2001, pos, Block.func_176210_f(state));
            }
        }
    }
    
    public static int getToolPriority(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (!(item instanceof ItemTool)) {
            return 0;
        }
        final ItemTool tool = (ItemTool)item;
        final Item.ToolMaterial material = tool.field_77862_b;
        int materialLevel = 0;
        if (material == BotaniaAPI.manasteelToolMaterial) {
            materialLevel = 10;
        }
        if (material == BotaniaAPI.elementiumToolMaterial) {
            materialLevel = 11;
        }
        if (material == BotaniaAPI.terrasteelToolMaterial) {
            materialLevel = 20;
        }
        int modifier = 0;
        if (item == ModItems.terraPick) {
            modifier = ItemTerraPick.getLevel(stack);
        }
        final int efficiency = EnchantmentHelper.func_77506_a(Enchantments.field_185305_q, stack);
        return materialLevel * 100 + modifier * 10 + efficiency;
    }
    
    public static RayTraceResult raytraceFromEntity(final World worldIn, final Entity playerIn, final boolean useLiquids, final double range) {
        final float f = playerIn.field_70125_A;
        final float f2 = playerIn.field_70177_z;
        final double d0 = playerIn.field_70165_t;
        final double d2 = playerIn.field_70163_u + playerIn.func_70047_e();
        final double d3 = playerIn.field_70161_v;
        final Vec3d vec3d = new Vec3d(d0, d2, d3);
        final float f3 = MathHelper.func_76134_b(-f2 * 0.017453292f - 3.1415927f);
        final float f4 = MathHelper.func_76126_a(-f2 * 0.017453292f - 3.1415927f);
        final float f5 = -MathHelper.func_76134_b(-f * 0.017453292f);
        final float f6 = MathHelper.func_76126_a(-f * 0.017453292f);
        final float f7 = f4 * f5;
        final float f8 = f3 * f5;
        final double d4 = range;
        final Vec3d vec3d2 = vec3d.func_72441_c(f7 * d4, f6 * d4, f8 * d4);
        return worldIn.func_147447_a(vec3d, vec3d2, useLiquids, !useLiquids, false);
    }
    
    static {
        materialsPick = Arrays.asList(Material.field_151576_e, Material.field_151573_f, Material.field_151588_w, Material.field_151592_s, Material.field_76233_E, Material.field_151574_g);
        materialsShovel = Arrays.asList(Material.field_151577_b, Material.field_151578_c, Material.field_151595_p, Material.field_151597_y, Material.field_151596_z, Material.field_151571_B);
        materialsAxe = Arrays.asList(Material.field_151589_v, Material.field_151584_j, Material.field_151585_k, Material.field_151575_d, Material.field_151572_C);
    }
}
