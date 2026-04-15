// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.definitions;

import appeng.tile.AEBaseTile;

public class TileEntityDefinition
{
    private final Class<? extends AEBaseTile> tileEntityClass;
    private String name;
    private boolean isRegistered;
    
    public TileEntityDefinition(final Class<? extends AEBaseTile> tileEntityClass) {
        this.isRegistered = false;
        this.tileEntityClass = tileEntityClass;
        this.name = null;
    }
    
    public TileEntityDefinition(final Class<? extends AEBaseTile> tileEntityClass, final String optionalName) {
        this.isRegistered = false;
        this.tileEntityClass = tileEntityClass;
        this.name = optionalName;
    }
    
    public Class<? extends AEBaseTile> getTileEntityClass() {
        return this.tileEntityClass;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isRegistered() {
        return this.isRegistered;
    }
    
    public void setRegistered(final boolean registered) {
        this.isRegistered = registered;
    }
}
