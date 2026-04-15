// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import javax.vecmath.Vector3f;
import javax.vecmath.Matrix4f;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.storage.BlockDrive;
import appeng.block.storage.DriveSlotsState;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import appeng.block.storage.DriveSlotState;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class DriveBakedModel implements IBakedModel
{
    private final IBakedModel bakedBase;
    private final Map<DriveSlotState, IBakedModel> bakedCells;
    
    public DriveBakedModel(final IBakedModel bakedBase, final Map<DriveSlotState, IBakedModel> bakedCells) {
        this.bakedBase = bakedBase;
        this.bakedCells = bakedCells;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> result = new ArrayList<BakedQuad>();
        result.addAll(this.bakedBase.func_188616_a(state, side, rand));
        if (side == null && state instanceof IExtendedBlockState) {
            final IExtendedBlockState extState = (IExtendedBlockState)state;
            final DriveSlotsState slotsState = (DriveSlotsState)extState.getValue((IUnlistedProperty)BlockDrive.SLOTS_STATE);
            for (int row = 0; row < 5; ++row) {
                for (int col = 0; col < 2; ++col) {
                    final DriveSlotState slotState = slotsState.getState(row * 2 + col);
                    final IBakedModel bakedCell = this.bakedCells.get(slotState);
                    final Matrix4f transform = new Matrix4f();
                    transform.setIdentity();
                    final float xOffset = -col * 7 / 16.0f;
                    final float yOffset = -row * 3 / 16.0f;
                    transform.setTranslation(new Vector3f(xOffset, yOffset, 0.0f));
                    final MatrixVertexTransformer transformer = new MatrixVertexTransformer(transform);
                    for (final BakedQuad bakedQuad : bakedCell.func_188616_a(state, (EnumFacing)null, rand)) {
                        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(bakedQuad.getFormat());
                        transformer.setParent((IVertexConsumer)builder);
                        transformer.setVertexFormat(builder.getVertexFormat());
                        bakedQuad.pipe((IVertexConsumer)transformer);
                        result.add((BakedQuad)builder.build());
                    }
                }
            }
        }
        return result;
    }
    
    public boolean func_177555_b() {
        return this.bakedBase.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.bakedBase.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.bakedBase.func_177556_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.bakedBase.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.bakedBase.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.bakedBase.func_188617_f();
    }
}
