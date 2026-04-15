// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import cofh.core.util.RayTracer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.Item;
import cofh.core.item.IAOEBreakItem;

public class ItemHammerCore extends ItemToolCore implements IAOEBreakItem
{
    public ItemHammerCore(final Item.ToolMaterial toolMaterial) {
        super(4.0f, -3.4f, toolMaterial);
        this.addToolClass("pickaxe");
        this.addToolClass("hammer");
        this.func_77656_e(toolMaterial.func_77997_a() * 2);
        this.field_150914_c.addAll((Collection)ItemPickaxe.field_150915_c);
        this.effectiveMaterials.add((Object)Material.field_151573_f);
        this.effectiveMaterials.add((Object)Material.field_151574_g);
        this.effectiveMaterials.add((Object)Material.field_151576_e);
        this.effectiveMaterials.add((Object)Material.field_151588_w);
        this.effectiveMaterials.add((Object)Material.field_151598_x);
        this.effectiveMaterials.add((Object)Material.field_151592_s);
        this.effectiveMaterials.add((Object)Material.field_151591_t);
        if (this.harvestLevel > 0) {
            this.field_77865_bY = 10.0f;
            this.field_185065_c = -3.5f + 0.1f * this.harvestLevel;
        }
        else {
            this.field_77865_bY = 7.0f;
            this.field_185065_c = -3.4f + 0.1f * (int)(this.field_77864_a / 5.0f);
        }
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_185887_b(world, pos) == 0.0f) {
            return false;
        }
        if (!this.canHarvestBlock(state, stack)) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return false;
        }
        if (player.func_70093_af()) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return false;
        }
        final float refStrength = state.func_185903_a(player, world, pos);
        final float maxStrength = refStrength / 8.0f;
        if (refStrength != 0.0f) {
            final RayTraceResult traceResult = RayTracer.retrace(player, false);
            if (traceResult == null || traceResult.field_178784_b == null) {
                return false;
            }
            int count = 0;
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            final int radius = 1;
            switch (traceResult.field_178784_b) {
                case DOWN:
                case UP: {
                    for (int i = x - radius; i <= x + radius; ++i) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (i != x || k != z) {
                                final BlockPos adjPos = new BlockPos(i, y, k);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                    break;
                }
                case NORTH:
                case SOUTH: {
                    for (int i = x - radius; i <= x + radius; ++i) {
                        for (int j = y - radius; j <= y + radius; ++j) {
                            if (i != x || j != y) {
                                final BlockPos adjPos = new BlockPos(i, j, z);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                    break;
                }
                case WEST:
                case EAST: {
                    for (int l = y - radius; l <= y + radius; ++l) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (l != y || k != z) {
                                final BlockPos adjPos = new BlockPos(x, l, k);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                    break;
                }
            }
            if (count > 0 && !player.field_71075_bZ.field_75098_d) {
                stack.func_77972_a(count, (EntityLivingBase)player);
            }
        }
        return false;
    }
    
    @Override
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final ArrayList<BlockPos> area = new ArrayList<BlockPos>();
        final World world = player.func_130014_f_();
        final RayTraceResult traceResult = RayTracer.retrace(player, false);
        if (traceResult == null || traceResult.field_178784_b == null || !this.canHarvestBlock(world.func_180495_p(pos), stack) || player.func_70093_af()) {
            return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
        }
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int radius = 1;
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int k = z - radius; k <= z + radius; ++k) {
                        if (i != x || k != z) {
                            final BlockPos harvestPos = new BlockPos(i, y, k);
                            if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                area.add(harvestPos);
                            }
                        }
                    }
                }
                break;
            }
            case NORTH:
            case SOUTH: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int j = y - radius; j <= y + radius; ++j) {
                        if (i != x || j != y) {
                            final BlockPos harvestPos = new BlockPos(i, j, z);
                            if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                area.add(harvestPos);
                            }
                        }
                    }
                }
                break;
            }
            case WEST:
            case EAST: {
                for (int l = y - radius; l <= y + radius; ++l) {
                    for (int k = z - radius; k <= z + radius; ++k) {
                        if (l != y || k != z) {
                            final BlockPos harvestPos = new BlockPos(x, l, k);
                            if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                area.add(harvestPos);
                            }
                        }
                    }
                }
                break;
            }
        }
        return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
    }
}
