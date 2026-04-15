// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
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
import net.minecraftforge.registries.IForgeRegistryEntry;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.Metadata;
import net.ndrei.teslacorelib.render.ISelfRegisteringRenderer;
import net.minecraft.item.Item;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0018H\u0016J+\u0010\u0019\u001a\u00020\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u001d0\u001aH\u0007J\b\u0010\u001e\u001a\u00020\u0016H\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b8TX\u0095\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118TX\u0095\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f" }, d2 = { "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "Lnet/minecraft/item/Item;", "Lnet/ndrei/teslacorelib/items/ISelfRegisteringItem;", "Lnet/ndrei/teslacorelib/render/ISelfRegisteringRenderer;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;)V", "recipe", "Lnet/minecraft/item/crafting/IRecipe;", "recipe$annotations", "()V", "getRecipe", "()Lnet/minecraft/item/crafting/IRecipe;", "recipes", "", "recipes$annotations", "getRecipes", "()Ljava/util/List;", "registerItem", "", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "registerRecipe", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lnet/minecraft/util/ResourceLocation;", "registerRenderer", "tesla-core-lib" })
public abstract class RegisteredItem extends Item implements ISelfRegisteringItem, ISelfRegisteringRenderer
{
    public void registerItem(@NotNull final IForgeRegistry<Item> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        registry.register((IForgeRegistryEntry)this);
    }
    
    @Deprecated(message = "One should really use JSON resources for recipes.", replaceWith = @ReplaceWith(imports = {}, expression = "A JSON File!"), level = DeprecationLevel.WARNING)
    @java.lang.Deprecated
    public final void registerRecipe(@NotNull final Function1<? super IRecipe, ? extends ResourceLocation> registry) {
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
        final Item item = this;
        final int n = 0;
        final ResourceLocation registryName = this.getRegistryName();
        if (registryName == null) {
            Intrinsics.throwNpe();
        }
        ModelLoader.setCustomModelResourceLocation(item, n, new ModelResourceLocation(registryName, "inventory"));
    }
    
    public RegisteredItem(@NotNull final String modId, @Nullable final CreativeTabs tab, @NotNull final String registryName) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        this.setRegistryName(modId, registryName);
        this.func_77655_b(modId + '.' + registryName);
        if (tab != null) {
            this.func_77637_a(tab);
        }
    }
}
