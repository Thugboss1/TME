// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface IPostalCarrier
{
    EnumAddressee getType();
    
    String getName();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite();
    
    IPostalState deliverLetter(final World p0, final IPostOffice p1, final IMailAddress p2, final ItemStack p3, final boolean p4);
}
