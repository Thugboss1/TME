// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.texture;

import binnie.core.AbstractMod;
import binnie.core.BinnieCore;
import binnie.core.Binnie;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.ResourceType;
import binnie.core.resource.IBinnieTexture;

public enum BinnieCoreTexture implements IBinnieTexture
{
    GUI_BREEDING(ResourceType.GUI, "breeding"), 
    GUI_ANALYST(ResourceType.GUI, "guianalyst"), 
    GUI_PUNNETT(ResourceType.GUI, "punnett");
    
    private final String texture;
    private final ResourceType type;
    @SideOnly(Side.CLIENT)
    @Nullable
    private BinnieResource resource;
    
    private BinnieCoreTexture(final ResourceType base, final String texture) {
        this.texture = texture;
        this.type = base;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BinnieResource getTexture() {
        if (this.resource == null) {
            this.resource = Binnie.RESOURCE.getPNG(BinnieCore.getInstance(), this.type, this.texture);
        }
        return this.resource;
    }
}
