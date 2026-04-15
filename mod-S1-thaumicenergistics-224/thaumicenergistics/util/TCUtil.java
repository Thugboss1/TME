// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TCUtil
{
    public static void drainVis(final World world, final BlockPos pos, final float vis, final int radis) {
        if (world == null || pos == null || vis <= 0.0f) {
            return;
        }
        if (radis == 0) {
            AuraHelper.drainVis(world, pos, vis, false);
            return;
        }
        int i = radis * 2 + 1;
        i *= i;
        final double toDrain = vis / i;
        float drained = 0.0f;
        for (int x = -16 * radis; x <= 16 * radis; x += 16) {
            for (int z = -16 * radis; z <= 16 * radis; z += 16) {
                drained += AuraHelper.drainVis(world, pos.func_177982_a(x, 0, z), (float)toDrain, false);
            }
        }
        if (drained < vis) {
            for (int x = -16 * radis; x <= 16 * radis; x += 16) {
                for (int z = -16 * radis; z <= 16 * radis; z += 16) {
                    drained += AuraHelper.drainVis(world, pos.func_177982_a(x, 0, z), vis - drained, false);
                }
            }
        }
        if (vis - drained > 0.1) {
            ThELog.error("Failed to drain enough vis from nearby chunks. Drained {} of {}", drained, vis);
        }
    }
    
    public static Aspect getCrystalAspect(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IEssentiaContainerItem) || stack.func_77973_b() != ItemsTC.crystalEssence) {
            return null;
        }
        return ((IEssentiaContainerItem)stack.func_77973_b()).getAspects(stack).getAspects()[0];
    }
    
    public static AspectList getItemAspects(final ItemStack stack) {
        return ThaumcraftApi.internalMethods.getObjectAspects(stack);
    }
}
