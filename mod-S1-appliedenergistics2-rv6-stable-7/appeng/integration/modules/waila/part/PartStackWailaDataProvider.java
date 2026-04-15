// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import appeng.api.parts.PartItemStack;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import appeng.api.parts.IPart;

public class PartStackWailaDataProvider extends BasePartWailaDataProvider
{
    @Override
    public ItemStack getWailaStack(final IPart part, final IWailaConfigHandler config, ItemStack partStack) {
        partStack = part.getItemStack(PartItemStack.PICK);
        return partStack;
    }
}
