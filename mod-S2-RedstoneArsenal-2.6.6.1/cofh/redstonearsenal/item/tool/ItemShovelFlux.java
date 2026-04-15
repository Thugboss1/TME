// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.Item;
import cofh.core.item.IAOEBreakItem;

public class ItemShovelFlux extends ItemToolFlux implements IAOEBreakItem
{
    int range;
    
    public ItemShovelFlux(final Item.ToolMaterial toolMaterial) {
        super(-3.0f, toolMaterial);
        this.range = 4;
        this.addToolClass("shovel");
        this.damage = 4;
        this.energyPerUseCharged = 800;
        this.field_150914_c.addAll((Collection)ItemSpade.field_150916_c);
        this.effectiveMaterials.add((Object)Material.field_151578_c);
        this.effectiveMaterials.add((Object)Material.field_151577_b);
        this.effectiveMaterials.add((Object)Material.field_151595_p);
        this.effectiveMaterials.add((Object)Material.field_151597_y);
        this.effectiveMaterials.add((Object)Material.field_151596_z);
        this.effectiveMaterials.add((Object)Material.field_151571_B);
    }
    
    protected boolean hoeBlock(final World world, final int x, final int y, final int z, final int hitSide, final EntityPlayer player) {
        if (hitSide == 0) {
            return false;
        }
        final BlockPos pos = new BlockPos(x, y, z);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (world.func_175623_d(pos.func_177984_a())) {
            if (block == Blocks.field_150349_c || block == Blocks.field_185774_da) {
                world.func_184133_a(player, pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
                if (ServerHelper.isServerWorld(world)) {
                    world.func_175656_a(pos, Blocks.field_150458_ak.func_176223_P());
                }
                return true;
            }
            if (block == Blocks.field_150346_d) {
                switch ((BlockDirt.DirtType)state.func_177229_b((IProperty)BlockDirt.field_176386_a)) {
                    case DIRT: {
                        if (ServerHelper.isServerWorld(world)) {
                            world.func_175656_a(pos, Blocks.field_150458_ak.func_176223_P());
                        }
                        return true;
                    }
                    case COARSE_DIRT: {
                        if (ServerHelper.isServerWorld(world)) {
                            world.func_175656_a(pos, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT));
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected boolean makePath(final World world, final int x, final int y, final int z, final int hitSide, final EntityPlayer player) {
        if (hitSide == 0) {
            return false;
        }
        final BlockPos pos = new BlockPos(x, y, z);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (world.func_175623_d(pos.func_177984_a()) && block == Blocks.field_150349_c) {
            world.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (ServerHelper.isServerWorld(world)) {
                world.func_180501_a(pos, Blocks.field_185774_da.func_176223_P(), 11);
            }
            return true;
        }
        return false;
    }
    
    protected Block getBlockFromPos(final World world, final int x, final int y, final int z) {
        return world.func_180495_p(new BlockPos(x, y, z)).func_177230_c();
    }
    
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getNoticeText("info.redstonearsenal.tool.shovel"));
    }
    
    public boolean func_150897_b(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150431_aC || state.func_177230_c() == Blocks.field_150433_aE;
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
        int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        int z = pos.func_177952_p();
        if (this.isEmpowered(stack)) {
            final EnumFacing horizontalFacing = player.func_174811_aO();
            switch (horizontalFacing) {
                case SOUTH: {
                    for (int k = ++z; k < z + this.range && this.harvestBlock(world, new BlockPos(x, y, k), player); ++k) {}
                    break;
                }
                case WEST: {
                    for (int i = --x; i > x - this.range && this.harvestBlock(world, new BlockPos(i, y, z), player); --i) {}
                    break;
                }
                case NORTH: {
                    for (int k = --z; k > z - this.range && this.harvestBlock(world, new BlockPos(x, y, k), player); --k) {}
                    break;
                }
                case EAST: {
                    for (int i = ++x; i < x + this.range; ++i) {
                        if (!this.harvestBlock(world, new BlockPos(i, y, z), player)) {
                            break;
                        }
                    }
                    break;
                }
            }
        }
        if (!player.field_71075_bZ.field_75098_d) {
            this.useEnergy(stack, false);
        }
        return false;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos, facing, stack) || (!player.field_71075_bZ.field_75098_d && this.getEnergyStored(stack) < this.getEnergyPerUse(stack))) {
            return EnumActionResult.FAIL;
        }
        EnumActionResult used = EnumActionResult.FAIL;
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int effRange = 1 + (this.isEmpowered(stack) ? this.range : 0);
        final EnumFacing horizontalFacing = player.func_174811_aO();
        if (player.func_70093_af()) {
            final UseHoeEvent event = new UseHoeEvent(player, stack, worldIn, pos);
            if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                return EnumActionResult.FAIL;
            }
            if (event.getResult() == Event.Result.ALLOW) {
                if (!player.field_71075_bZ.field_75098_d) {
                    this.useEnergy(stack, false);
                }
                return EnumActionResult.SUCCESS;
            }
            switch (horizontalFacing) {
                case SOUTH: {
                    for (int k = z; k < z + effRange && this.hoeBlock(worldIn, x, y, k, facing.ordinal(), player); ++k) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case WEST: {
                    for (int i = x; i > x - effRange && this.hoeBlock(worldIn, i, y, z, facing.ordinal(), player); --i) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case NORTH: {
                    for (int k = z; k > z - effRange && this.hoeBlock(worldIn, x, y, k, facing.ordinal(), player); --k) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case EAST: {
                    for (int i = x; i < x + effRange; ++i) {
                        if (!this.hoeBlock(worldIn, i, y, z, facing.ordinal(), player)) {
                            break;
                        }
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
            }
        }
        else {
            switch (horizontalFacing) {
                case SOUTH: {
                    for (int j = z; j < z + effRange && this.makePath(worldIn, x, y, j, facing.ordinal(), player); ++j) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case WEST: {
                    for (int l = x; l > x - effRange && this.makePath(worldIn, l, y, z, facing.ordinal(), player); --l) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case NORTH: {
                    for (int j = z; j > z - effRange && this.makePath(worldIn, x, y, j, facing.ordinal(), player); --j) {
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
                case EAST: {
                    for (int l = x; l < x + effRange; ++l) {
                        if (!this.makePath(worldIn, l, y, z, facing.ordinal(), player)) {
                            break;
                        }
                        used = EnumActionResult.SUCCESS;
                    }
                    break;
                }
            }
        }
        if (used == EnumActionResult.SUCCESS && !player.field_71075_bZ.field_75098_d) {
            this.useEnergy(stack, false);
        }
        return used;
    }
    
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final ArrayList<BlockPos> area = new ArrayList<BlockPos>();
        final World world = player.func_130014_f_();
        if (!this.isEmpowered(stack) || !this.canHarvestBlock(world.func_180495_p(pos), stack)) {
            return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
        }
        final EnumFacing horizontalFacing = player.func_174811_aO();
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int effRange = 1 + (this.isEmpowered(stack) ? this.range : 0);
        switch (horizontalFacing) {
            case SOUTH: {
                for (int k = z; k < z + effRange; ++k) {
                    final BlockPos harvestPos = new BlockPos(x, y, k);
                    if (!this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        break;
                    }
                    area.add(harvestPos);
                }
                break;
            }
            case WEST: {
                for (int i = x; i > x - effRange; --i) {
                    final BlockPos harvestPos = new BlockPos(i, y, z);
                    if (!this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        break;
                    }
                    area.add(harvestPos);
                }
                break;
            }
            case NORTH: {
                for (int k = z; k > z - effRange; --k) {
                    final BlockPos harvestPos = new BlockPos(x, y, k);
                    if (!this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        break;
                    }
                    area.add(harvestPos);
                }
                break;
            }
            case EAST: {
                for (int i = x; i < x + effRange; ++i) {
                    final BlockPos harvestPos = new BlockPos(i, y, z);
                    if (!this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                        break;
                    }
                    area.add(harvestPos);
                }
                break;
            }
        }
        return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
    }
}
