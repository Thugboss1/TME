// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model.blocks;

import java.util.Collection;
import net.minecraftforge.common.property.IUnlistedProperty;
import de.teamlapen.vampirism.blocks.BlockAltarInspiration;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class BakedAltarInspirationModel implements IBakedModel
{
    public static final int FLUID_LEVELS = 10;
    public static final IBakedModel[] FLUID_MODELS;
    private final IBakedModel baseModel;
    private String fluidNameItem;
    private int fluidLevelItem;
    
    public BakedAltarInspirationModel(final IBakedModel baseModel) {
        this.baseModel = baseModel;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return null;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        try {
            final IExtendedBlockState extendedState = (IExtendedBlockState)state;
            final int fluidLevel = (int)extendedState.getValue((IUnlistedProperty)BlockAltarInspiration.FLUID_LEVEL);
            quads.addAll(this.baseModel.func_188616_a(state, side, rand));
            if (fluidLevel > 0 && fluidLevel <= 10) {
                quads.addAll(BakedAltarInspirationModel.FLUID_MODELS[fluidLevel - 1].func_188616_a(state, side, rand));
            }
        }
        catch (final NullPointerException ex) {}
        return quads;
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_188618_c() {
        return this.baseModel.func_188618_c();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    static {
        FLUID_MODELS = new IBakedModel[10];
    }
}
