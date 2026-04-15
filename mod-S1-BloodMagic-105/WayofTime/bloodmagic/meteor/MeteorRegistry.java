// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.meteor;

import com.google.common.collect.Maps;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class MeteorRegistry
{
    public static Map<ItemStack, Meteor> meteorMap;
    
    public static void registerMeteor(final ItemStack stack, final Meteor holder) {
        if (!stack.func_190926_b()) {
            MeteorRegistry.meteorMap.put(stack, holder);
        }
    }
    
    public static void registerMeteor(final ItemStack stack, final List<MeteorComponent> componentList, final float explosionStrength, final int radius) {
        final Meteor holder = new Meteor(stack, componentList, explosionStrength, radius);
        registerMeteor(stack, holder);
    }
    
    @Nullable
    public static Meteor getMeteorForItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        for (final Map.Entry<ItemStack, Meteor> entry : MeteorRegistry.meteorMap.entrySet()) {
            if (ItemStack.func_179545_c(stack, (ItemStack)entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    public static void generateMeteorForItem(final ItemStack stack, final World world, final BlockPos pos, final IBlockState fillerBlock, final double radiusModifier, final double explosionModifier, final double fillerChance) {
        final Meteor meteor = getMeteorForItem(stack);
        if (meteor != null) {
            meteor.generateMeteor(world, pos, fillerBlock, radiusModifier, explosionModifier, fillerChance);
        }
    }
    
    static {
        MeteorRegistry.meteorMap = Maps.newHashMap();
    }
}
