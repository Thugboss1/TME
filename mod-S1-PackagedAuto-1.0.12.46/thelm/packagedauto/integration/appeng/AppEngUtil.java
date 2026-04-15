// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng;

import appeng.api.parts.IPartHost;
import appeng.helpers.IInterfaceHost;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import appeng.api.storage.data.IAEItemStack;

public class AppEngUtil
{
    private AppEngUtil() {
    }
    
    public static IAEItemStack[] condenseStacks(final IAEItemStack... stacks) {
        final Map<IAEItemStack, IAEItemStack> map = new LinkedHashMap<IAEItemStack, IAEItemStack>();
        for (final IAEItemStack stack : stacks) {
            if (stack != null) {
                final IAEItemStack stored = map.get(stack);
                if (stored == null) {
                    map.put(stack, stack.copy());
                }
                else {
                    stored.add(stack);
                }
            }
        }
        final IAEItemStack[] ret = new IAEItemStack[map.size()];
        int i = 0;
        for (final IAEItemStack stack : map.values()) {
            ret[i] = stack;
            ++i;
        }
        return ret;
    }
    
    public static boolean isInterface(final TileEntity tile, final EnumFacing facing) {
        return tile instanceof IInterfaceHost || (tile instanceof IPartHost && ((IPartHost)tile).getPart(facing) instanceof IInterfaceHost);
    }
}
