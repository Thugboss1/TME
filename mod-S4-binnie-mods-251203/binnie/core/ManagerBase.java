// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

public abstract class ManagerBase implements IInitializable
{
    public ManagerBase() {
        Binnie.MANAGERS.add(this);
    }
}
