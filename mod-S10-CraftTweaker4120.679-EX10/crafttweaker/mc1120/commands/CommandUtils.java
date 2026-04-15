// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.item.ItemStack;

public class CommandUtils
{
    public static List<String> getOreDictOfItem(final ItemStack stack) {
        final int[] ids = OreDictionary.getOreIDs(stack);
        final List<String> names = new ArrayList<String>();
        for (final int id : ids) {
            names.add(OreDictionary.getOreName(id));
        }
        return names;
    }
    
    public static RayTraceResult getPlayerLookat(final EntityPlayer player, final double range) {
        final Vec3d eyes = player.func_174824_e(1.0f);
        return player.func_130014_f_().func_72933_a(eyes, eyes.func_178787_e(player.func_70040_Z().func_186678_a(range)));
    }
}
