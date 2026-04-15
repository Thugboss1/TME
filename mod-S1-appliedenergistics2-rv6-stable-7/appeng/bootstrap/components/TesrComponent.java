// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.tile.AEBaseTile;

public class TesrComponent<T extends AEBaseTile> implements IPreInitComponent
{
    private final Class<T> tileEntityClass;
    private final TileEntitySpecialRenderer<? super T> tesr;
    
    public TesrComponent(final Class<T> tileEntityClass, final TileEntitySpecialRenderer<? super T> tesr) {
        this.tileEntityClass = tileEntityClass;
        this.tesr = tesr;
    }
    
    @Override
    public void preInitialize(final Side side) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)this.tileEntityClass, (TileEntitySpecialRenderer)this.tesr);
    }
}
