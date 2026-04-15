// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import javax.annotation.Nullable;
import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.network.IOrdinaled;

public interface IBinnieGUID extends IOrdinaled
{
    @Nullable
    Window getWindow(final EntityPlayer p0, final World p1, final int p2, final int p3, final int p4, final Side p5);
}
