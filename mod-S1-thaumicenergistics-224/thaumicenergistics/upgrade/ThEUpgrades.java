// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.upgrade;

import java.util.Optional;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import thaumicenergistics.api.IThEItems;
import java.util.List;
import thaumicenergistics.api.IThEUpgrade;
import thaumicenergistics.api.IThEUpgrades;

public class ThEUpgrades implements IThEUpgrades
{
    private IThEUpgrade arcaneCharger;
    private List<IThEUpgrade> upgrades;
    
    public ThEUpgrades(final IThEItems items) {
        (this.upgrades = new ArrayList<IThEUpgrade>()).add(this.arcaneCharger = new ThEUpgrade(items.upgradeArcane()));
    }
    
    @Override
    public IThEUpgrade arcaneCharger() {
        return this.arcaneCharger;
    }
    
    @Override
    public Optional<IThEUpgrade> getUpgrade(final ItemStack stack) {
        return this.getUpgrades().stream().filter(upgrade -> upgrade.getDefinition().isSameAs(stack)).findFirst();
    }
    
    @Override
    public List<IThEUpgrade> getUpgrades() {
        return this.upgrades;
    }
}
