// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import appeng.util.item.AEItemStack;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.Item;
import appeng.items.storage.ItemViewCell;
import appeng.api.config.Actionable;
import net.minecraft.inventory.IInventory;
import appeng.util.inv.WrapperInvItemHandler;
import net.minecraft.inventory.Container;
import appeng.container.ContainerNull;
import java.util.Arrays;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.CraftingManager;
import appeng.container.implementations.ContainerCraftingTerm;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import java.util.List;
import appeng.api.storage.IMEMonitor;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import appeng.api.storage.data.IItemList;
import appeng.util.inv.AdaptorItemHandler;
import appeng.util.inv.WrapperCursorItemHandler;
import appeng.util.InventoryAdaptor;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.util.Platform;
import appeng.helpers.InventoryAction;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import appeng.helpers.IContainerCraftingPacket;
import appeng.api.storage.IStorageMonitorable;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.networking.security.IActionSource;
import net.minecraftforge.items.IItemHandler;

public class SlotCraftingTerm extends AppEngCraftingSlot
{
    private final IItemHandler craftInv;
    private final IItemHandler pattern;
    private final IActionSource mySrc;
    private final IEnergySource energySrc;
    private final IStorageMonitorable storage;
    private final IContainerCraftingPacket container;
    
    public SlotCraftingTerm(final EntityPlayer player, final IActionSource mySrc, final IEnergySource energySrc, final IStorageMonitorable storage, final IItemHandler cMatrix, final IItemHandler secondMatrix, final IItemHandler output, final int x, final int y, final IContainerCraftingPacket ccp) {
        super(player, cMatrix, output, 0, x, y);
        this.energySrc = energySrc;
        this.storage = storage;
        this.mySrc = mySrc;
        this.pattern = cMatrix;
        this.craftInv = secondMatrix;
        this.container = ccp;
    }
    
