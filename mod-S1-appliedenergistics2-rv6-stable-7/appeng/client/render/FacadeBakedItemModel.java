// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import appeng.client.render.cablebus.FacadeBuilder;
import net.minecraft.item.ItemStack;

public class FacadeBakedItemModel extends DelegateBakedModel
{
    private final ItemStack textureStack;
    private final FacadeBuilder facadeBuilder;
    private List<BakedQuad> quads;
    
    protected FacadeBakedItemModel(final IBakedModel base, final ItemStack textureStack, final FacadeBuilder facadeBuilder) {
        super(base);
        this.quads = null;
        this.textureStack = textureStack;
        this.facadeBuilder = facadeBuilder;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side != null) {
            return Collections.emptyList();
        }
        if (this.quads == null) {
            (this.quads = new ArrayList<BakedQuad>()).addAll(this.facadeBuilder.buildFacadeItemQuads(this.textureStack, EnumFacing.NORTH));
            this.quads.addAll(this.getBaseModel().func_188616_a(state, side, rand));
            this.quads = Collections.unmodifiableList((List<? extends BakedQuad>)this.quads);
        }
        return this.quads;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
