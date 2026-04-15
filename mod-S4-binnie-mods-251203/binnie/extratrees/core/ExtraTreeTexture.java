// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.core;

import binnie.core.AbstractMod;
import binnie.extratrees.ExtraTrees;
import binnie.core.Binnie;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.ResourceType;
import binnie.core.resource.IBinnieTexture;

public enum ExtraTreeTexture implements IBinnieTexture
{
    GUI(ResourceType.GUI, "gui");
    
    private final String texture;
    private final ResourceType type;
    @SideOnly(Side.CLIENT)
    @Nullable
    private BinnieResource resource;
    
    private ExtraTreeTexture(final ResourceType base, final String texture) {
        this.texture = texture;
        this.type = base;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BinnieResource getTexture() {
        if (this.resource == null) {
            this.resource = Binnie.RESOURCE.getPNG(ExtraTrees.instance, this.type, this.texture);
        }
        return this.resource;
    }
}
