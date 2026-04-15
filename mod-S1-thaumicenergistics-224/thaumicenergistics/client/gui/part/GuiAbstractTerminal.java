// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.part;

import thaumicenergistics.container.ContainerBase;
import thaumicenergistics.client.gui.helpers.MERepo;
import thaumicenergistics.client.gui.GuiBase;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IAEStack;

public abstract class GuiAbstractTerminal<T extends IAEStack<T>, C extends IStorageChannel<T>> extends GuiBase
{
    protected MERepo<T> repo;
    private C channel;
    
    public GuiAbstractTerminal(final ContainerBase container) {
        super(container);
    }
    
    public MERepo<T> getRepo() {
        return this.repo;
    }
    
    public C getChannel() {
        return this.channel;
    }
}
