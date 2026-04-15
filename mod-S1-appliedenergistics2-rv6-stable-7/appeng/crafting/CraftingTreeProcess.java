// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.api.storage.data.IItemList;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import java.util.Iterator;
import appeng.api.config.Actionable;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.inventory.IInventory;
import appeng.util.Platform;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import appeng.container.ContainerNull;
import java.util.HashMap;
import appeng.api.networking.crafting.ICraftingGrid;
import net.minecraft.world.World;
import java.util.Map;
import appeng.api.networking.crafting.ICraftingPatternDetails;

public class CraftingTreeProcess
{
    private final CraftingTreeNode parent;
    final ICraftingPatternDetails details;
    private final CraftingJob job;
    private final Map<CraftingTreeNode, Long> nodes;
    private final int depth;
    boolean possible;
    private World world;
    private long crafts;
    private boolean containerItems;
    private boolean limitQty;
    private boolean fullSimulation;
    private long bytes;
    
    public CraftingTreeProcess(final ICraftingGrid cc, final CraftingJob job, final ICraftingPatternDetails details, final CraftingTreeNode craftingTreeNode, final int depth) {
        this.nodes = new HashMap<CraftingTreeNode, Long>();
        this.possible = true;
        this.crafts = 0L;
        this.bytes = 0L;
        this.parent = craftingTreeNode;
        this.details = details;
        this.job = job;
        this.depth = depth;
        final World world = job.getWorld();
        if (details.isCraftable()) {
            final IAEItemStack[] list = details.getInputs();
            final InventoryCrafting ic = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
            final IAEItemStack[] is = details.getInputs();
            for (int x = 0; x < ic.func_70302_i_(); ++x) {
                ic.func_70299_a(x, (is[x] == null) ? ItemStack.field_190927_a : is[x].createItemStack());
            }
            FMLCommonHandler.instance().firePlayerCraftingEvent(Platform.getPlayer((WorldServer)world), details.getOutput(ic, world), (IInventory)ic);
            for (int x = 0; x < ic.func_70302_i_(); ++x) {
                final ItemStack g = ic.func_70301_a(x);
                if (!g.func_190926_b() && g.func_190916_E() > 1) {
                    this.fullSimulation = true;
                }
            }
            for (final IAEItemStack part : details.getCondensedInputs()) {
                final ItemStack g2 = part.createItemStack();
                boolean isAnInput = false;
                for (final IAEItemStack a : details.getCondensedOutputs()) {
                    if (!g2.func_190926_b() && a != null && a.equals(g2)) {
                        isAnInput = true;
                    }
                }
                if (isAnInput) {
                    this.limitQty = true;
                }
                if (g2.func_77973_b().hasContainerItem(g2)) {
                    final boolean b = true;
                    this.containerItems = b;
                    this.limitQty = b;
                }
            }
            final boolean complicated = false;
            if (!this.containerItems) {
                for (final IAEItemStack part2 : details.getCondensedInputs()) {
                    for (int x2 = 0; x2 < list.length; ++x2) {
                        final IAEItemStack comparePart = list[x2];
                        if (part2 != null && part2.equals(comparePart)) {
                            this.nodes.put(new CraftingTreeNode(cc, job, part2.copy(), this, x2, depth + 1), part2.getStackSize());
                            break;
                        }
                    }
                }
            }
            else {
                for (int x3 = 0; x3 < list.length; ++x3) {
                    final IAEItemStack part3 = list[x3];
                    if (part3 != null) {
                        this.nodes.put(new CraftingTreeNode(cc, job, part3.copy(), this, x3, depth + 1), part3.getStackSize());
                    }
                }
            }
        }
        else {
            for (final IAEItemStack part4 : details.getCondensedInputs()) {
                final ItemStack g = part4.createItemStack();
                boolean isAnInput2 = false;
                for (final IAEItemStack a2 : details.getCondensedOutputs()) {
                    if (!g.func_190926_b() && a2 != null && a2.equals(g)) {
                        isAnInput2 = true;
                    }
                }
                if (isAnInput2) {
                    this.limitQty = true;
                }
            }
            for (final IAEItemStack part4 : details.getCondensedInputs()) {
                this.nodes.put(new CraftingTreeNode(cc, job, part4.copy(), this, -1, depth + 1), part4.getStackSize());
            }
        }
    }
    
