// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.grid;

import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.config.AccessRestriction;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.data.IItemList;
import thaumcraft.api.aspects.Aspect;
import thaumicenergistics.util.AEUtil;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import thaumicenergistics.util.EssentiaFilter;
import thaumcraft.api.aspects.IAspectContainer;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.IMEInventoryHandler;

public class EssentiaContainerAdapter implements IMEInventoryHandler<IAEEssentiaStack>
{
    private IAspectContainer container;
    private EssentiaFilter config;
    
    public EssentiaContainerAdapter(final IAspectContainer container, final EssentiaFilter config) {
        this.container = container;
        this.config = config;
    }
    
    public IAEEssentiaStack injectItems(final IAEEssentiaStack input, final Actionable type, final IActionSource src) {
        if (input == null || !input.isMeaningful()) {
            return input;
        }
        if (!this.container.doesContainerAccept(input.getAspect())) {
            return input;
        }
        final int notAdded = this.container.addToContainer(input.getAspect(), (int)input.getStackSize());
        if (type == Actionable.SIMULATE) {
            this.container.takeFromContainer(input.getAspect(), (int)input.getStackSize() - notAdded);
        }
        if (notAdded > 0) {
            return (IAEEssentiaStack)input.setStackSize((long)notAdded);
        }
        return null;
    }
    
    public IAEEssentiaStack extractItems(final IAEEssentiaStack request, final Actionable mode, final IActionSource src) {
        if (request == null || !request.isMeaningful()) {
            return null;
        }
        if (this.container.containerContains(request.getAspect()) <= 0) {
            return null;
        }
        final Aspect aspect = request.getAspect();
        final int max = (int)Math.min(this.container.containerContains(aspect), request.getStackSize());
        if (mode == Actionable.SIMULATE) {
            return AEUtil.getAEStackFromAspect(aspect, max);
        }
        final boolean worked = this.container.takeFromContainer(aspect, max);
        if (!worked) {
            return null;
        }
        return (IAEEssentiaStack)request.setStackSize((long)max);
    }
    
    public IItemList<IAEEssentiaStack> getAvailableItems(final IItemList<IAEEssentiaStack> out) {
        if (this.container == null) {
            return out;
        }
        for (final Aspect aspect : this.container.getAspects().getAspects()) {
            out.add((IAEStack)AEUtil.getAEStackFromAspect(aspect, this.container.containerContains(aspect)));
        }
        return out;
    }
    
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    public boolean isPrioritized(final IAEEssentiaStack input) {
        return false;
    }
    
    public boolean canAccept(final IAEEssentiaStack input) {
        return this.container != null && this.container.doesContainerAccept(input.getAspect()) && this.config.isInFilter(input.getAspect());
    }
    
    public int getPriority() {
        return 0;
    }
    
    public int getSlot() {
        return 0;
    }
    
    public boolean validForPass(final int i) {
        return true;
    }
    
    public IStorageChannel<IAEEssentiaStack> getChannel() {
        return (IStorageChannel<IAEEssentiaStack>)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
}
