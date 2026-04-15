// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.renderers.block;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableList;
import thaumcraft.codechicken.lib.vec.Vector3;
import java.util.Collections;
import java.util.Random;
import java.util.Arrays;
import net.minecraftforge.common.property.IUnlistedProperty;
import thaumcraft.common.blocks.world.ore.BlockCrystal;
import java.util.ArrayList;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.io.IOException;
import thaumcraft.client.lib.obj.MeshPart;
import thaumcraft.client.lib.obj.MeshLoader;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import thaumcraft.client.lib.obj.MeshModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CrystalModel implements IBakedModel
{
    ResourceLocation model;
    MeshModel sourceMesh;
    TextureAtlasSprite tex;
    
    public CrystalModel(final TextureAtlasSprite tex2) {
        this.model = new ResourceLocation("thaumcraft", "models/obj/crystal.obj");
        this.tex = tex2;
        try {
            this.sourceMesh = new MeshLoader().loadFromResource(this.model);
            for (final MeshPart mp : this.sourceMesh.parts) {
                mp.tintIndex = 0;
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side == null && state instanceof IExtendedBlockState) {
            final List<BakedQuad> ret = new ArrayList<BakedQuad>();
            final IExtendedBlockState es = (IExtendedBlockState)state;
            final int m = ((BlockCrystal)state.func_177230_c()).getGrowth(state) + 1;
            final MeshModel mm = this.sourceMesh.clone();
            try {
                if (es != null) {
                    if (!(boolean)es.getValue((IUnlistedProperty)BlockCrystal.UP) || !(boolean)es.getValue((IUnlistedProperty)BlockCrystal.DOWN) || !(boolean)es.getValue((IUnlistedProperty)BlockCrystal.EAST) || !(boolean)es.getValue((IUnlistedProperty)BlockCrystal.WEST) || !(boolean)es.getValue((IUnlistedProperty)BlockCrystal.NORTH) || !(boolean)es.getValue((IUnlistedProperty)BlockCrystal.SOUTH)) {
                        if (es.getValue((IUnlistedProperty)BlockCrystal.UP)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            final MeshModel mod = mm.clone();
                            mod.rotate(Math.toRadians(180.0), new Vector3(1.0, 0.0, 0.0), new Vector3(0.0, 1.0, 1.0));
                            for (final BakedQuad quad : mod.bakeModel(this.func_177554_e())) {
                                ret.add(quad);
                            }
                        }
                        if (es.getValue((IUnlistedProperty)BlockCrystal.DOWN)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand + 5L));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            for (final BakedQuad quad2 : mm.bakeModel(this.func_177554_e())) {
                                ret.add(quad2);
                            }
                        }
                        if (es.getValue((IUnlistedProperty)BlockCrystal.EAST)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand + 10L));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            final MeshModel mod = mm.clone();
                            mod.rotate(Math.toRadians(90.0), new Vector3(1.0, 0.0, 0.0), new Vector3(0.0, 0.0, 0.0));
                            mod.rotate(Math.toRadians(270.0), new Vector3(0.0, 1.0, 0.0), new Vector3(1.0, 1.0, 0.0));
                            for (final BakedQuad quad : mod.bakeModel(this.func_177554_e())) {
                                ret.add(quad);
                            }
                        }
                        if (es.getValue((IUnlistedProperty)BlockCrystal.WEST)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand + 15L));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            final MeshModel mod = mm.clone();
                            mod.rotate(Math.toRadians(90.0), new Vector3(1.0, 0.0, 0.0), new Vector3(0.0, 0.0, 0.0));
                            mod.rotate(Math.toRadians(90.0), new Vector3(0.0, 1.0, 0.0), new Vector3(0.0, 1.0, 1.0));
                            for (final BakedQuad quad : mod.bakeModel(this.func_177554_e())) {
                                ret.add(quad);
                            }
                        }
                        if (es.getValue((IUnlistedProperty)BlockCrystal.NORTH)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand + 20L));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            final MeshModel mod = mm.clone();
                            mod.rotate(Math.toRadians(90.0), new Vector3(1.0, 0.0, 0.0), new Vector3(0.0, 1.0, 0.0));
                            for (final BakedQuad quad : mod.bakeModel(this.func_177554_e())) {
                                ret.add(quad);
                            }
                        }
                        if (es.getValue((IUnlistedProperty)BlockCrystal.SOUTH)) {
                            final List<Integer> c = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
                            Collections.shuffle(c, new Random(rand + 25L));
                            mm.parts.clear();
                            for (int a = 0; a < m; ++a) {
                                mm.parts.add(this.sourceMesh.parts.get(c.get(a)));
                            }
                            final MeshModel mod = mm.clone();
                            mod.rotate(Math.toRadians(90.0), new Vector3(1.0, 0.0, 0.0), new Vector3(0.0, 0.0, 0.0));
                            mod.rotate(Math.toRadians(180.0), new Vector3(0.0, 1.0, 0.0), new Vector3(1.0, 1.0, 1.0));
                            for (final BakedQuad quad : mod.bakeModel(this.func_177554_e())) {
                                ret.add(quad);
                            }
                        }
                    }
                }
            }
            catch (final Exception ex) {}
            return ret;
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.tex;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
