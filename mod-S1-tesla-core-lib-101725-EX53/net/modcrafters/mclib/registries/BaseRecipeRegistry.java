// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.registries;

import net.minecraftforge.fml.common.eventhandler.GenericEvent;
import net.minecraftforge.registries.RegistryManager;
import net.minecraftforge.registries.IForgeRegistryInternal;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry$ClearCallback;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry$AddCallback;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.event.RegistryEvent$NewRegistry;
import net.minecraftforge.common.MinecraftForge;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.IRegistryHandler;
import net.modcrafters.mclib.recipes.IMachineRecipe;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \"*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0006 !\"#$%B#\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020\u0019H\u0004R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry;", "T", "Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "Lnet/ndrei/teslacorelib/annotations/IRegistryHandler;", "Lnet/modcrafters/mclib/registries/IRecipeRegistry;", "modId", "", "registryName", "type", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V", "<set-?>", "", "isRegistrationCompleted", "()Z", "setRegistrationCompleted", "(Z)V", "registry", "Lnet/minecraftforge/registries/IForgeRegistryModifiable;", "getRegistry", "()Lnet/minecraftforge/registries/IForgeRegistryModifiable;", "Lnet/minecraft/util/ResourceLocation;", "getRegistryName", "()Lnet/minecraft/util/ResourceLocation;", "construct", "", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "registerRegistry", "ev", "Lnet/minecraftforge/event/RegistryEvent$NewRegistry;", "registrationCompleted", "AddCallback", "ClearCallback", "Companion", "DefaultRegistrationCompletedEvent", "EntryAddedEvent", "RegistryClearEvent", "tesla-core-lib" })
public abstract class BaseRecipeRegistry<T extends IMachineRecipe<T>> implements IRegistryHandler, IRecipeRegistry<T>
{
    @NotNull
    private final ResourceLocation registryName;
    private boolean isRegistrationCompleted;
    private final Class<T> type;
    public static final int MAX_RECIPE_ID = 67108863;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    @Override
    public void construct(@NotNull final ASMDataTable asm) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        IRegistryHandler.DefaultImpls.construct(this, asm);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public final void registerRegistry(@NotNull final RegistryEvent$NewRegistry ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        new RegistryBuilder().setName(this.getRegistryName()).setMaxID(67108863).setType((Class)this.type).add((IForgeRegistry$AddCallback)new AddCallback((Class<IForgeRegistryEntry>)this.type)).add((IForgeRegistry$ClearCallback)new ClearCallback((Class<IForgeRegistryEntry>)this.type)).disableSaving().allowModification().create();
    }
    
    @Override
    public final boolean isRegistrationCompleted() {
        return this.isRegistrationCompleted;
    }
    
    private final void setRegistrationCompleted(final boolean <set-?>) {
        this.isRegistrationCompleted = <set-?>;
    }
    
    protected final void registrationCompleted() {
        MinecraftForge.EVENT_BUS.post((Event)new DefaultRegistrationCompletedEvent((Class<IMachineRecipe>)this.type, (IRecipeRegistry<IMachineRecipe>)this));
        this.isRegistrationCompleted = true;
    }
    
    @Nullable
    @Override
    public IForgeRegistryModifiable<T> getRegistry() {
        IForgeRegistry registry;
        if (!((registry = GameRegistry.findRegistry((Class)this.type)) instanceof IForgeRegistryModifiable)) {
            registry = null;
        }
        return (IForgeRegistryModifiable<T>)registry;
    }
    
