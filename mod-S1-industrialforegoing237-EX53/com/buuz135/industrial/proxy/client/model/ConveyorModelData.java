// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.model;

import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import com.buuz135.industrial.utils.PropertyUnlisted;

public class ConveyorModelData
{
    public static final PropertyUnlisted<ConveyorModelData> UPGRADE_PROPERTY;
    private Map<EnumFacing, ConveyorUpgrade> upgrades;
    
    public ConveyorModelData(final Map<EnumFacing, ConveyorUpgrade> upgrades) {
        this.upgrades = upgrades;
    }
    
    public Map<EnumFacing, ConveyorUpgrade> getUpgrades() {
        return this.upgrades;
    }
    
    static {
        UPGRADE_PROPERTY = PropertyUnlisted.create("upgrade", ConveyorModelData.class);
    }
}
