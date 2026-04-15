// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.model;

import com.google.common.cache.CacheBuilder;
import net.minecraft.util.ResourceLocation;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.client.model.IModel;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.block.properties.IProperty;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import org.apache.commons.lang3.tuple.Pair;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ConveyorBlockModel implements IBakedModel
{
    public static Cache<Pair<Pair<String, Pair<EnumFacing, EnumFacing>>, EnumFacing>, List<BakedQuad>> CACHE;
    private IModelState state;
    private VertexFormat format;
    private IBakedModel previousConveyor;
    private Map<EnumFacing, List<BakedQuad>> prevQuads;
    
    public ConveyorBlockModel(final IBakedModel previousConveyor) {
        this.prevQuads = new HashMap<EnumFacing, List<BakedQuad>>();
        this.previousConveyor = previousConveyor;
        this.state = (IModelState)TRSRTransformation.identity();
        this.format = DefaultVertexFormats.field_176600_a;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (state == null || !(state instanceof IExtendedBlockState)) {
            if (!this.prevQuads.containsKey(side)) {
                this.prevQuads.put(side, this.previousConveyor.func_188616_a(state, side, rand));
            }
            return this.prevQuads.get(side);
        }
        if (!this.prevQuads.containsKey(side)) {
            this.prevQuads.put(side, this.previousConveyor.func_188616_a(state, side, rand));
        }
        final ConveyorModelData data = (ConveyorModelData)((IExtendedBlockState)state).getValue((IUnlistedProperty)ConveyorModelData.UPGRADE_PROPERTY);
        final List<BakedQuad> quads = new ArrayList<BakedQuad>(this.prevQuads.get(side));
        for (final ConveyorUpgrade upgrade : data.getUpgrades().values()) {
            if (upgrade == null) {
                continue;
            }
            List<BakedQuad> upgradeQuads = (List<BakedQuad>)ConveyorBlockModel.CACHE.getIfPresent((Object)Pair.of((Object)Pair.of((Object)upgrade.getFactory().getRegistryName().toString(), (Object)Pair.of((Object)upgrade.getSide(), (Object)state.func_177229_b((IProperty)BlockConveyor.FACING))), (Object)side));
            if (upgradeQuads == null) {
                try {
                    final IModel model = ModelLoaderRegistry.getModel(upgrade.getFactory().getModel(upgrade.getSide(), (EnumFacing)state.func_177229_b((IProperty)BlockConveyor.FACING)));
                    upgradeQuads = model.bake(this.state, this.format, location -> Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString())).func_188616_a(state, side, rand);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                    continue;
                }
                ConveyorBlockModel.CACHE.put((Object)Pair.of((Object)Pair.of((Object)upgrade.getFactory().getRegistryName().toString(), (Object)Pair.of((Object)upgrade.getSide(), (Object)state.func_177229_b((IProperty)BlockConveyor.FACING))), (Object)side), (Object)upgradeQuads);
            }
            if (upgradeQuads.isEmpty()) {
                continue;
            }
            quads.addAll(upgradeQuads);
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return this.previousConveyor.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.previousConveyor.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.previousConveyor.func_188618_c();
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.previousConveyor.func_177554_e();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.previousConveyor.func_188617_f();
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)this.previousConveyor.handlePerspective(cameraTransformType);
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.previousConveyor.func_177552_f();
    }
    
    static {
        ConveyorBlockModel.CACHE = (Cache<Pair<Pair<String, Pair<EnumFacing, EnumFacing>>, EnumFacing>, List<BakedQuad>>)CacheBuilder.newBuilder().build();
    }
}
