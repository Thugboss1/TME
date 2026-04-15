// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.stylesheet;

import binnie.core.resource.ResourceType;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.IBinnieTexture;

class ParsedTextureSheet implements IBinnieTexture
{
    private final String modid;
    private final String path;
    @SideOnly(Side.CLIENT)
    @Nullable
    private BinnieResource resource;
    
    public ParsedTextureSheet(final String modid, final String path) {
        this.modid = modid;
        this.path = path;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BinnieResource getTexture() {
        if (this.resource == null) {
            this.resource = new BinnieResource(this.modid, ResourceType.GUI, this.path);
        }
        return this.resource;
    }
}
