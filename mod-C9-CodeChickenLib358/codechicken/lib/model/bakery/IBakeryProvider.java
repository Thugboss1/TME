// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.model.bakery.generation.IBakery;

public interface IBakeryProvider
{
    @SideOnly(Side.CLIENT)
    IBakery getBakery();
}
