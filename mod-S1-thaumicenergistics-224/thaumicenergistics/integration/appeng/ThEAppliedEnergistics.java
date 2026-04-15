// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng;

import java.io.IOException;
import appeng.api.storage.data.IAEStack;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import thaumicenergistics.api.EssentiaStack;
import thaumcraft.api.aspects.Aspect;
import javax.annotation.Nonnull;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IItemList;
import net.minecraft.item.ItemStack;
import appeng.api.config.Upgrades;
import thaumicenergistics.api.ThEApi;
import appeng.api.storage.ICellHandler;
import thaumicenergistics.integration.appeng.cell.CreativeEssentiaCellHandler;
import appeng.api.storage.IStorageChannel;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.AEApi;
import thaumicenergistics.integration.IThEIntegration;

public class ThEAppliedEnergistics implements IThEIntegration
{
    @Override
    public void preInit() {
        AEApi.instance().storage().registerStorageChannel((Class)IEssentiaStorageChannel.class, (IStorageChannel)new EssentiaStorageChannel());
    }
    
    @Override
    public void init() {
        AEApi.instance().registries().cell().addCellHandler((ICellHandler)new CreativeEssentiaCellHandler());
        ThEApi.instance().items().essentiaImportBus().maybeStack(1).ifPresent(stack -> {
            Upgrades.CAPACITY.registerItem(stack, 2);
            Upgrades.SPEED.registerItem(stack, 4);
            return;
        });
        ThEApi.instance().items().essentiaExportBus().maybeStack(1).ifPresent(stack -> {
            Upgrades.CAPACITY.registerItem(stack, 2);
            Upgrades.SPEED.registerItem(stack, 4);
            return;
        });
        ThEApi.instance().items().essentiaStorageBus().maybeStack(1).ifPresent(stack -> Upgrades.CAPACITY.registerItem(stack, 5));
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public String getModID() {
        return "appliedenergistics2";
    }
    
    @Override
    public boolean isRequired() {
        return true;
    }
    
    public static class EssentiaStorageChannel implements IEssentiaStorageChannel
    {
        @Nonnull
        public IItemList<IAEEssentiaStack> createList() {
            return (IItemList<IAEEssentiaStack>)new EssentiaList();
        }
        
        @Nullable
        public IAEEssentiaStack createStack(@Nonnull final Object o) {
            if (o instanceof Aspect) {
                return this.createStack(new EssentiaStack((Aspect)o, Integer.MAX_VALUE));
            }
            if (o instanceof EssentiaStack) {
                return AEEssentiaStack.fromEssentiaStack((EssentiaStack)o);
            }
            if (o instanceof AEEssentiaStack) {
                return ((AEEssentiaStack)o).copy();
            }
            return null;
        }
        
        @Nullable
        public IAEEssentiaStack readFromPacket(@Nonnull final ByteBuf buf) {
            return AEEssentiaStack.fromPacket(buf);
        }
        
        @Nullable
        public IAEEssentiaStack createFromNBT(@Nonnull final NBTTagCompound tag) {
            return AEEssentiaStack.fromNBT(tag);
        }
    }
}
