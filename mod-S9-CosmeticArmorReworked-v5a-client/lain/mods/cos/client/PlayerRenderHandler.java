// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraftforge.fml.common.Loader;
import lain.mods.cos.inventory.InventoryCosArmor;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import baubles.api.BaublesApi;
import net.minecraftforge.client.event.RenderPlayerEvent;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.cache.LoadingCache;

public class PlayerRenderHandler
{
    public static boolean HideCosArmor;
    private static final boolean isBaublesLoaded;
    private final LoadingCache<EntityPlayer, CachedInventory> cache;
    
    public PlayerRenderHandler() {
        this.cache = (LoadingCache<EntityPlayer, CachedInventory>)CacheBuilder.newBuilder().expireAfterAccess(60L, TimeUnit.SECONDS).build((CacheLoader)new CacheLoader<EntityPlayer, CachedInventory>() {
            public CachedInventory load(final EntityPlayer owner) throws Exception {
                return new CachedInventory(owner.field_71071_by.field_70460_b.size() + (PlayerRenderHandler.isBaublesLoaded ? 7 : 0));
            }
        });
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public void handleCanceledEvent(final RenderPlayerEvent.Pre event) {
        if (!event.isCanceled()) {
            return;
        }
        final CachedInventory cachedInv = (CachedInventory)this.cache.getUnchecked((Object)event.getEntityPlayer());
        final NonNullList<ItemStack> cachedArmor = cachedInv.stacks;
        final NonNullList<ItemStack> armor = (NonNullList<ItemStack>)event.getEntityPlayer().field_71071_by.field_70460_b;
        if (armor.size() > cachedArmor.size()) {
            this.cache.invalidate((Object)event.getEntityPlayer());
            return;
        }
        if (cachedInv.state != 0) {
            for (int i = 0; i < armor.size(); ++i) {
                armor.set(i, cachedArmor.get(i));
            }
            if (PlayerRenderHandler.isBaublesLoaded) {
                try {
                    final IBaublesItemHandler bh = BaublesApi.getBaublesHandler(event.getEntityPlayer());
                    final boolean block = bh.isEventBlocked();
                    bh.setEventBlock(true);
                    for (int j = 0; j < bh.getSlots(); ++j) {
                        bh.setStackInSlot(j, (ItemStack)cachedArmor.get(4 + j));
                    }
                    bh.setEventBlock(block);
                }
                catch (final Throwable t) {}
            }
            cachedInv.state = 0;
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void handleEvent(final RenderPlayerEvent.Post event) {
        final CachedInventory cachedInv = (CachedInventory)this.cache.getUnchecked((Object)event.getEntityPlayer());
        final NonNullList<ItemStack> cachedArmor = cachedInv.stacks;
        final NonNullList<ItemStack> armor = (NonNullList<ItemStack>)event.getEntityPlayer().field_71071_by.field_70460_b;
        if (armor.size() > cachedArmor.size()) {
            this.cache.invalidate((Object)event.getEntityPlayer());
            return;
        }
        if (cachedInv.state != 0) {
            for (int i = 0; i < armor.size(); ++i) {
                armor.set(i, cachedArmor.get(i));
            }
            if (PlayerRenderHandler.isBaublesLoaded) {
                try {
                    final IBaublesItemHandler bh = BaublesApi.getBaublesHandler(event.getEntityPlayer());
                    final boolean block = bh.isEventBlocked();
                    bh.setEventBlock(true);
                    for (int j = 0; j < bh.getSlots(); ++j) {
                        bh.setStackInSlot(j, (ItemStack)cachedArmor.get(4 + j));
                    }
                    bh.setEventBlock(block);
                }
                catch (final Throwable t) {}
            }
            cachedInv.state = 0;
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH, receiveCanceled = true)
    public void handleEvent(final RenderPlayerEvent.Pre event) {
        final CachedInventory cachedInv = (CachedInventory)this.cache.getUnchecked((Object)event.getEntityPlayer());
        final NonNullList<ItemStack> cachedArmor = cachedInv.stacks;
        final InventoryCosArmor cosArmor = CosmeticArmorReworked.invMan.getCosArmorInventoryClient(event.getEntityPlayer().func_110124_au());
        final NonNullList<ItemStack> armor = (NonNullList<ItemStack>)event.getEntityPlayer().field_71071_by.field_70460_b;
        if (armor.size() > cachedArmor.size()) {
            this.cache.invalidate((Object)event.getEntityPlayer());
            return;
        }
        if (cachedInv.state != 0) {
            for (int i = 0; i < armor.size(); ++i) {
                armor.set(i, cachedArmor.get(i));
            }
            if (PlayerRenderHandler.isBaublesLoaded) {
                try {
                    final IBaublesItemHandler bh = BaublesApi.getBaublesHandler(event.getEntityPlayer());
                    final boolean block = bh.isEventBlocked();
                    bh.setEventBlock(true);
                    for (int j = 0; j < bh.getSlots(); ++j) {
                        bh.setStackInSlot(j, (ItemStack)cachedArmor.get(4 + j));
                    }
                    bh.setEventBlock(block);
                }
                catch (final Throwable t) {}
            }
            cachedInv.state = 0;
        }
        for (int i = 0; i < armor.size(); ++i) {
            cachedArmor.set(i, armor.get(i));
        }
        if (PlayerRenderHandler.isBaublesLoaded) {
            try {
                final IBaublesItemHandler bh = BaublesApi.getBaublesHandler(event.getEntityPlayer());
                for (int k = 0; k < bh.getSlots(); ++k) {
                    cachedArmor.set(4 + k, (Object)bh.getStackInSlot(k));
                }
            }
            catch (final Throwable t2) {}
        }
        cachedInv.state = 1;
        if (PlayerRenderHandler.HideCosArmor) {
            return;
        }
        for (int i = 0; i < armor.size(); ++i) {
            if (i < 4) {
                if (cosArmor.isSkinArmor(i)) {
                    armor.set(i, (Object)ItemStack.field_190927_a);
                }
                else if (!cosArmor.func_70301_a(i).func_190926_b()) {
                    armor.set(i, (Object)cosArmor.func_70301_a(i));
                }
            }
        }
        if (PlayerRenderHandler.isBaublesLoaded) {
            try {
                final IBaublesItemHandler bh = BaublesApi.getBaublesHandler(event.getEntityPlayer());
                final boolean block = bh.isEventBlocked();
                bh.setEventBlock(true);
                for (int j = 0; j < bh.getSlots(); ++j) {
                    if (cosArmor.isSkinArmor(4 + j)) {
                        bh.setStackInSlot(j, ItemStack.field_190927_a);
                    }
                    else if (!cosArmor.func_70301_a(4 + j).func_190926_b()) {
                        bh.setStackInSlot(j, cosArmor.func_70301_a(4 + j));
                    }
                }
                bh.setEventBlock(block);
            }
            catch (final Throwable t3) {}
        }
    }
    
    static {
        PlayerRenderHandler.HideCosArmor = false;
        isBaublesLoaded = Loader.isModLoaded("baubles");
    }
    
    private static class CachedInventory
    {
        NonNullList<ItemStack> stacks;
        int state;
        
        CachedInventory(final int size) {
            this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
            this.state = 0;
        }
    }
}
