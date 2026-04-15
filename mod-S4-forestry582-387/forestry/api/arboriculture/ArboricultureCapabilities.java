// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraftforge.common.capabilities.CapabilityInject;
import forestry.api.core.IArmorNaturalist;
import net.minecraftforge.common.capabilities.Capability;

public class ArboricultureCapabilities
{
    @CapabilityInject(IArmorNaturalist.class)
    public static Capability<IArmorNaturalist> ARMOR_NATURALIST;
}
