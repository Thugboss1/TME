// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraftforge.common.capabilities.Capability;
import net.ndrei.teslacorelib.capabilities.TeslaCoreCapabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import kotlin.collections.CollectionsKt;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import kotlin.jvm.functions.Function1;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.Metadata;
import net.ndrei.teslacorelib.render.ISelfRegisteringRenderer;
import net.minecraft.block.Block;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0016J\\\u0010#\u001a\u00020$2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0016J:\u0010/\u001a\u00020\u00182\b\u00100\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0016\u00105\u001a\u00020\u00182\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000107H\u0016J\u0016\u00108\u001a\u00020\u00182\f\u00106\u001a\b\u0012\u0004\u0012\u00020907H\u0016J\b\u0010:\u001a\u00020\u0018H\u0015J+\u0010;\u001a\u00020\u00182!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020?0<H\u0017J\b\u0010@\u001a\u00020\u0018H\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\r8TX\u0095\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00138TX\u0095\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006A" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/RegisteredBlock;", "Lnet/minecraft/block/Block;", "Lnet/ndrei/teslacorelib/blocks/ISelfRegisteringBlock;", "Lnet/ndrei/teslacorelib/render/ISelfRegisteringRenderer;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "material", "Lnet/minecraft/block/material/Material;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;Lnet/minecraft/block/material/Material;)V", "recipe", "Lnet/minecraft/item/crafting/IRecipe;", "recipe$annotations", "()V", "getRecipe", "()Lnet/minecraft/item/crafting/IRecipe;", "recipes", "", "recipes$annotations", "getRecipes", "()Ljava/util/List;", "breakBlock", "", "worldIn", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "state", "Lnet/minecraft/block/state/IBlockState;", "createNewTileEntity", "Lnet/minecraft/tileentity/TileEntity;", "meta", "", "onBlockActivated", "", "playerIn", "Lnet/minecraft/entity/player/EntityPlayer;", "hand", "Lnet/minecraft/util/EnumHand;", "facing", "Lnet/minecraft/util/EnumFacing;", "hitX", "", "hitY", "hitZ", "onBlockPlacedBy", "world", "placer", "Lnet/minecraft/entity/EntityLivingBase;", "stack", "Lnet/minecraft/item/ItemStack;", "registerBlock", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "registerItem", "Lnet/minecraft/item/Item;", "registerItemBlockRenderer", "registerRecipe", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lnet/minecraft/util/ResourceLocation;", "registerRenderer", "tesla-core-lib" })
public abstract class RegisteredBlock extends Block implements ISelfRegisteringBlock, ISelfRegisteringRenderer
{
    public void registerBlock(@NotNull final IForgeRegistry<Block> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        registry.register((IForgeRegistryEntry)this);
    }
    
    public void registerItem(@NotNull final IForgeRegistry<Item> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        final ItemBlock item = new ItemBlock((Block)this);
        item.setRegistryName(this.getRegistryName());
        registry.register((IForgeRegistryEntry)item);
    }
    
    @Deprecated(message = "One should really use JSON resources for recipes.", replaceWith = @ReplaceWith(imports = {}, expression = "A JSON File!"), level = DeprecationLevel.WARNING)
    @java.lang.Deprecated
    public void registerRecipe(@NotNull final Function1<? super IRecipe, ? extends ResourceLocation> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        final Iterable $receiver$iv = this.getRecipes();
        for (final Object element$iv : $receiver$iv) {
            final IRecipe it = (IRecipe)element$iv;
            registry.invoke((Object)it);
        }
    }
    
    @Nullable
    @java.lang.Deprecated
    protected IRecipe getRecipe() {
        return null;
    }
    
