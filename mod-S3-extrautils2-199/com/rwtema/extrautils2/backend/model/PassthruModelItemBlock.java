// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.item.Item;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.rwtema.extrautils2.backend.XUItemBlock;

public class PassthruModelItemBlock extends NullModel
{
    private final XUItemBlock item;
    MutableModel result;
    protected ItemOverrideList overrideList;
    
    public PassthruModelItemBlock(final XUItemBlock item) {
        this.overrideList = new ItemOverrideList((List)ImmutableList.of()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nonnull final World world, @Nonnull final EntityLivingBase entity) {
                try {
                    (PassthruModelItemBlock.this.result = PassthruModelItemBlock.this.item.field_150939_a.recreateNewInstance(PassthruModelItemBlock.this.result)).clear();
                    PassthruModelItemBlock.this.item.field_150939_a.addInventoryQuads(PassthruModelItemBlock.this.result, stack);
                }
                catch (final Throwable throwable) {
                    final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Getting model for itemstack");
                    final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Item being processed");
                    crashreportcategory.func_71507_a("Item ID", (Object)Item.func_150891_b(stack.func_77973_b()));
                    crashreportcategory.func_71507_a("Item data", (Object)stack.func_77960_j());
                    crashreportcategory.func_189529_a("Item name", stack::func_82833_r);
                    throw new ReportedException(crashreport);
                }
                return (IBakedModel)PassthruModelItemBlock.this.result;
            }
        };
        this.item = item;
        this.result = item.field_150939_a.createInventoryMutableModel();
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.result.func_188616_a(state, side, rand);
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    @Nonnull
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.item.field_150939_a.getInventoryModel(null).getTex();
    }
}
