// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.google.common.cache.Cache;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;

@SideOnly(Side.CLIENT)
public abstract class ModelBlockCustomCached<B extends Block, K> extends ModelBlockCustom<B, K>
{
    private static final Set<ModelBlockCustomCached> CACHE_PROVIDERS;
    private final Cache<K, IBakedModel> inventoryCache;
    private final Cache<K, IBakedModel> worldCache;
    
    public static void clear() {
        for (final ModelBlockCustomCached modelBlockCached : ModelBlockCustomCached.CACHE_PROVIDERS) {
            modelBlockCached.worldCache.invalidateAll();
            modelBlockCached.inventoryCache.invalidateAll();
            modelBlockCached.onClearCaches();
        }
    }
    
    protected void onClearCaches() {
    }
    
    protected ModelBlockCustomCached(final Class<B> blockClass) {
        super(blockClass);
        this.worldCache = (Cache<K, IBakedModel>)CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.MINUTES).build();
        this.inventoryCache = (Cache<K, IBakedModel>)CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.MINUTES).build();
        ModelBlockCustomCached.CACHE_PROVIDERS.add(this);
    }
    
    @Override
    protected IBakedModel getModel(final IBlockState state) {
        final K key = this.getWorldKey(state);
        IBakedModel model = (IBakedModel)this.worldCache.getIfPresent((Object)key);
        if (model == null) {
            model = super.getModel(state);
            this.worldCache.put((Object)key, (Object)model);
        }
        return model;
    }
    
    @Override
    protected IBakedModel getModel(final ItemStack stack, final World world) {
        final K key = this.getInventoryKey(stack);
        IBakedModel model = (IBakedModel)this.inventoryCache.getIfPresent((Object)key);
        if (model == null) {
            model = this.bakeModel(stack, world, key);
            this.inventoryCache.put((Object)key, (Object)model);
        }
        return model;
    }
    
    static {
        CACHE_PROVIDERS = new HashSet<ModelBlockCustomCached>();
    }
}