    @NotNull
    @java.lang.Deprecated
    protected List<IRecipe> getRecipes() {
        final IRecipe recipe = this.getRecipe();
        return (recipe != null) ? CollectionsKt.listOf((Object)recipe) : CollectionsKt.emptyList();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer() {
        this.registerItemBlockRenderer();
    }
    
    @SideOnly(Side.CLIENT)
    protected void registerItemBlockRenderer() {
        final Item func_150898_a = Item.func_150898_a((Block)this);
        final int n = 0;
        final ResourceLocation registryName = this.getRegistryName();
        if (registryName == null) {
            Intrinsics.throwNpe();
        }
        ModelLoader.setCustomModelResourceLocation(func_150898_a, n, new ModelResourceLocation(registryName, "inventory"));
    }
    
    @Nullable
    public TileEntity createNewTileEntity(@NotNull final World worldIn, final int meta) {
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        return null;
    }
    
    public boolean func_180639_a(@Nullable final World worldIn, @Nullable final BlockPos pos, @Nullable final IBlockState state, @Nullable final EntityPlayer playerIn, @Nullable final EnumHand hand, @Nullable final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn != null && !worldIn.field_72995_K && pos != null && playerIn != null && hand != null && facing != null) {
            TileEntity func_175625_s;
            if (!((func_175625_s = worldIn.func_175625_s(pos)) instanceof SidedTileEntity)) {
                func_175625_s = null;
            }
            final SidedTileEntity te = (SidedTileEntity)func_175625_s;
            final ItemStack func_184586_b;
            final ItemStack bucket = func_184586_b = playerIn.func_184586_b(hand);
            Intrinsics.checkExpressionValueIsNotNull((Object)func_184586_b, "bucket");
            if (!func_184586_b.func_190926_b() && bucket.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) && te != null && te.handleBucket(playerIn, hand)) {
                return true;
            }
        }
        if (super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ)) {
            return true;
        }
        if (worldIn != null && pos != null && !worldIn.field_72995_K) {
            final TileEntity te2 = worldIn.func_175625_s(pos);
            if (te2 != null && te2.hasCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_GUI_CONTAINER(), (EnumFacing)null)) {
                if (playerIn == null) {
                    Intrinsics.throwNpe();
                }
                playerIn.openGui((Object)TeslaCoreLib.INSTANCE, 42, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        return true;
    }
    
    public void func_180633_a(@Nullable final World world, @Nullable final BlockPos pos, @Nullable final IBlockState state, @Nullable final EntityLivingBase placer, @Nullable final ItemStack stack) {
        if (stack != null && !stack.func_190926_b() && stack.func_77942_o() && this instanceof ITileEntityProvider && world != null) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt != null && nbt.func_150297_b("tileentity", 10)) {
                final NBTTagCompound teNBT = nbt.func_74775_l("tileentity");
                final int teMeta = nbt.func_150297_b("te_blockstate_meta", 3) ? nbt.func_74762_e("te_blockstate_meta") : 0;
                try {
                    final TileEntity te = this.createNewTileEntity(world, teMeta);
                    if (te != null) {
                        te.deserializeNBT(teNBT);
                        world.func_175690_a(pos, te);
                    }
                }
                catch (final Throwable t) {
                    TeslaCoreLib.INSTANCE.getLogger().error((Object)t);
                }
            }
        }
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public void func_180663_b(@NotNull final World worldIn, @NotNull final BlockPos pos, @NotNull final IBlockState state) {
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        TileEntity func_175625_s;
        if (!((func_175625_s = worldIn.func_175625_s(pos)) instanceof SidedTileEntity)) {
            func_175625_s = null;
        }
        final SidedTileEntity sidedTileEntity = (SidedTileEntity)func_175625_s;
        if (sidedTileEntity != null) {
            sidedTileEntity.onBlockBroken();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public RegisteredBlock(@NotNull final String modId, @Nullable final CreativeTabs tab, @NotNull final String registryName, @NotNull final Material material) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        super(material);
        this.setRegistryName(modId, registryName);
        this.func_149663_c(modId + '.' + registryName);
        if (tab != null) {
            this.func_149647_a(tab);
        }
    }
}
