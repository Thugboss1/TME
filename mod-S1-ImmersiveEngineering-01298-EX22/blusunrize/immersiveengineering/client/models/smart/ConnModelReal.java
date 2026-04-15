// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.smart;

import java.util.Arrays;
import blusunrize.immersiveengineering.common.util.Utils;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Optional;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.MinecraftForgeClient;
import java.util.concurrent.ExecutionException;
import org.apache.commons.lang3.tuple.ImmutablePair;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import java.util.Set;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockRenderLayer;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ConnModelReal implements IBakedModel
{
    TextureAtlasSprite textureAtlasSprite;
    public static final Cache<Pair<Byte, ExtBlockstateAdapter>, IBakedModel> cache;
    private final IBakedModel base;
    private final ImmutableSet<BlockRenderLayer> layers;
    
    public ConnModelReal(final IBakedModel basic, final ImmutableSet<BlockRenderLayer> layers) {
        this.textureAtlasSprite = Minecraft.func_71410_x().func_147117_R().func_110572_b("immersiveengineering".toLowerCase(Locale.ENGLISH) + ":blocks/wire");
        this.base = basic;
        this.layers = layers;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null && state instanceof IExtendedBlockState) {
            final IExtendedBlockState ext = (IExtendedBlockState)state;
            Object[] additional = null;
            if (ext.getUnlistedProperties().containsKey((Object)IEProperties.TILEENTITY_PASSTHROUGH)) {
                final TileEntity te = (TileEntity)ext.getValue((IUnlistedProperty)IEProperties.TILEENTITY_PASSTHROUGH);
                if (te instanceof IEBlockInterfaces.ICacheData) {
                    additional = ((IEBlockInterfaces.ICacheData)te).getCacheData();
                }
            }
            int x = 0;
            int z = 0;
            if (ext.getUnlistedProperties().containsKey((Object)IEProperties.CONNECTIONS)) {
                final Set<ImmersiveNetHandler.Connection> conns = (Set<ImmersiveNetHandler.Connection>)ext.getValue((IUnlistedProperty)IEProperties.CONNECTIONS);
                if (conns != null && conns.size() > 0) {
                    final BlockPos tmp = conns.iterator().next().start;
                    x = (tmp.func_177958_n() % 16 + 16) % 16;
                    z = (tmp.func_177952_p() % 16 + 16) % 16;
                }
            }
            final ExtBlockstateAdapter ad = new ExtBlockstateAdapter(ext, null, ExtBlockstateAdapter.ONLY_OBJ_CALLBACK, additional);
            final Pair<Byte, ExtBlockstateAdapter> key = (Pair<Byte, ExtBlockstateAdapter>)new ImmutablePair((Object)(byte)(x << 4 | z), (Object)ad);
            try {
                final IBakedModel ret = (IBakedModel)ConnModelReal.cache.get((Object)key, () -> new AssembledBakedModel(ext, this.textureAtlasSprite, this.base, this.layers));
                return ret.func_188616_a(state, (EnumFacing)null, rand);
            }
            catch (final ExecutionException e) {
                e.printStackTrace();
            }
        }
        return this.getBaseQuads(MinecraftForgeClient.getRenderLayer(), state, side, rand);
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.base.func_177554_e();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    private List<BakedQuad> getBaseQuads(final BlockRenderLayer currentLayer, final IBlockState state, final EnumFacing side, final long rand) {
        if (this.layers.contains((Object)currentLayer) || currentLayer == null) {
            return this.base.func_188616_a(state, side, rand);
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    static {
        cache = CacheBuilder.newBuilder().expireAfterAccess(2L, TimeUnit.MINUTES).maximumSize(100L).build();
    }
    
    public class AssembledBakedModel implements IBakedModel
    {
        IBakedModel basic;
        IExtendedBlockState extendedState;
        List<BakedQuad>[] lists;
        TextureAtlasSprite texture;
        private final ImmutableSet<BlockRenderLayer> layers;
        
        public AssembledBakedModel(final IExtendedBlockState iExtendedBlockState, final TextureAtlasSprite tex, final IBakedModel b, final ImmutableSet<BlockRenderLayer> layers) {
            this.basic = b;
            this.extendedState = iExtendedBlockState;
            this.texture = tex;
            this.layers = layers;
        }
        
        @Nonnull
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
            if (layer != BlockRenderLayer.SOLID && layer != BlockRenderLayer.TRANSLUCENT) {
                return ConnModelReal.this.getBaseQuads(layer, state, side, rand);
            }
            if (this.lists == null) {
                this.lists = ClientUtils.convertConnectionFromBlockstate(this.extendedState, this.texture);
            }
            final List<BakedQuad> l = new ArrayList<BakedQuad>(this.lists[layer != BlockRenderLayer.SOLID]);
            l.addAll(ConnModelReal.this.getBaseQuads(layer, state, side, rand));
            return Collections.synchronizedList(l);
        }
        
        public boolean func_177555_b() {
            return false;
        }
        
        public boolean func_177556_c() {
            return false;
        }
        
        public boolean func_188618_c() {
            return false;
        }
        
        @Nonnull
        public TextureAtlasSprite func_177554_e() {
            return ConnModelReal.this.base.func_177554_e();
        }
        
        @Nonnull
        public ItemOverrideList func_188617_f() {
            return ItemOverrideList.field_188022_a;
        }
    }
    
    public static class ExtBlockstateAdapter
    {
        public static final Set<Object> ONLY_OBJ_CALLBACK;
        public static final Set<Object> CONNS_OBJ_CALLBACK;
        final IExtendedBlockState state;
        final BlockRenderLayer layer;
        final String extraCacheKey;
        final Set<Object> ignoredProperties;
        Object[] additionalProperties;
        
        public ExtBlockstateAdapter(final IExtendedBlockState s, final BlockRenderLayer l, final Set<Object> ignored) {
            this.additionalProperties = null;
            this.state = s;
            this.layer = l;
            this.ignoredProperties = ignored;
            if (s.getUnlistedNames().contains(IOBJModelCallback.PROPERTY)) {
                final IOBJModelCallback callback = (IOBJModelCallback)s.getValue((IUnlistedProperty)IOBJModelCallback.PROPERTY);
                if (callback != null) {
                    this.extraCacheKey = callback.getClass() + ";" + callback.getCacheKey(this.state);
                }
                else {
                    this.extraCacheKey = null;
                }
            }
            else {
                this.extraCacheKey = null;
            }
            if (Config.IEConfig.enableDebug && (!this.equals(this) || this.hashCode() != this.hashCode())) {
                String debug = "Basic state:\n";
                debug += this.toStringDebug(this.state);
                debug = debug + "Layer: " + this.layer + "\n";
                debug = debug + "Cache key: " + this.extraCacheKey + "\nAdditional:\n";
                debug += "Ignored:\n";
                for (final Object o : this.ignoredProperties) {
                    debug += this.toStringDebug(o);
                }
                throw new IllegalStateException(debug);
            }
        }
        
        private String toStringProp(final IProperty<?> o) {
            if (o == null) {
                return "PROPERTY WAS NULL";
            }
            return o.getClass() + ": listed, Type: " + o.func_177699_b() + ", Name: " + o.func_177701_a();
        }
        
        private String toStringProp(final IUnlistedProperty<?> o) {
            if (o == null) {
                return "PROPERTY WAS NULL";
            }
            return o.getClass() + ": unlisted, Type: " + o.getType() + ", Name: " + o.getName();
        }
        
        private String toStringDebug(final Object o) {
            if (o == null) {
                return "NULL";
            }
            if (o instanceof IBlockState) {
                String ret = "";
                for (final IProperty<?> p : ((IBlockState)o).func_177227_a()) {
                    ret = ret + this.toStringProp(p) + " has value " + this.toStringDebug(((IBlockState)o).func_177229_b((IProperty)p)) + "\n";
                }
                if (o instanceof IExtendedBlockState) {
                    for (final Map.Entry<IUnlistedProperty<?>, Optional<?>> p2 : ((IExtendedBlockState)o).getUnlistedProperties().entrySet()) {
                        ret = ret + this.toStringProp(p2.getKey()) + " has value " + this.toStringDebug(p2.getValue().orElse(null)) + "\n";
                    }
                }
                return ret;
            }
            if (o instanceof IUnlistedProperty) {
                return this.toStringProp((IUnlistedProperty<?>)o);
            }
            if (o instanceof IProperty) {
                return this.toStringProp((IProperty<?>)o);
            }
            return o.getClass() + ": " + o;
        }
        
        public ExtBlockstateAdapter(final IExtendedBlockState s, final BlockRenderLayer l, final Set<Object> ignored, final Object[] additional) {
            this(s, l, ignored);
            this.additionalProperties = additional;
            if (Config.IEConfig.enableDebug && (!this.equals(this) || this.hashCode() != this.hashCode())) {
                String debug = "Basic state:\n";
                debug += this.toStringDebug(this.state);
                debug = debug + "Layer: " + this.layer + "\n";
                debug = debug + "Cache key: " + this.extraCacheKey + "\nAdditional:\n";
                if (this.additionalProperties != null) {
                    for (final Object o : this.additionalProperties) {
                        debug += this.toStringDebug(o);
                    }
                }
                debug += "Ignored:\n";
                for (final Object o2 : this.ignoredProperties) {
                    debug += this.toStringDebug(o2);
                }
                throw new IllegalStateException(debug);
            }
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExtBlockstateAdapter)) {
                return false;
            }
            final ExtBlockstateAdapter o = (ExtBlockstateAdapter)obj;
            return o.layer == this.layer && !(this.extraCacheKey == null ^ o.extraCacheKey == null) && (this.extraCacheKey == null || this.extraCacheKey.equals(o.extraCacheKey)) && Utils.areArraysEqualIncludingBlockstates(this.additionalProperties, o.additionalProperties) && Utils.areStatesEqual((IBlockState)this.state, (IBlockState)o.state, this.ignoredProperties, true);
        }
        
        @Override
        public int hashCode() {
            int val = (this.layer == null) ? 0 : this.layer.ordinal();
            final int prime = 31;
            if (this.extraCacheKey != null) {
                val = val * 31 + this.extraCacheKey.hashCode();
            }
            val = 31 * val + Utils.hashBlockstate((IBlockState)this.state, this.ignoredProperties, true);
            val = 31 * val + Arrays.hashCode(this.additionalProperties);
            return val;
        }
        
        static {
            ONLY_OBJ_CALLBACK = (Set)ImmutableSet.of((Object)IOBJModelCallback.PROPERTY, (Object)IEProperties.TILEENTITY_PASSTHROUGH);
            CONNS_OBJ_CALLBACK = (Set)ImmutableSet.of((Object)IOBJModelCallback.PROPERTY, (Object)IEProperties.TILEENTITY_PASSTHROUGH, (Object)IEProperties.CONNECTIONS);
        }
    }
}
