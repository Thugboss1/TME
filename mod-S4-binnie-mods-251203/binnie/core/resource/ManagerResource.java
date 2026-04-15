// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.resource;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import binnie.core.BinnieCore;
import binnie.core.AbstractMod;
import java.util.ArrayList;
import java.util.List;

public class ManagerResource
{
    private final List<BinnieSprite> sprites;
    
    public ManagerResource() {
        this.sprites = new ArrayList<BinnieSprite>();
    }
    
    public BinnieResource getPNG(final AbstractMod mod, final ResourceType type, final String path) {
        return this.getFile(mod, type, path + ".png");
    }
    
    public BinnieResource getFile(final AbstractMod mod, final ResourceType type, final String path) {
        return new BinnieResource(mod, type, path);
    }
    
    public BinnieResource getPNG(final String mod, final ResourceType type, final String path) {
        return this.getFile(mod, type, path + ".png");
    }
    
    public BinnieResource getFile(final String mod, final ResourceType type, final String path) {
        return new BinnieResource(mod, type, path);
    }
    
    public void registerSprite(final BinnieSprite binnieIcon) {
        this.sprites.add(binnieIcon);
    }
    
    public BinnieSprite getItemSprite(final AbstractMod mod, final String iconFile) {
        return new BinnieSprite(mod, ResourceType.ITEM, iconFile);
    }
    
    public BinnieSprite getItemSprite(final String modId, final String iconFile) {
        return new BinnieSprite(modId, ResourceType.ITEM, iconFile);
    }
    
    public BinnieSprite getBlockSprite(final AbstractMod mod, final String iconFile) {
        return new BinnieSprite(mod, ResourceType.Block, iconFile);
    }
    
    public BinnieSprite getUndiscoveredBeeSprite() {
        return new BinnieSprite("extrabees", ResourceType.ITEM, "icon/undiscovered_bee");
    }
    
    public BinnieSprite getDiscoveredBeeSprite() {
        return new BinnieSprite("extrabees", ResourceType.ITEM, "icon/discovered_bee");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites() {
        for (final BinnieSprite sprite : this.sprites) {
            sprite.registerSprites();
        }
        BinnieCore.getBinnieProxy().reloadSprites();
    }
}
