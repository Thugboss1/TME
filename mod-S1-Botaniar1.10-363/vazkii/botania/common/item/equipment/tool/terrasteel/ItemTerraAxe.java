// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.terrasteel;

import java.util.Objects;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import java.util.PriorityQueue;
import net.minecraft.entity.EntityLivingBase;
import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.Item;
import vazkii.botania.common.item.relic.ItemLokiRing;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ItemTemperanceStone;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.BotaniaAPI;
import java.util.Set;
import gnu.trove.map.hash.TIntObjectHashMap;
import vazkii.botania.api.item.ISequentialBreaker;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelAxe;

public class ItemTerraAxe extends ItemManasteelAxe implements ISequentialBreaker
{
    private static final int BLOCK_SWAP_RATE = 10;
    public static final int BLOCK_RANGE = 32;
    private static final int LEAF_BLOCK_RANGE = 3;
    private static final int MANA_PER_DAMAGE = 100;
    private static final TIntObjectHashMap<Set<BlockSwapper>> blockSwappers;
    
    public ItemTerraAxe() {
        super(BotaniaAPI.terrasteelToolMaterial, "terraAxe");
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.field_185065_c = -3.0f;
        this.func_185043_a(new ResourceLocation("botania", "terraaxe_on"), (stack, world, entity) -> {
            if (entity instanceof EntityPlayer && !this.shouldBreak((EntityPlayer)entity)) {
                return 0.0f;
            }
            return 1.0f;
        });
    }
    
    private boolean shouldBreak(final EntityPlayer player) {
        return !player.func_70093_af() && !ItemTemperanceStone.hasTemperanceActive(player);
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final RayTraceResult raycast = ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, true, 10.0);
        if (raycast != null) {
            this.breakOtherBlock(player, stack, pos, pos, raycast.field_178784_b);
            ItemLokiRing.breakOnAllCursors(player, (Item)this, stack, pos, raycast.field_178784_b);
        }
        return false;
    }
    
    @Override
    public int getManaPerDamage() {
        return 100;
    }
    
    @Override
    public void breakOtherBlock(final EntityPlayer player, final ItemStack stack, final BlockPos pos, final BlockPos originPos, final EnumFacing side) {
        if (this.shouldBreak(player)) {
            addBlockSwapper(player.field_70170_p, player, stack, pos, 32, true);
        }
    }
    
    @Override
    public boolean disposeOfTrashBlocks(final ItemStack stack) {
        return false;
    }
    
    @SubscribeEvent
    public void onTickEnd(final TickEvent.WorldTickEvent event) {
        if (event.world.field_72995_K) {
            return;
        }
        if (event.phase == TickEvent.Phase.END) {
            final int dim = event.world.field_73011_w.getDimension();
            if (ItemTerraAxe.blockSwappers.containsKey(dim)) {
                final Set<BlockSwapper> swappers = (Set<BlockSwapper>)ItemTerraAxe.blockSwappers.get(dim);
                final Iterator<BlockSwapper> swapper = swappers.iterator();
                while (swapper.hasNext()) {
                    final BlockSwapper next = swapper.next();
                    if (next == null || !next.tick()) {
                        swapper.remove();
                    }
                }
            }
        }
    }
    
    private static void addBlockSwapper(final World world, final EntityPlayer player, final ItemStack stack, final BlockPos origCoords, final int steps, final boolean leaves) {
        final BlockSwapper swapper = new BlockSwapper(world, player, stack, origCoords, steps, leaves);
        if (world.field_72995_K) {
            return;
        }
        final int dim = world.field_73011_w.getDimension();
        if (!ItemTerraAxe.blockSwappers.containsKey(dim)) {
            ItemTerraAxe.blockSwappers.put(dim, (Object)new HashSet());
        }
        ((Set)ItemTerraAxe.blockSwappers.get(dim)).add(swapper);
    }
    
    static {
        blockSwappers = new TIntObjectHashMap();
    }
    
    private static class BlockSwapper
    {
        public static final int SINGLE_BLOCK_RADIUS = 1;
        private final World world;
        private final EntityPlayer player;
        private final ItemStack truncator;
        private final BlockPos origin;
        private final boolean treatLeavesSpecial;
        private final int range;
        private final PriorityQueue<SwapCandidate> candidateQueue;
        private final Set<BlockPos> completedCoords;
        
        public BlockSwapper(final World world, final EntityPlayer player, final ItemStack truncator, final BlockPos origCoords, final int range, final boolean leaves) {
            this.world = world;
            this.player = player;
            this.truncator = truncator;
            this.origin = origCoords;
            this.range = range;
            this.treatLeavesSpecial = leaves;
            this.candidateQueue = new PriorityQueue<SwapCandidate>();
            this.completedCoords = new HashSet<BlockPos>();
            this.candidateQueue.offer(new SwapCandidate(this.origin, this.range));
        }
        
        public boolean tick() {
            if (this.candidateQueue.isEmpty()) {
                return false;
            }
            int remainingSwaps = 10;
            while (remainingSwaps > 0 && !this.candidateQueue.isEmpty()) {
                final SwapCandidate cand = this.candidateQueue.poll();
                if (this.completedCoords.contains(cand.coordinates)) {
                    continue;
                }
                if (cand.range <= 0) {
                    continue;
                }
                ToolCommons.removeBlockWithDrops(this.player, this.truncator, this.world, cand.coordinates, state -> ToolCommons.materialsAxe.contains(state.func_185904_a()), false, this.treatLeavesSpecial);
                --remainingSwaps;
                this.completedCoords.add(cand.coordinates);
                for (final BlockPos adj : this.adjacent(cand.coordinates)) {
                    final Block block = this.world.func_180495_p(adj).func_177230_c();
                    final boolean isWood = block.isWood((IBlockAccess)this.world, adj);
                    final boolean isLeaf = block.isLeaves(this.world.func_180495_p(adj), (IBlockAccess)this.world, adj);
                    if (!isWood && !isLeaf) {
                        continue;
                    }
                    final int newRange = (this.treatLeavesSpecial && isLeaf) ? Math.min(3, cand.range - 1) : (cand.range - 1);
                    this.candidateQueue.offer(new SwapCandidate(adj, newRange));
                }
            }
            return true;
        }
        
        public List<BlockPos> adjacent(final BlockPos original) {
            final List<BlockPos> coords = new ArrayList<BlockPos>();
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dy = -1; dy <= 1; ++dy) {
                    for (int dz = -1; dz <= 1; ++dz) {
                        if (dx != 0 || dy != 0 || dz != 0) {
                            coords.add(original.func_177982_a(dx, dy, dz));
                        }
                    }
                }
            }
            return coords;
        }
        
        public static final class SwapCandidate implements Comparable<SwapCandidate>
        {
            public final BlockPos coordinates;
            public final int range;
            
            public SwapCandidate(final BlockPos coordinates, final int range) {
                this.coordinates = coordinates;
                this.range = range;
            }
            
            @Override
            public int compareTo(@Nonnull final SwapCandidate other) {
                return other.range - this.range;
            }
            
            @Override
            public boolean equals(final Object other) {
                if (!(other instanceof SwapCandidate)) {
                    return false;
                }
                final SwapCandidate cand = (SwapCandidate)other;
                return this.coordinates.equals((Object)cand.coordinates) && this.range == cand.range;
            }
            
            @Override
            public int hashCode() {
                return Objects.hash(this.coordinates, this.range);
            }
        }
    }
}
