// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render.item;

import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.vec.Cuboid6;
import cofh.thermaldynamics.duct.attachments.cover.CoverRenderer;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemCover implements IItemRenderer
{
    public static final IItemRenderer INSTANCE;
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        boolean invalid = false;
        int meta = 0;
        Block block = Blocks.field_150350_a;
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("Meta", 1) || !nbt.func_150297_b("Block", 8)) {
            invalid = true;
        }
        else {
            meta = nbt.func_74771_c("Meta");
            block = Block.func_149684_b(nbt.func_74779_i("Block"));
            if (block == Blocks.field_150350_a || meta < 0 || meta >= 16 || !CoverHelper.isValid(block, meta)) {
                nbt.func_82580_o("Meta");
                nbt.func_82580_o("Block");
                if (nbt.func_82582_d()) {
                    stack.func_77982_d((NBTTagCompound)null);
                }
                invalid = true;
            }
        }
        if (invalid) {
            block = Blocks.field_180401_cv;
            meta = 0;
        }
        final EnumFacing side = EnumFacing.NORTH;
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_176599_b);
        final Cuboid6 bounds = Cover.bounds[side.ordinal()];
        CoverRenderer.renderItemCover(ccrs, side.ordinal(), block.func_176203_a(meta), bounds);
        ccrs.draw();
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    static {
        INSTANCE = (IItemRenderer)new RenderItemCover();
    }
}
