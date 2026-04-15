// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.ndrei.teslacorelib.annotations.AutoRegisterRendererHandler;
import net.ndrei.teslacorelib.render.selfrendering.SelfRenderingBlocksRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.ndrei.teslacorelib.annotations.AutoRegisterRecipesHandler;
import net.minecraft.item.crafting.IRecipe;
import net.ndrei.teslacorelib.annotations.AutoRegisterItemHandler;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.ndrei.teslacorelib.annotations.AutoRegisterBlockHandler;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent$Register;
import net.ndrei.teslacorelib.annotations.AnnotationPostInitHandlerKt;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.ndrei.teslacorelib.annotations.AnnotationInitHandlerKt;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.ndrei.teslacorelib.annotations.AnnotationPreInitHandlerKt;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.ndrei.teslacorelib.annotations.InitializeDuringConstructionHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import kotlin.jvm.internal.Reflection;
import net.ndrei.teslacorelib.annotations.RegistryHandler;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import kotlin.Unit;
import net.ndrei.teslacorelib.annotations.IRegistryHandler;
import kotlin.jvm.functions.Function1;
import org.apache.logging.log4j.Logger;
import kotlin.text.StringsKt;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fml.relauncher.Side;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020!H\u0016J+\u0010\"\u001a\u00020\u00192!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00190$H\u0002J\u0016\u0010(\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020*0)H\u0007J\u0016\u0010+\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020,0)H\u0007J\u0010\u0010-\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020.H\u0007J\u0016\u0010/\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002000)H\u0007J\u0016\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u000204R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00065" }, d2 = { "Lnet/ndrei/teslacorelib/BaseProxy;", "", "side", "Lnet/minecraftforge/fml/relauncher/Side;", "(Lnet/minecraftforge/fml/relauncher/Side;)V", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "getAsm", "()Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "setAsm", "(Lnet/minecraftforge/fml/common/discovery/ASMDataTable;)V", "container", "Lnet/minecraftforge/fml/common/ModContainer;", "getContainer", "()Lnet/minecraftforge/fml/common/ModContainer;", "<set-?>", "Lnet/ndrei/teslacorelib/ProxyLoadLevel;", "loadLevel", "getLoadLevel", "()Lnet/ndrei/teslacorelib/ProxyLoadLevel;", "setLoadLevel", "(Lnet/ndrei/teslacorelib/ProxyLoadLevel;)V", "getSide", "()Lnet/minecraftforge/fml/relauncher/Side;", "construction", "", "ev", "Lnet/minecraftforge/fml/common/event/FMLConstructionEvent;", "init", "Lnet/minecraftforge/fml/common/event/FMLInitializationEvent;", "postInit", "Lnet/minecraftforge/fml/common/event/FMLPostInitializationEvent;", "preInit", "Lnet/minecraftforge/fml/common/event/FMLPreInitializationEvent;", "processRegistryHandlers", "handler", "Lkotlin/Function1;", "Lnet/ndrei/teslacorelib/annotations/IRegistryHandler;", "Lkotlin/ParameterName;", "name", "registerBlocks", "Lnet/minecraftforge/event/RegistryEvent$Register;", "Lnet/minecraft/block/Block;", "registerItems", "Lnet/minecraft/item/Item;", "registerModel", "Lnet/minecraftforge/client/event/ModelRegistryEvent;", "registerRecipes", "Lnet/minecraft/item/crafting/IRecipe;", "testLoadLevel", "level", "caller", "", "tesla-core-lib" })
public abstract class BaseProxy
{
    @NotNull
    protected ASMDataTable asm;
    @NotNull
    private ProxyLoadLevel loadLevel;
    @NotNull
    private final Side side;
    
    @NotNull
    protected final ASMDataTable getAsm() {
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        return asm;
    }
    
    protected final void setAsm(@NotNull final ASMDataTable <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.asm = <set-?>;
    }
    
    @NotNull
    protected final ProxyLoadLevel getLoadLevel() {
        return this.loadLevel;
    }
    
    private final void setLoadLevel(final ProxyLoadLevel <set-?>) {
        this.loadLevel = <set-?>;
    }
    
    private final ModContainer getContainer() {
        return Loader.instance().activeModContainer();
    }
    
    public final void testLoadLevel(@NotNull final ProxyLoadLevel level, @NotNull final String caller) {
        Intrinsics.checkParameterIsNotNull((Object)level, "level");
        Intrinsics.checkParameterIsNotNull((Object)caller, "caller");
        if (this.loadLevel.ordinal() < level.ordinal()) {
            TeslaCoreLib.INSTANCE.getLogger().error("********************************************************************************");
            TeslaCoreLib.INSTANCE.getLogger().error(StringsKt.padEnd("* You should not access '" + caller + "' before " + level.getInfo() + '.', 79, ' ') + "*");
            final Logger logger = TeslaCoreLib.INSTANCE.getLogger();
            final StringBuilder sb = new StringBuilder();
            final StringBuilder append = new StringBuilder().append("*     culprit mod: ");
            final ModContainer activeModContainer = Loader.instance().activeModContainer();
            String name;
            if (activeModContainer == null || (name = activeModContainer.getName()) == null) {
                name = "n/a";
            }
            logger.error(sb.append(StringsKt.padEnd(append.append(name).append('.').toString(), 79, ' ')).append("*").toString());
            TeslaCoreLib.INSTANCE.getLogger().error("********************************************************************************");
            final SecurityException ex = new SecurityException("Error accessing " + caller + " before " + level.getInfo());
            TeslaCoreLib.INSTANCE.getLogger().warn(ex.getMessage() + ':', (Throwable)ex);
        }
    }
    
    private final void processRegistryHandlers(final Function1<? super IRegistryHandler, Unit> handler) {
        final BaseProxy$processRegistryHandlers.BaseProxy$processRegistryHandlers$1 baseProxy$processRegistryHandlers$1 = new BaseProxy$processRegistryHandlers.BaseProxy$processRegistryHandlers$1((Function1)handler, (Function3)new BaseProxy$processRegistryHandlers.BaseProxy$processRegistryHandlers$2((Function1)handler), new KClass[] { Reflection.getOrCreateKotlinClass((Class)RegistryHandler.class) });
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        baseProxy$processRegistryHandlers$1.process(asm, this.getContainer());
    }
    
    public void construction(@NotNull final FMLConstructionEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.CONSTRUCTION;
        final ASMDataTable asmHarvestedData = ev.getASMHarvestedData();
        Intrinsics.checkExpressionValueIsNotNull((Object)asmHarvestedData, "ev.asmHarvestedData");
        this.asm = asmHarvestedData;
        MinecraftForge.EVENT_BUS.register((Object)this);
        final InitializeDuringConstructionHandler instance = InitializeDuringConstructionHandler.INSTANCE;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance.process(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$construction.BaseProxy$construction$1(this));
    }
    
    public void preInit(@NotNull final FMLPreInitializationEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.PRE_INIT;
        final ASMDataTable asmData = ev.getAsmData();
        Intrinsics.checkExpressionValueIsNotNull((Object)asmData, "ev.asmData");
        AnnotationPreInitHandlerKt.processPreInitAnnotations(asmData, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$preInit.BaseProxy$preInit$1(this));
    }
    
    public void init(@NotNull final FMLInitializationEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.INIT;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        AnnotationInitHandlerKt.processInitAnnotations(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$init.BaseProxy$init$1(this));
    }
    
    public void postInit(@NotNull final FMLPostInitializationEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.POST_INIT;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        AnnotationPostInitHandlerKt.processPostInitAnnotations(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$postInit.BaseProxy$postInit$1(this));
    }
    
    @SubscribeEvent
    public final void registerBlocks(@NotNull final RegistryEvent$Register<Block> ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.BLOCKS;
        final AutoRegisterBlockHandler instance = AutoRegisterBlockHandler.INSTANCE;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance.process(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$registerBlocks.BaseProxy$registerBlocks$1(this, (RegistryEvent$Register)ev));
    }
    
    @SubscribeEvent
    public final void registerItems(@NotNull final RegistryEvent$Register<Item> ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.ITEMS;
        final AutoRegisterItemHandler instance = AutoRegisterItemHandler.INSTANCE;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance.process(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$registerItems.BaseProxy$registerItems$1(this, (RegistryEvent$Register)ev));
    }
    
    @SubscribeEvent
    public final void registerRecipes(@NotNull final RegistryEvent$Register<IRecipe> ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        this.loadLevel = ProxyLoadLevel.RECIPES;
        final AutoRegisterRecipesHandler instance = AutoRegisterRecipesHandler.INSTANCE;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance.process(asm, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$registerRecipes.BaseProxy$registerRecipes$1(this, (RegistryEvent$Register)ev));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public final void registerModel(@NotNull final ModelRegistryEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        final SelfRenderingBlocksRegistry instance = SelfRenderingBlocksRegistry.INSTANCE;
        final ASMDataTable asm = this.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance.initialize(asm, this.getContainer());
        final AutoRegisterRendererHandler instance2 = AutoRegisterRendererHandler.INSTANCE;
        final ASMDataTable asm2 = this.asm;
        if (asm2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        instance2.process(asm2, this.getContainer());
        this.processRegistryHandlers((Function1<? super IRegistryHandler, Unit>)new BaseProxy$registerModel.BaseProxy$registerModel$1(this));
    }
    
    @NotNull
    public final Side getSide() {
        return this.side;
    }
    
    public BaseProxy(@NotNull final Side side) {
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        this.side = side;
        this.loadLevel = ProxyLoadLevel.INITIAL;
    }
}
