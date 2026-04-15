// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.textures;

import binnie.core.resource.ResourceType;
import binnie.core.Binnie;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.resource.BinnieResource;
import binnie.core.resource.IBinnieTexture;

public enum CraftGUITextureSheet implements IBinnieTexture
{
    CONTROLS("controls"), 
    PANEL("panels"), 
    SLOTS("slots");
    
    private final String name;
    @SideOnly(Side.CLIENT)
    @Nullable
    private BinnieResource resource;
    
    private CraftGUITextureSheet(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BinnieResource getTexture() {
        if (this.resource == null) {
            this.resource = Binnie.RESOURCE.getPNG("binniecore", ResourceType.GUI, "craftgui-" + this.name);
        }
        return this.resource;
    }
}
