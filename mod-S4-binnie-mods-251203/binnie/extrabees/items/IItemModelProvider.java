// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;

public interface IItemModelProvider
{
    @SideOnly(Side.CLIENT)
    void registerModel(final Item p0);
}
