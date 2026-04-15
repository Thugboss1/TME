// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemDraconiumChest;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileDraconiumChest;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumBlockRenderType;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class DraconiumChest extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    protected static final AxisAlignedBB AABB;
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileDraconiumChest();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)DraconicEvolution.instance, 11, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public static boolean isStackValid(final ItemStack stack) {
        if (stack.func_77973_b() == Item.func_150898_a((Block)DEFeatures.draconiumChest)) {
            return false;
        }
        if (!stack.func_190926_b()) {
            final String name = stack.func_77977_a().toLowerCase(Locale.ENGLISH);
            if (name.contains("pouch") || name.contains("bag") || name.contains("strongbox") || name.contains("shulker_box")) {
                return false;
            }
        }
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return DraconiumChest.AABB;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(worldIn, pos, state);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final EnumFacing enumfacing = EnumFacing.func_176731_b(MathHelper.func_76128_c(placer.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3).func_176734_d();
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileDraconiumChest) {
            ((TileDraconiumChest)tile).facing.value = (Enum)enumfacing;
        }
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileDraconiumChest) {
            ((TileDraconiumChest)tile).facing.value = (Enum)((EnumFacing)((TileDraconiumChest)tile).facing.value).func_176746_e();
            ((TileDraconiumChest)tile).ioCacheValid = false;
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDraconiumChest.class, (TileEntitySpecialRenderer)new RenderTileDraconiumChest());
        final ModelResourceLocation modelLocation = new ModelResourceLocation(DraconicEvolution.MOD_PREFIX + feature.getName() + "#normal");
        ModelLoader.registerItemVariants(Item.func_150898_a((Block)this), new ResourceLocation[] { (ResourceLocation)modelLocation });
        final IBakedModel bakedModel = (IBakedModel)new RenderItemDraconiumChest();
        ModelRegistryHelper.register(modelLocation, bakedModel);
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a((Block)this), stack -> modelLocation);
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public boolean overrideShareTag() {
        return true;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("ChestColour", ItemNBTHelper.getInteger(stack, "ChestColour", 6553750));
        return compound;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    }
}
