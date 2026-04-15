// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models.baker;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelBakerFace
{
    public final EnumFacing face;
    public final TextureAtlasSprite spite;
    public final int colorIndex;
    
    public ModelBakerFace(final EnumFacing face, final int colorIndex, final TextureAtlasSprite sprite) {
        this.colorIndex = colorIndex;
        this.face = face;
        this.spite = sprite;
    }
}
