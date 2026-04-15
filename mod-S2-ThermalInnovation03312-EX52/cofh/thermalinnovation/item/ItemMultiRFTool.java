// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import java.util.ArrayList;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.EnergyHelper;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import gnu.trove.set.hash.THashSet;
import java.util.Set;
import gnu.trove.set.hash.TLinkedHashSet;
import cofh.core.item.ItemMultiRF;

public abstract class ItemMultiRFTool extends ItemMultiRF
{
    protected final TLinkedHashSet<String> toolClasses;
    protected final Set<String> immutableClasses;
    protected THashSet<Block> effectiveBlocks;
    protected THashSet<Material> effectiveMaterials;
    protected int energyPerUse;
    public static final int CAPACITY_BASE = 40000;
    public static final int XFER_BASE = 1000;
    
    public ItemMultiRFTool(final String modName) {
        super(modName);
        this.toolClasses = (TLinkedHashSet<String>)new TLinkedHashSet();
        this.immutableClasses = Collections.unmodifiableSet((Set<? extends String>)this.toolClasses);
        this.effectiveBlocks = (THashSet<Block>)new THashSet();
        this.effectiveMaterials = (THashSet<Material>)new THashSet();
        this.energyPerUse = 200;
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public ItemStack setDefaultTag(final ItemStack stack, final int energy) {
        EnergyHelper.setDefaultEnergyTag(stack, energy);
        stack.func_77978_p().func_74768_a("Mode", this.getNumModes(stack) - 1);
        return stack;
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return this.getHarvestLevel(stack) >= state.func_177230_c().getHarvestLevel(state) && this.func_150893_a(stack, state) > 1.0f;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        this.useEnergy(stack, 2, true);
        return true;
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        if (!this.getToolClasses(stack).contains(toolClass)) {
            return -1;
        }
        return this.getHarvestLevel(stack);
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return this.toolClasses.isEmpty() ? super.getToolClasses(stack) : this.immutableClasses;
    }
    
    protected boolean harvestBlock(final World world, final BlockPos pos, final EntityPlayer player) {
        if (world.func_175623_d(pos)) {
            return false;
        }
        EntityPlayerMP playerMP = null;
        if (player instanceof EntityPlayerMP) {
            playerMP = (EntityPlayerMP)player;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!this.toolClasses.contains((Object)state.func_177230_c().getHarvestTool(state)) && !this.canHarvestBlock(state, player.func_184614_ca())) {
            return false;
        }
        if (!ForgeHooks.canHarvestBlock(block, player, (IBlockAccess)world, pos)) {
            return false;
        }
        int xpToDrop = 0;
        if (playerMP != null) {
            xpToDrop = ForgeHooks.onBlockBreakEvent(world, playerMP.field_71134_c.func_73081_b(), playerMP, pos);
            if (xpToDrop == -1) {
                return false;
            }
        }
        if (!world.field_72995_K) {
            if (block.removedByPlayer(state, world, pos, player, !player.field_71075_bZ.field_75098_d)) {
                block.func_176206_d(world, pos, state);
                if (!player.field_71075_bZ.field_75098_d) {
                    block.func_180657_a(world, player, pos, state, world.func_175625_s(pos), player.func_184614_ca());
                    if (xpToDrop > 0) {
                        block.func_180637_b(world, pos, xpToDrop);
                    }
                }
            }
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
        }
        else {
            if (block.removedByPlayer(state, world, pos, player, !player.field_71075_bZ.field_75098_d)) {
                block.func_176206_d(world, pos, state);
            }
            Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
        }
        return true;
    }
    
    protected int getHarvestLevel(final ItemStack stack) {
        return -1;
    }
    
    protected int useEnergy(final ItemStack stack, final int count, final boolean simulate) {
        if (isCreative(stack)) {
            return 0;
        }
        final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), 0, 10);
        if (MathHelper.RANDOM.nextInt(2 + unbreakingLevel) >= 2) {
            return 0;
        }
        return this.extractEnergy(stack, count * this.energyPerUse, simulate);
    }
    
    protected int getTintIndex(final ItemStack stack) {
        return 3;
    }
    
    protected void setActive(final ItemStack stack, final EntityLivingBase living) {
        stack.func_77978_p().func_74772_a("Active", living.field_70170_p.func_82737_E() + 20L);
    }
    
    protected int breakTunnel2(final EntityPlayer player, final World world, final BlockPos pos, final RayTraceResult traceResult, final float refStrength) {
        final float maxStrength = refStrength / 8.0f;
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                break;
            }
            default: {
                final BlockPos adjPos = new BlockPos((Vec3i)pos.func_177977_b());
                final IBlockState adjState = world.func_180495_p(adjPos);
                final float strength = adjState.func_185903_a(player, world, adjPos);
                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                    return 1;
                }
                break;
            }
        }
        return 0;
    }
    
    protected int breakTunnel3(final EntityPlayer player, final World world, final BlockPos pos, final RayTraceResult traceResult, final float refStrength) {
        final float maxStrength = refStrength / 8.0f;
        int count = 0;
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
                    if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                        ++count;
                    }
                    adjPos = new BlockPos(x, y, z + 1);
                    adjState = world.func_180495_p(adjPos);
                    strength = adjState.func_185903_a(player, world, adjPos);
                    if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                        ++count;
                        break;
                    }
                    break;
                }
                else {
                    BlockPos adjPos = new BlockPos(x - 1, y, z);
                    IBlockState adjState = world.func_180495_p(adjPos);
                    float strength = adjState.func_185903_a(player, world, adjPos);
                    if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                        ++count;
                    }
                    adjPos = new BlockPos(x + 1, y, z);
                    adjState = world.func_180495_p(adjPos);
                    strength = adjState.func_185903_a(player, world, adjPos);
                    if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                        ++count;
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
                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                    ++count;
                }
                adjPos = new BlockPos(x, y + 1, z);
                adjState = world.func_180495_p(adjPos);
                strength = adjState.func_185903_a(player, world, adjPos);
                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                    ++count;
                    break;
                }
                break;
            }
        }
        return count;
    }
    
    protected int breakArea3(final EntityPlayer player, final World world, final BlockPos pos, final RayTraceResult traceResult, final float refStrength) {
        final float maxStrength = refStrength / 8.0f;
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
            default: {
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
        return count;
    }
    
    protected int breakCube3(final EntityPlayer player, final World world, final BlockPos pos, final RayTraceResult traceResult, final float refStrength) {
        final float maxStrength = refStrength / 8.0f;
        int count = 0;
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int radius = 1;
        int depth_min;
        final int depth = depth_min = 2;
        int depth_max = 0;
        switch (traceResult.field_178784_b) {
            case DOWN: {
                depth_min = 0;
                depth_max = depth;
            }
            case UP: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int j = y - depth_min; j <= y + depth_max; ++j) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos adjPos = new BlockPos(i, j, k);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                }
                break;
            }
            case NORTH: {
                depth_min = 0;
                depth_max = depth;
            }
            case SOUTH: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int j = y - radius; j <= y + radius; ++j) {
                        for (int k = z - depth_min; k <= z + depth_max; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos adjPos = new BlockPos(i, j, k);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                }
                break;
            }
            case WEST: {
                depth_min = 0;
                depth_max = depth;
            }
            case EAST: {
                for (int i = x - depth_min; i <= x + depth_max; ++i) {
                    for (int j = y - radius; j <= y + radius; ++j) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos adjPos = new BlockPos(i, j, k);
                                final IBlockState adjState = world.func_180495_p(adjPos);
                                final float strength = adjState.func_185903_a(player, world, adjPos);
                                if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                                    ++count;
                                }
                            }
                        }
                    }
                }
                break;
            }
        }
        return count;
    }
    
    protected int breakArea5(final EntityPlayer player, final World world, final BlockPos pos, final RayTraceResult traceResult, final float refStrength) {
        final float maxStrength = refStrength / 8.0f;
        int count = 0;
        final int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int radius = 2;
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int k = z - radius; k <= z + radius; ++k) {
                        final BlockPos adjPos = new BlockPos(i, y, k);
                        final IBlockState adjState = world.func_180495_p(adjPos);
                        final float strength = adjState.func_185903_a(player, world, adjPos);
                        if (strength > 0.0f && strength >= maxStrength && this.harvestBlock(world, adjPos, player)) {
                            ++count;
                        }
                    }
                }
                break;
            }
            case NORTH:
            case SOUTH: {
                final int posY = y;
                ++y;
                for (int j = x - radius; j <= x + radius; ++j) {
                    for (int l = y - radius; l <= y + radius; ++l) {
                        if (j != x || l != posY) {
                            final BlockPos adjPos = new BlockPos(j, l, z);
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
            default: {
                final int posY = y;
                for (int m = ++y - radius; m <= y + radius; ++m) {
                    for (int k2 = z - radius; k2 <= z + radius; ++k2) {
                        if (m != posY || k2 != z) {
                            final BlockPos adjPos = new BlockPos(x, m, k2);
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
        return count;
    }
    
    protected void getAOEBlocksTunnel2(final ItemStack stack, final World world, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                break;
            }
            default: {
                final BlockPos harvestPos = new BlockPos((Vec3i)pos.func_177977_b());
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                    break;
                }
                break;
            }
        }
    }
    
    protected void getAOEBlocksTunnel3(final ItemStack stack, final World world, final EntityPlayer player, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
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
    }
    
    protected void getAOEBlocksArea3(final ItemStack stack, final World world, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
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
            default: {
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
    }
    
    protected void getAOEBlocksCube3(final ItemStack stack, final World world, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int radius = 1;
        int depth_min;
        final int depth = depth_min = 2;
        int depth_max = 0;
        switch (traceResult.field_178784_b) {
            case DOWN: {
                depth_min = 0;
                depth_max = depth;
            }
            case UP: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int j = y - depth_min; j <= y + depth_max; ++j) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos harvestPos = new BlockPos(i, j, k);
                                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                    area.add(harvestPos);
                                }
                            }
                        }
                    }
                }
                break;
            }
            case NORTH: {
                depth_min = 0;
                depth_max = depth;
            }
            case SOUTH: {
                for (int i = x - radius; i <= x + radius; ++i) {
                    for (int j = y - radius; j <= y + radius; ++j) {
                        for (int k = z - depth_min; k <= z + depth_max; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos harvestPos = new BlockPos(i, j, k);
                                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                    area.add(harvestPos);
                                }
                            }
                        }
                    }
                }
                break;
            }
            case WEST: {
                depth_min = 0;
                depth_max = depth;
            }
            case EAST: {
                for (int i = x - depth_min; i <= x + depth_max; ++i) {
                    for (int j = y - radius; j <= y + radius; ++j) {
                        for (int k = z - radius; k <= z + radius; ++k) {
                            if (i != x || j != y || k != z) {
                                final BlockPos harvestPos = new BlockPos(i, j, k);
                                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                    area.add(harvestPos);
                                }
                            }
                        }
                    }
                }
                break;
            }
        }
    }
    
    protected void getAOEBlocksArea5(final ItemStack stack, final World world, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
        final int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int radius = 2;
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
                final int posY = y;
                ++y;
                for (int j = x - radius; j <= x + radius; ++j) {
                    for (int l = y - radius; l <= y + radius; ++l) {
                        if (j != x || l != posY) {
                            final BlockPos harvestPos = new BlockPos(j, l, z);
                            if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                area.add(harvestPos);
                            }
                        }
                    }
                }
                break;
            }
            default: {
                final int posY = y;
                for (int m = ++y - radius; m <= y + radius; ++m) {
                    for (int k2 = z - radius; k2 <= z + radius; ++k2) {
                        if (m != posY || k2 != z) {
                            final BlockPos harvestPos = new BlockPos(x, m, k2);
                            if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                                area.add(harvestPos);
                            }
                        }
                    }
                }
                break;
            }
        }
    }
    
    protected void getAOEBlocksCross1(final ItemStack stack, final World world, final BlockPos pos, final RayTraceResult traceResult, final ArrayList<BlockPos> area) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        switch (traceResult.field_178784_b) {
            case DOWN:
            case UP: {
                BlockPos harvestPos = new BlockPos(x - 1, y, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x + 1, y, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x, y, z - 1);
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
            case NORTH:
            case SOUTH: {
                BlockPos harvestPos = new BlockPos(x - 1, y, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x + 1, y, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x, y - 1, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x, y + 1, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                    break;
                }
                break;
            }
            default: {
                BlockPos harvestPos = new BlockPos(x, y - 1, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x, y + 1, z);
                if (this.canHarvestBlock(world.func_180495_p(harvestPos), stack)) {
                    area.add(harvestPos);
                }
                harvestPos = new BlockPos(x, y, z - 1);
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
        }
    }
}
