// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model.blocks;

import java.util.Collection;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class BakedWeaponTableModel implements IBakedModel
{
    public static final int FLUID_LEVELS = 5;
    public static final IBakedModel[] FLUID_MODELS;
    private final IBakedModel baseModel;
    
    public BakedWeaponTableModel(final IBakedModel baseModel) {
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
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        final int fluidLevel = (int)state.func_177229_b((IProperty)BlockWeaponTable.LAVA);
        quads.addAll(this.baseModel.func_188616_a(state, side, rand));
        if (fluidLevel > 0 && fluidLevel <= 5) {
            quads.addAll(BakedWeaponTableModel.FLUID_MODELS[fluidLevel - 1].func_188616_a(state, side, rand));
        }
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
        FLUID_MODELS = new IBakedModel[5];
    }
}
