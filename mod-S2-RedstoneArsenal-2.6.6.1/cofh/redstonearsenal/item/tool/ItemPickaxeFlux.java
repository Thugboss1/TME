// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.RayTracer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSpade;
import java.util.Collection;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.Item;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import gnu.trove.set.hash.THashSet;
import cofh.core.item.IAOEBreakItem;

public class ItemPickaxeFlux extends ItemToolFlux implements IAOEBreakItem
{
    protected THashSet<Block> effectiveBlocksCharged;
    protected THashSet<Material> effectiveMaterialsCharged;
    
    public ItemPickaxeFlux(final Item.ToolMaterial toolMaterial) {
        super(-2.8f, toolMaterial);
        this.effectiveBlocksCharged = (THashSet<Block>)new THashSet();
        this.effectiveMaterialsCharged = (THashSet<Material>)new THashSet();
        this.addToolClass("pickaxe");
        this.damage = 3;
        this.energyPerUseCharged = 800;
        this.field_150914_c.addAll((Collection)ItemPickaxe.field_150915_c);
        this.effectiveBlocksCharged.addAll((Collection)ItemPickaxe.field_150915_c);
        this.effectiveBlocksCharged.addAll((Collection)ItemSpade.field_150916_c);
        this.effectiveMaterials.add((Object)Material.field_151573_f);
        this.effectiveMaterials.add((Object)Material.field_151574_g);
        this.effectiveMaterials.add((Object)Material.field_151576_e);
        this.effectiveMaterials.add((Object)Material.field_151588_w);
        this.effectiveMaterials.add((Object)Material.field_151598_x);
        this.effectiveMaterials.add((Object)Material.field_151592_s);
        this.effectiveMaterials.add((Object)Material.field_151591_t);
        this.effectiveMaterialsCharged.add((Object)Material.field_151573_f);
        this.effectiveMaterialsCharged.add((Object)Material.field_151574_g);
        this.effectiveMaterialsCharged.add((Object)Material.field_151576_e);
        this.effectiveMaterialsCharged.add((Object)Material.field_151588_w);
        this.effectiveMaterialsCharged.add((Object)Material.field_151598_x);
        this.effectiveMaterialsCharged.add((Object)Material.field_151592_s);
        this.effectiveMaterialsCharged.add((Object)Material.field_151591_t);
        this.effectiveMaterialsCharged.add((Object)Material.field_151578_c);
        this.effectiveMaterialsCharged.add((Object)Material.field_151577_b);
        this.effectiveMaterialsCharged.add((Object)Material.field_151595_p);
        this.effectiveMaterialsCharged.add((Object)Material.field_151597_y);
        this.effectiveMaterialsCharged.add((Object)Material.field_151596_z);
        this.effectiveMaterialsCharged.add((Object)Material.field_151571_B);
    }
    
    protected THashSet<Block> getEffectiveBlocks(final ItemStack stack) {
        return (THashSet<Block>)(this.isEmpowered(stack) ? this.effectiveBlocksCharged : super.getEffectiveBlocks(stack));
    }
    
    protected THashSet<Material> getEffectiveMaterials(final ItemStack stack) {
        return (THashSet<Material>)(this.isEmpowered(stack) ? this.effectiveMaterialsCharged : super.getEffectiveMaterials(stack));
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_185887_b(world, pos) == 0.0f) {
            return false;
        }
        if (!this.canHarvestBlock(state, stack)) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            return false;
        }
        final float refStrength = state.func_185903_a(player, world, pos);
        final float maxStrength = refStrength / 8.0f;
        if (refStrength != 0.0f) {
            if (this.isEmpowered(stack) && this.canHarvestBlock(state, stack)) {
                final RayTraceResult traceResult = RayTracer.retrace(player, false);
                if (traceResult == null || traceResult.field_178784_b == null) {
                    return false;
                }
                final int x = pos.func_177958_n();
                final int y = pos.func_177956_o();
                final int z = pos.func_177952_p();
                switch (traceResult.field_178784_b) {
                    case DOWN:
                    case UP: {
                        final int facing = MathHelper.floor(player.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
                        if (facing % 2 == 0) {
                            BlockPos adjPos = new BlockPos(x, y, z - 1);
                            IBlockState adjState = world.func_180495_p(adjPos);
                            float strength = adjState.func_185903_a(player, world, adjPos);
                            if (strength > 0.0f && strength >= maxStrength) {
                                this.harvestBlock(world, adjPos, player);
                            }
                            adjPos = new BlockPos(x, y, z + 1);
                            adjState = world.func_180495_p(adjPos);
                            strength = adjState.func_185903_a(player, world, adjPos);
                            if (strength > 0.0f && strength >= maxStrength) {
                                this.harvestBlock(world, adjPos, player);
                                break;
                            }
                            break;
                        }
                        else {
                            BlockPos adjPos = new BlockPos(x - 1, y, z);
                            IBlockState adjState = world.func_180495_p(adjPos);
                            float strength = adjState.func_185903_a(player, world, adjPos);
                            if (strength > 0.0f && strength >= maxStrength) {
                                this.harvestBlock(world, adjPos, player);
                            }
                            adjPos = new BlockPos(x + 1, y, z);
                            adjState = world.func_180495_p(adjPos);
                            strength = adjState.func_185903_a(player, world, adjPos);
                            if (strength > 0.0f && strength >= maxStrength) {
                                this.harvestBlock(world, adjPos, player);
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    default: {
                        BlockPos adjPos = new BlockPos(x, y - 1, z);
                        IBlockState adjState = world.func_180495_p(adjPos);
                        float strength = adjState.func_185903_a(player, world, adjPos);
                        if (strength > 0.0f && strength >= maxStrength) {
                            this.harvestBlock(world, adjPos, player);
                        }
                        adjPos = new BlockPos(x, y + 1, z);
                        adjState = world.func_180495_p(adjPos);
                        strength = adjState.func_185903_a(player, world, adjPos);
                        if (strength > 0.0f && strength >= maxStrength) {
                            this.harvestBlock(world, adjPos, player);
                            break;
                        }
                        break;
                    }
                }
            }
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
        }
        return false;
    }
    
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final ArrayList<BlockPos> area = new ArrayList<BlockPos>();
        final World world = player.func_130014_f_();
        final RayTraceResult traceResult = RayTracer.retrace(player, false);
        if (traceResult == null || traceResult.field_178784_b == null || !this.isEmpowered(stack) || !this.canHarvestBlock(world.func_180495_p(pos), stack)) {
            return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
        }
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                final int facing = MathHelper.floor(player.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
                if (facing % 2 == 0) {
                    BlockPos harvestPos = new BlockPos(x, y, z - 1);
                    if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        area.add(harvestPos);
                    }
                    harvestPos = new BlockPos(x, y, z + 1);
                    if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        area.add(harvestPos);
                        break;
                    }
                    break;
                }
                else {
                    BlockPos harvestPos = new BlockPos(x - 1, y, z);
                    if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        area.add(harvestPos);
                    }
                    harvestPos = new BlockPos(x + 1, y, z);
                    if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        area.add(harvestPos);
                        break;
                    }
                    break;
                }
                break;
            }
        }
        BlockPos harvestPos = new BlockPos(x, y - 1, z);
        if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
            area.add(harvestPos);
        }
        harvestPos = new BlockPos(x, y + 1, z);
        if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
            area.add(harvestPos);
        }
        return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
    }
}