    public IItemHandler getCraftingMatrix() {
        return this.craftInv;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
    
    @Override
    public ItemStack func_190901_a(final EntityPlayer p, final ItemStack is) {
        return is;
    }
    
    public void doClick(final InventoryAction action, final EntityPlayer who) {
        if (this.func_75211_c().func_190926_b()) {
            return;
        }
        if (Platform.isClient()) {
            return;
        }
        final IMEMonitor<IAEItemStack> inv = this.storage.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        final int howManyPerCraft = this.func_75211_c().func_190916_E();
        int maxTimesToCraft = 0;
        InventoryAdaptor ia = null;
        if (action == InventoryAction.CRAFT_SHIFT) {
            ia = InventoryAdaptor.getAdaptor(who);
            maxTimesToCraft = (int)Math.floor(this.func_75211_c().func_77976_d() / (double)howManyPerCraft);
        }
        else if (action == InventoryAction.CRAFT_STACK) {
            ia = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(who.field_71071_by));
            maxTimesToCraft = (int)Math.floor(this.func_75211_c().func_77976_d() / (double)howManyPerCraft);
        }
        else {
            ia = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(who.field_71071_by));
            maxTimesToCraft = 1;
        }
        maxTimesToCraft = this.capCraftingAttempts(maxTimesToCraft);
        if (ia == null) {
            return;
        }
        final ItemStack rs = this.func_75211_c().func_77946_l();
        if (rs.func_190926_b()) {
            return;
        }
        for (int x = 0; x < maxTimesToCraft; ++x) {
            if (ia.simulateAdd(rs).func_190926_b()) {
                final IItemList<IAEItemStack> all = inv.getStorageList();
                final ItemStack extra = ia.addItems(this.craftItem(who, rs, inv, all));
                if (!extra.func_190926_b()) {
                    final List<ItemStack> drops = new ArrayList<ItemStack>();
                    drops.add(extra);
                    Platform.spawnDrops(who.field_70170_p, new BlockPos((int)who.field_70165_t, (int)who.field_70163_u, (int)who.field_70161_v), drops);
                    return;
                }
            }
        }
    }
    
    protected IRecipe findRecipe(final InventoryCrafting ic, final World world) {
        if (this.container instanceof ContainerCraftingTerm) {
            final ContainerCraftingTerm containerTerminal = (ContainerCraftingTerm)this.container;
            final IRecipe recipe = containerTerminal.getCurrentRecipe();
            if (recipe != null && recipe.func_77569_a(ic, world)) {
                return containerTerminal.getCurrentRecipe();
            }
        }
        return CraftingManager.func_192413_b(ic, world);
    }
    
    @Override
    protected NonNullList<ItemStack> getRemainingItems(final InventoryCrafting ic, final World world) {
        if (this.container instanceof ContainerCraftingTerm) {
            final ContainerCraftingTerm containerTerminal = (ContainerCraftingTerm)this.container;
            final IRecipe recipe = containerTerminal.getCurrentRecipe();
            if (recipe != null && recipe.func_77569_a(ic, world)) {
                return (NonNullList<ItemStack>)containerTerminal.getCurrentRecipe().func_179532_b(ic);
            }
        }
        return (NonNullList<ItemStack>)CraftingManager.func_180303_b(ic, world);
    }
    
    private int capCraftingAttempts(final int maxTimesToCraft) {
        return maxTimesToCraft;
    }
    
    private ItemStack craftItem(final EntityPlayer p, final ItemStack request, final IMEMonitor<IAEItemStack> inv, final IItemList all) {
        ItemStack is = this.func_75211_c();
        if (!is.func_190926_b() && ItemStack.func_179545_c(request, is)) {
            final ItemStack[] set = new ItemStack[this.getPattern().getSlots()];
            Arrays.fill(set, ItemStack.field_190927_a);
            if (Platform.isServer()) {
                final InventoryCrafting ic = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
                for (int x = 0; x < 9; ++x) {
                    ic.func_70299_a(x, this.getPattern().getStackInSlot(x));
                }
                final IRecipe r = this.findRecipe(ic, p.field_70170_p);
                if (r == null) {
                    final Item target = request.func_77973_b();
                    if (target.func_77645_m() && target.isRepairable()) {
                        boolean isBad = false;
                        for (int x2 = 0; x2 < ic.func_70302_i_(); ++x2) {
                            final ItemStack pis = ic.func_70301_a(x2);
                            if (!pis.func_190926_b()) {
                                if (pis.func_77973_b() != target) {
                                    isBad = true;
                                }
                            }
                        }
                        if (!isBad) {
                            super.func_190901_a(p, is);
                            p.field_71070_bA.func_75130_a((IInventory)new WrapperInvItemHandler(this.craftInv));
                            return request;
                        }
                    }
                    return ItemStack.field_190927_a;
                }
                is = r.func_77572_b(ic);
                if (inv != null) {
                    for (int x3 = 0; x3 < this.getPattern().getSlots(); ++x3) {
                        if (!this.getPattern().getStackInSlot(x3).func_190926_b()) {
                            ic.func_70299_a(x3, set[x3] = Platform.extractItemsByRecipe(this.energySrc, this.mySrc, inv, p.field_70170_p, r, is, ic, this.getPattern().getStackInSlot(x3), x3, all, Actionable.MODULATE, ItemViewCell.createFilter(this.container.getViewCells())));
                        }
                    }
                }
            }
            if (this.preCraft(p, inv, set, is)) {
                this.makeItem(p, is);
                this.postCraft(p, inv, set, is);
            }
            p.field_71070_bA.func_75130_a((IInventory)new WrapperInvItemHandler(this.craftInv));
            return is;
        }
        return ItemStack.field_190927_a;
    }
    
    private boolean preCraft(final EntityPlayer p, final IMEMonitor<IAEItemStack> inv, final ItemStack[] set, final ItemStack result) {
        return true;
    }
    
    private void makeItem(final EntityPlayer p, final ItemStack is) {
        super.func_190901_a(p, is);
    }
    
    private void postCraft(final EntityPlayer p, final IMEMonitor<IAEItemStack> inv, final ItemStack[] set, final ItemStack result) {
        final List<ItemStack> drops = new ArrayList<ItemStack>();
        if (Platform.isServer()) {
            for (int x = 0; x < this.craftInv.getSlots(); ++x) {
                if (this.craftInv.getStackInSlot(x).func_190926_b()) {
                    ItemHandlerUtil.setStackInSlot(this.craftInv, x, set[x]);
                }
                else if (!set[x].func_190926_b()) {
                    final IAEItemStack fail = inv.injectItems(AEItemStack.fromItemStack(set[x]), Actionable.MODULATE, this.mySrc);
                    if (fail != null) {
                        drops.add(fail.createItemStack());
                    }
                }
            }
        }
        if (drops.size() > 0) {
            Platform.spawnDrops(p.field_70170_p, new BlockPos((int)p.field_70165_t, (int)p.field_70163_u, (int)p.field_70161_v), drops);
        }
    }
    
    IItemHandler getPattern() {
        return this.pattern;
    }
}
