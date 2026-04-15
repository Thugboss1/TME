// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import java.util.Iterator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import java.util.ArrayList;
import appeng.bootstrap.definitions.TileEntityDefinition;
import java.util.List;

public class TileEntityComponent implements IPreInitComponent
{
    private List<TileEntityDefinition> tileEntityDefinitions;
    
    public TileEntityComponent() {
        this.tileEntityDefinitions = new ArrayList<TileEntityDefinition>();
    }
    
    public void addTileEntity(final TileEntityDefinition tileEntityDefinition) {
        if (!this.tileEntityDefinitions.contains(tileEntityDefinition)) {
            this.tileEntityDefinitions.add(tileEntityDefinition);
        }
    }
    
    @Override
    public void preInitialize(final Side side) {
        for (final TileEntityDefinition tileEntityDefinition : this.tileEntityDefinitions) {
            if (!tileEntityDefinition.isRegistered()) {
                GameRegistry.registerTileEntity((Class)tileEntityDefinition.getTileEntityClass(), "appliedenergistics2:" + tileEntityDefinition.getName());
                tileEntityDefinition.setRegistered(true);
            }
        }
    }
}