    public BaseRecipeRegistry(@NotNull final String modId, @NotNull final String registryName, @NotNull final Class<T> type) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)type, "type");
        this.type = type;
        this.registryName = new ResourceLocation(modId, registryName);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Override
    public void preInit(@NotNull final ASMDataTable asm) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        IRegistryHandler.DefaultImpls.preInit(this, asm);
    }
    
    @Override
    public void init(@NotNull final ASMDataTable asm) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        IRegistryHandler.DefaultImpls.init(this, asm);
    }
    
    @Override
    public void postInit(@NotNull final ASMDataTable asm) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        IRegistryHandler.DefaultImpls.postInit(this, asm);
    }
    
    @Override
    public void registerItems(@NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<Item> registry) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        IRegistryHandler.DefaultImpls.registerItems(this, asm, registry);
    }
    
    @Override
    public void registerBlocks(@NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<Block> registry) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        IRegistryHandler.DefaultImpls.registerBlocks(this, asm, registry);
    }
    
    @Override
    public void registerRecipes(@NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<IRecipe> registry) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        IRegistryHandler.DefaultImpls.registerRecipes(this, asm, registry);
    }
    
    @Override
    public void registerRenderers(@NotNull final ASMDataTable asm) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        IRegistryHandler.DefaultImpls.registerRenderers(this, asm);
    }
    
    @NotNull
    @Override
    public IRecipeRegistry<T> addRecipe(@NotNull final T recipe, final boolean suffixDuplicates) {
        Intrinsics.checkParameterIsNotNull((Object)recipe, "recipe");
        return IRecipeRegistry.DefaultImpls.addRecipe(this, recipe, suffixDuplicates);
    }
    
    @Override
    public boolean hasRecipe(@NotNull final Function1<? super T, Boolean> filter) {
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        return IRecipeRegistry.DefaultImpls.hasRecipe((IRecipeRegistry<IMachineRecipe>)this, (kotlin.jvm.functions.Function1<? super IMachineRecipe, Boolean>)filter);
    }
    
    @NotNull
    @Override
    public List<T> findRecipes(@NotNull final Function1<? super T, Boolean> filter) {
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        return IRecipeRegistry.DefaultImpls.findRecipes((IRecipeRegistry<T>)this, filter);
    }
    
    @Nullable
    @Override
    public T findRecipe(@NotNull final Function1<? super T, Boolean> filter) {
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        return IRecipeRegistry.DefaultImpls.findRecipe((IRecipeRegistry<T>)this, filter);
    }
    
    @Nullable
    @Override
    public T getRecipe(@NotNull final ResourceLocation name) {
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        return IRecipeRegistry.DefaultImpls.getRecipe((IRecipeRegistry<T>)this, name);
    }
    
    @NotNull
    @Override
    public List<T> getAllRecipes() {
        return IRecipeRegistry.DefaultImpls.getAllRecipes((IRecipeRegistry<T>)this);
    }
    
    @Override
    public void removeRecipe(@NotNull final ResourceLocation registration) {
        Intrinsics.checkParameterIsNotNull((Object)registration, "registration");
        IRecipeRegistry.DefaultImpls.removeRecipe((IRecipeRegistry<IMachineRecipe>)this, registration);
    }
    
    @Override
    public void removeRecipeByPrimaryOutput(@NotNull final IMachineIngredient primaryOutput) {
        Intrinsics.checkParameterIsNotNull((Object)primaryOutput, "primaryOutput");
        IRecipeRegistry.DefaultImpls.removeRecipeByPrimaryOutput((IRecipeRegistry<IMachineRecipe>)this, primaryOutput);
    }
    
    @Override
    public void removeRecipeByOutput(@NotNull final IMachineIngredient output) {
        Intrinsics.checkParameterIsNotNull((Object)output, "output");
        IRecipeRegistry.DefaultImpls.removeRecipeByOutput((IRecipeRegistry<IMachineRecipe>)this, output);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006JA\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00012\b\u0010\u0010\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$AddCallback;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "Lnet/minecraftforge/registries/IForgeRegistry$AddCallback;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "onAdd", "", "owner", "Lnet/minecraftforge/registries/IForgeRegistryInternal;", "stage", "Lnet/minecraftforge/registries/RegistryManager;", "id", "", "obj", "oldObj", "(Lnet/minecraftforge/registries/IForgeRegistryInternal;Lnet/minecraftforge/registries/RegistryManager;ILnet/minecraftforge/registries/IForgeRegistryEntry;Lnet/minecraftforge/registries/IForgeRegistryEntry;)V", "tesla-core-lib" })
    public static final class AddCallback<T extends IForgeRegistryEntry<T>> implements IForgeRegistry$AddCallback<T>
    {
        private final Class<T> type;
        
        public void onAdd(@Nullable final IForgeRegistryInternal<T> owner, @Nullable final RegistryManager stage, final int id, @NotNull final T obj, @Nullable final T oldObj) {
            Intrinsics.checkParameterIsNotNull((Object)obj, "obj");
            MinecraftForge.EVENT_BUS.post((Event)new EntryAddedEvent((Class<IForgeRegistryEntry>)this.type, obj));
        }
        
        public AddCallback(@NotNull final Class<T> type) {
            Intrinsics.checkParameterIsNotNull((Object)type, "type");
            this.type = type;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$ClearCallback;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "Lnet/minecraftforge/registries/IForgeRegistry$ClearCallback;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "onClear", "", "owner", "Lnet/minecraftforge/registries/IForgeRegistryInternal;", "stage", "Lnet/minecraftforge/registries/RegistryManager;", "tesla-core-lib" })
    public static final class ClearCallback<T extends IForgeRegistryEntry<T>> implements IForgeRegistry$ClearCallback<T>
    {
        private final Class<T> type;
        
        public void onClear(@Nullable final IForgeRegistryInternal<T> owner, @Nullable final RegistryManager stage) {
            if (owner != null) {
                MinecraftForge.EVENT_BUS.post((Event)new RegistryClearEvent((Class<IForgeRegistryEntry>)this.type, (net.minecraftforge.registries.IForgeRegistry<IForgeRegistryEntry>)owner));
            }
        }
        
        public ClearCallback(@NotNull final Class<T> type) {
            Intrinsics.checkParameterIsNotNull((Object)type, "type");
            this.type = type;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001d\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0006\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$EntryAddedEvent;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "Lnet/minecraftforge/fml/common/eventhandler/GenericEvent;", "type", "Ljava/lang/Class;", "entry", "(Ljava/lang/Class;Lnet/minecraftforge/registries/IForgeRegistryEntry;)V", "getEntry", "()Lnet/minecraftforge/registries/IForgeRegistryEntry;", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "tesla-core-lib" })
    public static final class EntryAddedEvent<T extends IForgeRegistryEntry<T>> extends GenericEvent<T>
    {
        @NotNull
        private final T entry;
        
        @NotNull
        public final T getEntry() {
            return this.entry;
        }
        
        public EntryAddedEvent(@NotNull final Class<T> type, @NotNull final T entry) {
            Intrinsics.checkParameterIsNotNull((Object)type, "type");
            Intrinsics.checkParameterIsNotNull((Object)entry, "entry");
            super((Class)type);
            this.entry = entry;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$RegistryClearEvent;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "Lnet/minecraftforge/fml/common/eventhandler/GenericEvent;", "type", "Ljava/lang/Class;", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "(Ljava/lang/Class;Lnet/minecraftforge/registries/IForgeRegistry;)V", "getRegistry", "()Lnet/minecraftforge/registries/IForgeRegistry;", "tesla-core-lib" })
    public static final class RegistryClearEvent<T extends IForgeRegistryEntry<T>> extends GenericEvent<T>
    {
        @NotNull
        private final IForgeRegistry<T> registry;
        
        @NotNull
        public final IForgeRegistry<T> getRegistry() {
            return this.registry;
        }
        
        public RegistryClearEvent(@NotNull final Class<T> type, @NotNull final IForgeRegistry<T> registry) {
            Intrinsics.checkParameterIsNotNull((Object)type, "type");
            Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
            super((Class)type);
            this.registry = registry;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$DefaultRegistrationCompletedEvent;", "T", "Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "Lnet/minecraftforge/fml/common/eventhandler/GenericEvent;", "type", "Ljava/lang/Class;", "registry", "Lnet/modcrafters/mclib/registries/IRecipeRegistry;", "(Ljava/lang/Class;Lnet/modcrafters/mclib/registries/IRecipeRegistry;)V", "getRegistry", "()Lnet/modcrafters/mclib/registries/IRecipeRegistry;", "tesla-core-lib" })
    public static final class DefaultRegistrationCompletedEvent<T extends IMachineRecipe<T>> extends GenericEvent<T>
    {
        @NotNull
        private final IRecipeRegistry<T> registry;
        
        @NotNull
        public final IRecipeRegistry<T> getRegistry() {
            return this.registry;
        }
        
        public DefaultRegistrationCompletedEvent(@NotNull final Class<T> type, @NotNull final IRecipeRegistry<T> registry) {
            Intrinsics.checkParameterIsNotNull((Object)type, "type");
            Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
            super((Class)type);
            this.registry = registry;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lnet/modcrafters/mclib/registries/BaseRecipeRegistry$Companion;", "", "()V", "MAX_RECIPE_ID", "", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
