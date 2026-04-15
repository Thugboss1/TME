// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface ILetterHandler
{
    IPostalState handleLetter(final World p0, final IMailAddress p1, final ItemStack p2, final boolean p3);
}
