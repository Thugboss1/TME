// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Deprecated
public interface IStateMapperRegister
{
    @SideOnly(Side.CLIENT)
    void registerStateMapper();
}
