// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util.inventory;

import java.util.stream.Stream;
import thaumicenergistics.util.ForgeUtil;
import java.util.concurrent.atomic.AtomicInteger;
import appeng.api.config.Upgrades;
import thaumicenergistics.api.IThEUpgrade;
import java.util.Optional;
import thaumicenergistics.api.ThEApi;
import appeng.api.implementations.items.IUpgradeModule;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class ThEUpgradeInventory extends ThEInternalInventory
{
    private boolean cached;
    private Map<Object, Integer> cachedUpgrades;
    private ItemStack upgradable;
    
    public ThEUpgradeInventory(final String customName, final int size, final int stackLimit, final ItemStack upgradable) {
        this(customName, size, stackLimit);
        this.upgradable = upgradable;
    }
    
    public ThEUpgradeInventory(final String customName, final int size, final int stackLimit) {
        super(customName, size, stackLimit);
        this.cached = false;
        this.cachedUpgrades = new HashMap<Object, Integer>();
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return (stack.func_77973_b() instanceof IUpgradeModule || ThEApi.instance().upgrades().getUpgrade(stack).isPresent()) && (this.upgradable == null || (this.getMaxUpgrades(stack) > 0 && this.getUpgrades(stack) < this.getMaxUpgrades(stack)));
    }
    
    @Override
    public void func_70296_d() {
        super.func_70296_d();
        this.cached = false;
    }
    
    public int getUpgrades(Object o) {
        if (!this.cached) {
            this.calculateUpgrades();
        }
        if (o instanceof ItemStack) {
            final ItemStack stack = (ItemStack)o;
            if (stack.func_77973_b() instanceof IUpgradeModule) {
                o = ((IUpgradeModule)stack.func_77973_b()).getType(stack);
            }
            else {
                final Optional<IThEUpgrade> upgrade = ThEApi.instance().upgrades().getUpgrade(stack);
                if (upgrade.isPresent()) {
                    o = upgrade.get();
                }
            }
        }
        return this.cachedUpgrades.getOrDefault(o, 0);
    }
    
    private void calculateUpgrades() {
        this.cachedUpgrades.clear();
        this.iterator().forEachRemaining(stack -> {
            Upgrades upgrade = null;
            ThEApi.instance().upgrades().getUpgrade(stack).ifPresent(upgrade -> {
                final Integer n = this.cachedUpgrades.put(upgrade, this.cachedUpgrades.getOrDefault(upgrade, 0) + stack.func_190916_E());
                return;
            });
            if (stack.func_77973_b() instanceof IUpgradeModule) {
                final IUpgradeModule item = (IUpgradeModule)stack.func_77973_b();
                upgrade = item.getType(stack);
                if (upgrade != null) {
                    this.cachedUpgrades.put(upgrade, this.cachedUpgrades.getOrDefault(upgrade, 0) + stack.func_190916_E());
                }
            }
            return;
        });
        this.cached = true;
    }
    
    private int getMaxUpgrades(final ItemStack upgradeStack) {
        final AtomicInteger max = new AtomicInteger(0);
        Upgrades upgrade = null;
        ThEApi.instance().upgrades().getUpgrade(upgradeStack).ifPresent(upgrade -> max.set(upgrade.getSupported(this.upgradable)));
        if (upgradeStack.func_77973_b() instanceof IUpgradeModule) {
            upgrade = ((IUpgradeModule)upgradeStack.func_77973_b()).getType(upgradeStack);
            if (upgrade != null) {
                final Stream<ItemStack> stream = upgrade.getSupported().keySet().stream();
                final Optional<ItemStack> upgradable = stream.filter(o -> ForgeUtil.areItemStacksEqual(this.upgradable, o)).findFirst();
                upgradable.ifPresent(stack -> max.set(upgrade.getSupported().getOrDefault(upgradable.get(), 0)));
            }
        }
        return max.get();
    }
}
