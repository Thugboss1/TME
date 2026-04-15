// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.backend.IXUItem;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Iterator;
import net.minecraft.block.SoundType;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.BoxModel;
import java.util.EnumMap;
import com.rwtema.extrautils2.backend.XUItem;

public class ItemGrocket extends XUItem
{
    public static ItemGrocket instance;
    private EnumMap<GrocketType, BoxModel> models;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite sprite;
    
    public ItemGrocket() {
        this.func_77627_a(true);
        ItemGrocket.instance = this;
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        for (int i = 0; i < GrocketType.values().length; ++i) {
            subItems.add(new ItemStack(itemIn, 1, i));
        }
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUseBase(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (StackHelper.isNull(stack) || StackHelper.isEmpty(stack)) {
            return EnumActionResult.FAIL;
        }
        if (!playerIn.func_175151_a(pos, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final GrocketType type = this.getGrocketType(stack);
        final RayTraceResult rayTrace = PlayerHelper.rayTrace(playerIn);
        if (rayTrace != null && TransferHelper.getPipe((IBlockAccess)worldIn, rayTrace.func_178782_a()) != null) {
            final int subHit = rayTrace.subHit;
            if (subHit >= 0 && subHit < 6) {
                facing = EnumFacing.values()[subHit];
            }
        }
        if (BlockTransferHolder.placeGrocket(playerIn, worldIn, pos, type.create(), facing) || BlockTransferHolder.placeGrocket(playerIn, worldIn, pos.func_177972_a(facing), type.create(), facing.func_176734_d())) {
            final SoundType soundtype = Blocks.field_150348_b.func_185467_w();
            worldIn.func_184133_a(playerIn, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
            StackHelper.decrease(stack);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        this.sprite = null;
        final GrocketType[] values = GrocketType.values();
        this.models = new EnumMap<GrocketType, BoxModel>(GrocketType.class);
        for (final GrocketType type : values) {
            final BoxModel baseModel = type.createBaseModel();
            baseModel.moveToCenterForInventoryRendering();
            baseModel.registerTextures();
            this.models.put(type, baseModel);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseTexture() {
        if (this.sprite == null) {
            for (final BoxModel boxes : this.models.values()) {
                this.sprite = boxes.getTex();
                if (this.sprite != null) {
                    return this.sprite;
                }
            }
        }
        return this.sprite;
    }
    
    public GrocketType getGrocketType(final ItemStack stack) {
        final GrocketType[] values = GrocketType.values();
        int i = stack.func_77952_i();
        if (i < 0 || i >= values.length) {
            i = 0;
        }
        return values[i];
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this, Transforms.blockTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        final GrocketType type = this.getGrocketType(stack);
        final BoxModel m = this.models.get(type);
        model.clear();
        model.isGui3D = true;
        model.tex = m.getTex();
        model.addBoxModel(m);
    }
    
    @Override
    public int getMaxMetadata() {
        return GrocketType.values().length;
    }
    
    @Override
    public boolean allowOverride() {
        return true;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + stack.func_77952_i();
    }
}
