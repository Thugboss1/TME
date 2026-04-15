// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.brandonscore.inventory.BlockToStackHelper;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import com.brandon3055.brandonscore.inventory.InventoryDynamic;
import com.brandon3055.brandonscore.handlers.IProcess;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class TreeCollector
{
    private World world;
    private boolean breakDown;
    private int connectionRadius;
    private ItemStack stack;
    private EntityPlayer player;
    private WyvernAxe axe;
    private boolean collectionComplete;
    private boolean isKilled;
    private List<IProcess> activeProcesses;
    private InventoryDynamic inventory;
    private CollectorCallBack collectionCallback;
    public int collected;
    public int energyUsed;
    
    public TreeCollector(final World world, final boolean breakDown, final int connectionRadius, final ItemStack stack, final EntityPlayer player, final WyvernAxe axe) {
        this.collectionComplete = false;
        this.isKilled = false;
        this.activeProcesses = new ArrayList<IProcess>();
        this.inventory = new InventoryDynamic();
        this.collectionCallback = null;
        this.collected = 0;
        this.energyUsed = 0;
        this.world = world;
        this.breakDown = breakDown;
        this.connectionRadius = connectionRadius;
        this.stack = stack;
        this.player = player;
        this.axe = axe;
    }
    
    public void collectTree(final BlockPos startPos) {
        final CollectTreeProcess process = new CollectTreeProcess(this, startPos, this.inventory, new ArrayList<BlockPos>());
        ProcessHandler.addProcess((IProcess)process);
    }
    
    public void killCollector() {
        this.isKilled = true;
    }
    
    public void clearCollected() {
        this.collectionComplete = false;
        this.isKilled = false;
        this.inventory.func_174888_l();
        this.collected = 0;
    }
    
    public boolean isCollectionComplete() {
        return this.collectionComplete;
    }
    
    public InventoryDynamic getCollected() {
        return this.inventory;
    }
    
    public void setCollectionCallback(final CollectorCallBack collectionCallback) {
        this.collectionCallback = collectionCallback;
    }
    
    public static class CollectTreeProcess implements IProcess
    {
        private TreeCollector collector;
        private final World world;
        private final BlockPos pos;
        private InventoryDynamic inventory;
        private final List<BlockPos> processedBlocks;
        private boolean isDead;
        private int ticks;
        private double randOffset;
        
        public CollectTreeProcess(final TreeCollector selector, final BlockPos pos, final InventoryDynamic inventory, final List<BlockPos> processedBlocks) {
            this.isDead = false;
            this.ticks = 0;
            this.randOffset = 0.0;
            this.collector = selector;
            this.world = selector.world;
            this.pos = pos;
            this.inventory = inventory;
            this.processedBlocks = processedBlocks;
            selector.activeProcesses.add(this);
            this.randOffset = 0.5 + selector.world.field_73012_v.nextDouble() * 0.5;
        }
        
        public void updateProcess() {
            if (this.ticks < this.collector.activeProcesses.size() / 2 * this.randOffset) {
                ++this.ticks;
                return;
            }
            if (this.collector.isKilled) {
                this.isDead = true;
                this.collector.activeProcesses.remove(this);
                if (this.collector.activeProcesses.size() == 0) {
                    this.collector.collectionComplete = true;
                }
                return;
            }
            if (this.collector.axe.getEnergyStored(this.collector.stack) - this.collector.energyUsed < this.collector.axe.energyPerOperation && !this.collector.player.field_71075_bZ.field_75098_d) {
                this.isDead = true;
                return;
            }
            final IBlockState state = this.world.func_180495_p(this.pos);
            if (!ForgeHooks.canHarvestBlock(state.func_177230_c(), this.collector.player, (IBlockAccess)this.world, this.pos)) {
                this.isDead = true;
                return;
            }
            if (this.collector.collectionCallback != null) {
                this.collector.collectionCallback.call(this.pos);
            }
            final int xp = ForgeHooks.onBlockBreakEvent(this.world, ((EntityPlayerMP)this.collector.player).field_71134_c.func_73081_b(), (EntityPlayerMP)this.collector.player, this.pos);
            if (xp == -1) {
                this.isDead = true;
                return;
            }
            final InventoryDynamic inventory = this.inventory;
            inventory.xp += xp;
            final TreeCollector collector = this.collector;
            collector.energyUsed += this.collector.axe.energyPerOperation;
            this.world.func_175718_b(2001, this.pos, Block.func_176210_f(state));
            BlockToStackHelper.breakAndCollect(this.world, this.pos, this.inventory, xp);
            final TreeCollector collector2 = this.collector;
            ++collector2.collected;
            final int rad = this.collector.connectionRadius;
            final Iterable<BlockPos> blocks = BlockPos.func_177980_a(this.pos.func_177982_a(-rad, this.collector.breakDown ? (-rad) : 0, -rad), this.pos.func_177982_a(rad, rad, rad));
            for (final BlockPos newPos : blocks) {
                if (this.processedBlocks.contains(newPos)) {
                    continue;
                }
                this.processedBlocks.add(newPos);
                final IBlockState newState = this.world.func_180495_p(newPos);
                if (!newState.func_177230_c().isWood((IBlockAccess)this.world, newPos)) {
                    continue;
                }
                ProcessHandler.addProcess((IProcess)new CollectTreeProcess(this.collector, newPos, this.inventory, this.processedBlocks));
            }
            this.isDead = true;
            this.collector.activeProcesses.remove(this);
            if (this.collector.activeProcesses.size() == 0) {
                this.collector.collectionComplete = true;
            }
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
}
