// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile.signature;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface SubTileSignature
{
    public static final String SPECIAL_FLOWER_PREFIX = "flower.";
    
    String getUnlocalizedNameForStack(final ItemStack p0);
    
    String getUnlocalizedLoreTextForStack(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    default void addTooltip(final ItemStack stack, final World world, final List<String> tooltip) {
    }
}