    boolean notRecursive(final ICraftingPatternDetails details) {
        return this.parent == null || this.parent.notRecursive(details);
    }
    
    long getTimes(final long remaining, final long stackSize) {
        if (this.limitQty || this.fullSimulation) {
            return 1L;
        }
        return remaining / stackSize + ((remaining % stackSize != 0L) ? 1 : 0);
    }
    
    void request(final MECraftingInventory inv, final long i, final IActionSource src) throws CraftBranchFailure, InterruptedException {
        this.job.handlePausing();
        if (this.fullSimulation) {
            final InventoryCrafting ic = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
            for (final Map.Entry<CraftingTreeNode, Long> entry : this.nodes.entrySet()) {
                final IAEItemStack item = entry.getKey().getStack(entry.getValue());
                final IAEItemStack stack = entry.getKey().request(inv, item.getStackSize(), src);
                ic.func_70299_a(entry.getKey().getSlot(), stack.createItemStack());
            }
            FMLCommonHandler.instance().firePlayerCraftingEvent(Platform.getPlayer((WorldServer)this.world), this.details.getOutput(ic, this.world), (IInventory)ic);
            for (int x = 0; x < ic.func_70302_i_(); ++x) {
                ItemStack is = ic.func_70301_a(x);
                is = Platform.getContainerItem(is);
                final IAEItemStack o = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(is);
                if (o != null) {
                    ++this.bytes;
                    inv.injectItems(o, Actionable.MODULATE, src);
                }
            }
        }
        else {
            for (final Map.Entry<CraftingTreeNode, Long> entry2 : this.nodes.entrySet()) {
                final IAEItemStack item2 = entry2.getKey().getStack(entry2.getValue());
                final IAEItemStack stack2 = entry2.getKey().request(inv, item2.getStackSize() * i, src);
                if (this.containerItems) {
                    final ItemStack is2 = Platform.getContainerItem(stack2.createItemStack());
                    final IAEItemStack o2 = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(is2);
                    if (o2 == null) {
                        continue;
                    }
                    ++this.bytes;
                    inv.injectItems(o2, Actionable.MODULATE, src);
                }
            }
        }
        for (final IAEItemStack out : this.details.getCondensedOutputs()) {
            final IAEItemStack o3 = out.copy();
            o3.setStackSize(o3.getStackSize() * i);
            inv.injectItems(o3, Actionable.MODULATE, src);
        }
        this.crafts += i;
    }
    
    void dive(final CraftingJob job) {
        job.addTask(this.getAmountCrafted(this.parent.getStack(1L)), this.crafts, this.details, this.depth);
        for (final CraftingTreeNode pro : this.nodes.keySet()) {
            pro.dive(job);
        }
        job.addBytes(8L + this.crafts + this.bytes);
    }
    
    IAEItemStack getAmountCrafted(IAEItemStack what2) {
        for (final IAEItemStack is : this.details.getCondensedOutputs()) {
            if (is.equals(what2)) {
                what2 = what2.copy();
                what2.setStackSize(is.getStackSize());
                return what2;
            }
        }
        for (final IAEItemStack is : this.details.getCondensedOutputs()) {
            if (is.getItem() == what2.getItem() && (is.getItem().func_77645_m() || is.getItemDamage() == what2.getItemDamage())) {
                what2 = is.copy();
                what2.setStackSize(is.getStackSize());
                return what2;
            }
        }
        throw new IllegalStateException("Crafting Tree construction failed.");
    }
    
    void setSimulate() {
        this.crafts = 0L;
        this.bytes = 0L;
        for (final CraftingTreeNode pro : this.nodes.keySet()) {
            pro.setSimulate();
        }
    }
    
    void setJob(final MECraftingInventory storage, final CraftingCPUCluster craftingCPUCluster, final IActionSource src) throws CraftBranchFailure {
        craftingCPUCluster.addCrafting(this.details, this.crafts);
        for (final CraftingTreeNode pro : this.nodes.keySet()) {
            pro.setJob(storage, craftingCPUCluster, src);
        }
    }
    
    void getPlan(final IItemList<IAEItemStack> plan) {
        for (IAEItemStack i : this.details.getOutputs()) {
            i = i.copy();
            i.setCountRequestable(i.getStackSize() * this.crafts);
            plan.addRequestable(i);
        }
        for (final CraftingTreeNode pro : this.nodes.keySet()) {
            pro.getPlan(plan);
        }
    }
}
