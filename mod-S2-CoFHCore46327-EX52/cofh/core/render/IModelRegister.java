// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IModelRegister
{
    @SideOnly(Side.CLIENT)
    void registerModels();
}
