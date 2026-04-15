// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import java.util.List;

public interface ITileInfo
{
    void getTileInfo(final List<ITextComponent> p0, final EnumFacing p1, final EntityPlayer p2, final boolean p3);
}
