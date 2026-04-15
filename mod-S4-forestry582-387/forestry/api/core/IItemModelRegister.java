// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;

public interface IItemModelRegister
{
    @SideOnly(Side.CLIENT)
    void registerModel(final Item p0, final IModelManager p1);
}
