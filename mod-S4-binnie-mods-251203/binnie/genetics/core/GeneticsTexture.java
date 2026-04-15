// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.core;

import binnie.core.AbstractMod;
import binnie.genetics.Genetics;
import binnie.core.Binnie;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.ResourceType;
import binnie.core.resource.BinnieSprite;
import binnie.core.resource.IBinnieTexture;

public enum GeneticsTexture implements IBinnieTexture
{
    GUI_PROCESS(ResourceType.GUI, "process"), 
    GUI_PROCESS_2(ResourceType.GUI, "process2"), 
    GUI_PROCESS_3(ResourceType.GUI, "process3");
    
    public static BinnieSprite dnaIcon;
    private final String texture;
    private final ResourceType type;
    @SideOnly(Side.CLIENT)
    @Nullable
    private BinnieResource resource;
    
    private GeneticsTexture(final ResourceType base, final String texture) {
        this.texture = texture;
        this.type = base;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BinnieResource getTexture() {
        if (this.resource == null) {
            this.resource = Binnie.RESOURCE.getPNG(Genetics.instance, this.type, this.texture);
        }
        return this.resource;
    }
}
