// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.cell;

import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.storage.IStorageChannel;
import java.util.function.Consumer;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.config.AccessRestriction;
import appeng.api.config.IncludeExclude;
import javax.annotation.Nullable;
import appeng.api.storage.ICellInventory;
import appeng.api.storage.ISaveProvider;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.util.AEUtil;
import thaumcraft.api.aspects.Aspect;
import thaumicenergistics.integration.appeng.EssentiaList;
import appeng.api.storage.data.IItemList;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.ICellInventoryHandler;

public class CreativeEssentiaCellInventory implements ICellInventoryHandler<IAEEssentiaStack>
{
    private IItemList<IAEEssentiaStack> storedAspects;
    
    private CreativeEssentiaCellInventory() {
        this.storedAspects = (IItemList<IAEEssentiaStack>)new EssentiaList();
        Aspect.aspects.forEach((s, aspect) -> this.storedAspects.add((IAEStack)AEUtil.getAEStackFromAspect(aspect, 1000)));
    }
    
    public static ICellInventoryHandler getCell(final ItemStack s, final ISaveProvider c) {
        return (ICellInventoryHandler)new CreativeEssentiaCellInventory();
    }
    
    @Nullable
    public ICellInventory<IAEEssentiaStack> getCellInv() {
        return null;
    }
    
    public boolean isPreformatted() {
        return false;
    }
    
    public boolean isFuzzy() {
        return false;
    }
    
    public IncludeExclude getIncludeExcludeMode() {
        return IncludeExclude.WHITELIST;
    }
    
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    public boolean isPrioritized(final IAEEssentiaStack iaeEssentiaStack) {
        return false;
    }
    
    public boolean canAccept(final IAEEssentiaStack iaeEssentiaStack) {
        return true;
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
    
    public IAEEssentiaStack injectItems(final IAEEssentiaStack stack, final Actionable actionable, final IActionSource src) {
        return null;
    }
    
    public IAEEssentiaStack extractItems(final IAEEssentiaStack stack, final Actionable actionable, final IActionSource src) {
        return (IAEEssentiaStack)stack.copy();
    }
    
    public IItemList<IAEEssentiaStack> getAvailableItems(final IItemList<IAEEssentiaStack> list) {
        this.storedAspects.forEach((Consumer)list::add);
        return list;
    }
    
    public IStorageChannel<IAEEssentiaStack> getChannel() {
        return AEUtil.getStorageChannel((Class<IStorageChannel<IAEEssentiaStack>>)IEssentiaStorageChannel.class);
    }
}
