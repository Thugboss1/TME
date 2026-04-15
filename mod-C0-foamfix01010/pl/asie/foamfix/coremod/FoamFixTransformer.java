// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import pl.asie.foamfix.coremod.patches.WorldServerRemovalPatch;
import pl.asie.foamfix.coremod.patches.ReturnIfBooleanTruePatch;
import pl.asie.foamfix.coremod.patches.EntityDataManagerPatch;
import pl.asie.foamfix.coremod.patches.FastAirLookupPatch;
import pl.asie.patchy.TransformerFunction;
import pl.asie.patchy.helpers.ConstructorReplacingTransformer;
import pl.asie.foamfix.coremod.patches.BlockPosPatch;
import pl.asie.foamfix.shared.FoamFixShared;
import pl.asie.patchy.handlers.TransformerHandlerClassVisitor;
import pl.asie.patchy.handlers.TransformerHandlerClassNode;
import pl.asie.patchy.TransformerHandler;
import pl.asie.patchy.handlers.TransformerHandlerByteArray;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.ClassReader;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import org.objectweb.asm.tree.ClassNode;
import java.io.IOException;
import net.minecraft.launchwrapper.LaunchClassLoader;
import pl.asie.patchy.Patchy;
import net.minecraft.launchwrapper.IClassTransformer;

public class FoamFixTransformer implements IClassTransformer
{
    private static final Patchy patchy;
    
    private static byte[] getClassBytes(final String className) throws IOException {
        final ClassLoader loader = FoamFixTransformer.class.getClassLoader();
        if (loader instanceof LaunchClassLoader) {
            return ((LaunchClassLoader)FoamFixTransformer.class.getClassLoader()).getClassBytes(className);
        }
        throw new RuntimeException("Incompatible class loader for FoamFixTransformer.getClassBytes: " + loader.getClass().getName());
    }
    
    public static ClassNode spliceClasses(final ClassNode data, final String className, final boolean addMethods, final String... methods) {
        try {
            final byte[] dataSplice = getClassBytes(className);
            return spliceClasses(data, dataSplice, className, addMethods, methods);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ClassNode spliceClasses(final ClassNode nodeData, final byte[] dataSplice, final String className, final boolean addMethods, final String... methods) {
        if (dataSplice == null) {
            throw new RuntimeException("Class " + className + " not found! This is a FoamFix bug!");
        }
        final Set<String> methodSet = Sets.newHashSet((Object[])methods);
        final List<String> methodList = Lists.newArrayList((Object[])methods);
        final ClassReader readerSplice = new ClassReader(dataSplice);
        final String className2 = className.replace('.', '/');
        final String targetClassName2 = nodeData.name;
        final String targetClassName3 = targetClassName2.replace('/', '.');
        final Remapper remapper = new Remapper() {
            public String map(final String name) {
                return className2.equals(name) ? targetClassName2 : name;
            }
        };
        final ClassNode nodeSplice = new ClassNode();
        readerSplice.accept((ClassVisitor)new ClassRemapper((ClassVisitor)nodeSplice, remapper), 8);
        for (final String s : nodeSplice.interfaces) {
            if (s.contains("IFoamFix")) {
                nodeData.interfaces.add(s);
                System.out.println("Added INTERFACE: " + s);
            }
        }
        for (int i = 0; i < nodeSplice.methods.size(); ++i) {
            if (methodSet.contains(nodeSplice.methods.get(i).name)) {
                final MethodNode mn = nodeSplice.methods.get(i);
                boolean added = false;
                for (int j = 0; j < nodeData.methods.size(); ++j) {
                    if (nodeData.methods.get(j).name.equals(mn.name) && nodeData.methods.get(j).desc.equals(mn.desc)) {
                        final MethodNode oldMn = nodeData.methods.get(j);
                        System.out.println("Spliced in METHOD: " + targetClassName3 + "." + mn.name);
                        nodeData.methods.set(j, mn);
                        if (nodeData.superName != null && nodeData.name.equals(nodeSplice.superName)) {
                            for (final AbstractInsnNode node : mn.instructions) {
                                if (node instanceof MethodInsnNode && node.getOpcode() == 183) {
                                    final MethodInsnNode methodNode = (MethodInsnNode)node;
                                    if (!targetClassName2.equals(methodNode.owner)) {
                                        continue;
                                    }
                                    methodNode.owner = nodeData.superName;
                                }
                            }
                        }
                        oldMn.name = methodList.get(methodList.indexOf(oldMn.name) & 0xFFFFFFFE) + "_foamfix_old";
                        nodeData.methods.add(oldMn);
                        added = true;
                        break;
                    }
                }
                if (!added && addMethods) {
                    System.out.println("Added METHOD: " + targetClassName3 + "." + mn.name);
                    nodeData.methods.add(mn);
                    added = true;
                }
            }
        }
        for (int i = 0; i < nodeSplice.fields.size(); ++i) {
            if (methodSet.contains(nodeSplice.fields.get(i).name)) {
                final FieldNode mn2 = nodeSplice.fields.get(i);
                boolean added = false;
                for (int j = 0; j < nodeData.fields.size(); ++j) {
                    if (nodeData.fields.get(j).name.equals(mn2.name) && nodeData.fields.get(j).desc.equals(mn2.desc)) {
                        System.out.println("Spliced in FIELD: " + targetClassName3 + "." + mn2.name);
                        nodeData.fields.set(j, mn2);
                        added = true;
                        break;
                    }
                }
                if (!added) {
                    System.out.println("Added FIELD: " + targetClassName3 + "." + mn2.name);
                    nodeData.fields.add(mn2);
                    added = true;
                }
            }
        }
        return nodeData;
    }
    
    public static ClassNode replaceClasses(final ClassNode data, final String className) {
        try {
            final byte[] dataSplice = getClassBytes(className);
            return replaceClasses(data, dataSplice, className);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ClassNode replaceClasses(final ClassNode nodeData, final byte[] dataSplice, final String className) {
        System.out.println("replacing " + nodeData.name + " with " + className);
        if (dataSplice == null) {
            throw new RuntimeException("Class " + className + " not found! This is a FoamFix bug!");
        }
        final ClassReader readerSplice = new ClassReader(dataSplice);
        final String className2 = className.replace('.', '/');
        final String targetClassName2 = nodeData.name;
        final String targetClassName3 = targetClassName2.replace('/', '.');
        final Remapper remapper = new Remapper() {
            public String map(final String name) {
                return className2.equals(name) ? targetClassName2 : name;
            }
        };
        final ClassNode nodeSplice = new ClassNode();
        readerSplice.accept((ClassVisitor)new ClassRemapper((ClassVisitor)nodeSplice, remapper), 8);
        return nodeSplice;
    }
    
    public static void init() {
        FoamFixTransformer.patchy.registerHandler(byte[].class, new TransformerHandlerByteArray(FoamFixTransformer.patchy));
        FoamFixTransformer.patchy.registerHandler(ClassNode.class, new TransformerHandlerClassNode(FoamFixTransformer.patchy));
        FoamFixTransformer.patchy.registerHandler(ClassVisitor.class, new TransformerHandlerClassVisitor(FoamFixTransformer.patchy));
        final TransformerHandler<byte[]> handler = FoamFixTransformer.patchy.getHandler(byte[].class);
        final TransformerHandler<ClassNode> handlerCN = FoamFixTransformer.patchy.getHandler(ClassNode.class);
        final TransformerHandler<ClassVisitor> handlerCV = FoamFixTransformer.patchy.getHandler(ClassVisitor.class);
        if (FoamFixShared.config.geSmallPropertyStorage) {
            final boolean compatible = true;
            if (compatible) {
                FoamFixTransformer.patchy.addTransformerId("smallPropertyStorage_v1");
                handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.common.FoamyBlockStateContainer", false, "createState", "createState"), new String[] { "net.minecraft.block.state.BlockStateContainer" });
                handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.common.FoamyExtendedBlockStateContainer", false, "createState", "createState"), new String[] { "net.minecraftforge.common.property.ExtendedBlockState" });
            }
        }
        if (FoamFixShared.config.gePatchChunkSerialization) {
            boolean compatible = true;
            if (FoamFixShared.emitWarningIfPresent("coremod.patchChunkSerialization", FoamFixShared::hasIdPatch, "JustEnoughIDs/NotEnoughIDs")) {
                compatible = false;
            }
            if (FoamFixShared.emitWarningIfPresent("coremod.patchChunkSerialization", FoamFixShared::hasSponge, "SpongeForge")) {
                compatible = false;
            }
            if (compatible) {
                FoamFixTransformer.patchy.addTransformerId("patchChunkSerialization_v1");
                handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.BlockStateContainerSpongeInject", false, "getSerializedSize", "func_186018_a"), new String[] { "net.minecraft.world.chunk.BlockStateContainer" });
            }
        }
        if (FoamFixShared.config.twImmediateLightingUpdates) {
            FoamFixTransformer.patchy.addTransformerId("immediateLightingUpdates_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.client.RenderGlobalImmediateInject", false, "notifyLightSet", "func_174959_b"), new String[] { "net.minecraft.client.renderer.RenderGlobal" });
        }
        if (FoamFixShared.config.clDynamicItemModels) {
            FoamFixTransformer.patchy.addTransformerId("dynamicItemModels_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.client.FoamFixDynamicItemModels", false, "bake", "bake"), new String[] { "net.minecraftforge.client.model.ItemLayerModel" });
        }
        if (FoamFixShared.config.clCheapMinimumLighter) {
            FoamFixTransformer.patchy.addTransformerId("cheapMinimumLighter_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.client.BlockInfoInject", true, "getRawB", "getRawB", "getRawS", "getRawS", "updateAO", "updateAO"), new String[] { "net.minecraftforge.client.model.pipeline.BlockInfo" });
        }
        if (FoamFixShared.config.geBlockPosPatch) {
            boolean compatible = true;
            if (FoamFixShared.emitWarningIfPresent("coremod.optimizedBlockPos", FoamFixShared::hasSponge, "SpongeForge")) {
                compatible = false;
            }
            if (compatible) {
                FoamFixTransformer.patchy.addTransformerId("blockPosPatch_v1");
                handlerCN.add(BlockPosPatch::patchVec3i, "net.minecraft.util.math.Vec3i");
                handlerCV.add(BlockPosPatch::patchOtherClass, new String[0]);
            }
        }
        if (FoamFixShared.config.geFasterEntityLookup) {
            FoamFixTransformer.patchy.addTransformerId("fasterClassInheritanceMultiMap_v1");
            handlerCV.add(new ConstructorReplacingTransformer("net.minecraft.util.ClassInheritanceMultiMap", "pl.asie.foamfix.coremod.common.FoamyClassInheritanceMultiMap", new String[] { "<init>" }), "net.minecraft.world.chunk.Chunk");
        }
        if (FoamFixShared.config.geFasterAirLookup) {
            FoamFixTransformer.patchy.addTransformerId("fasterAirLookup_v1");
            handlerCN.add(new FastAirLookupPatch(), "net.minecraft.item.ItemStack");
        }
        if (FoamFixShared.config.geFasterPropertyComparisons) {
            FoamFixTransformer.patchy.addTransformerId("fasterPropertyComparisons_v2");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.PropertyFasterComparisonsInject$Bool", true, "equals", "equals", "hashCode", "hashCode"), new String[] { "net.minecraft.block.properties.PropertyBool" });
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.PropertyFasterComparisonsInject$Enum", false, "equals", "equals"), new String[] { "net.minecraft.block.properties.PropertyEnum" });
            for (final String s : new String[] { "net.minecraft.block.properties.PropertyInteger", "net.minecraft.block.properties.PropertyEnum" }) {
                handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.CachingHashCodeInject", true, "hashCode", "hashCode", "foamfix_hashCode", "foamfix_hashCode", "foamfix_hashCode_calced", "foamfix_hashCode_calced"), new String[] { s });
            }
        }
        if (FoamFixShared.config.geFasterEntityDataManager) {
            FoamFixTransformer.patchy.addTransformerId("fasterEntityDataManager_v1");
            handlerCN.add(new EntityDataManagerPatch(), "net.minecraft.network.datasync.EntityDataManager");
        }
        FoamFixTransformer.patchy.addTransformerId("disableTextureAnimations_v1");
        handlerCN.add(new ReturnIfBooleanTruePatch("clDisableTextureAnimations", new String[] { "updateAnimations", "func_94248_c" }), "net.minecraft.client.renderer.texture.TextureMap");
        if (FoamFixShared.config.geFasterHopper) {
            FoamFixTransformer.patchy.addTransformerId("fasterHopper_v1");
            handlerCV.add(new ConstructorReplacingTransformer("net.minecraft.tileentity.TileEntityHopper", "pl.asie.foamfix.common.TileEntityFasterHopper", new String[] { "createNewTileEntity", "func_149915_a" }), "net.minecraft.block.BlockHopper");
            FoamFixTransformer.patchy.addTransformerId("tileEntityGetKeyWrap_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.TileEntityGetKeyWrapInject", false, "getKey", "func_190559_a"), new String[] { "net.minecraft.tileentity.TileEntity" });
        }
        if (FoamFixShared.config.geFixWorldEntityCleanup) {
            FoamFixTransformer.patchy.addTransformerId("fixWorldEntityCleanup_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.WorldRemovalInject", true, "foamfix_removeUnloadedEntities", "foamfix_removeUnloadedEntities"), new String[] { "net.minecraft.world.World" });
            handlerCN.add(new WorldServerRemovalPatch(), "net.minecraft.world.WorldServer");
        }
        if (FoamFixShared.config.txEnable) {
            FoamFixTransformer.patchy.addTransformerId("fastTextureAtlasSprite_v1");
            handlerCV.add(new ConstructorReplacingTransformer("net.minecraft.client.renderer.texture.TextureAtlasSprite", "pl.asie.foamfix.client.FastTextureAtlasSprite", new String[] { "makeAtlasSprite", "func_176604_a" }), "net.minecraft.client.renderer.texture.TextureAtlasSprite");
        }
        if (FoamFixShared.config.gbPatchBeds) {
            FoamFixTransformer.patchy.addTransformerId("gbPatchBeds_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.BlockBedInject", false, "neighborChanged", "func_189540_a"), new String[] { "net.minecraft.block.BlockBed" });
        }
        if (FoamFixShared.config.geMobSpawnerCheckSpeed > 2) {
            FoamFixTransformer.patchy.addTransformerId("geMobSpawnerCheckSpeed_v2");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.CachingMobSpawnerLogicInject", false, "isActivated", "func_98279_f", "foamfix_activatedCache", "foamfix_activatedCache", "foamfix_activatedCachePESize", "foamfix_activatedCachePESize", "foamfix_activatedCacheTime", "foamfix_activatedCacheTime", "foamfix_forcedCache", "foamfix_forcedCache", "foamfix_forcedCacheTime", "foamfix_forcedCacheTime"), new String[] { "net.minecraft.tileentity.MobSpawnerBaseLogic" });
        }
        if (FoamFixShared.config.clJeiCreativeSearch) {
            FoamFixTransformer.patchy.addTransformerId("clJeiCreativeSearch_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.patches.jei.SearchTreeJEIManagerInject", false, "onResourceManagerReload", "func_110549_a"), new String[] { "net.minecraft.client.util.SearchTreeManager" });
        }
        if (FoamFixShared.config.clWipeModelCache) {
            FoamFixTransformer.patchy.addTransformerId("wipeModelCache_v1");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.client.VanillaModelWrapperInject", false, "bakeNormal", "bakeNormal"), new String[] { "net.minecraftforge.client.model.ModelLoader$VanillaModelWrapper" });
        }
        if (FoamFixShared.config.clClearCachesOnUnload) {
            FoamFixTransformer.patchy.addTransformerId("clearCachesOnUnload_v2");
            handlerCN.add(data -> spliceClasses(data, "pl.asie.foamfix.coremod.injections.client.AnimationModelBaseClearCacheInject", false, "render", "render"), new String[] { "net.minecraftforge.client.model.animation.AnimationModelBase" });
        }
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] dataOrig) {
        return FoamFixShared.isCoremod ? FoamFixTransformer.patchy.transform(name, transformedName, dataOrig) : dataOrig;
    }
    
    static {
        patchy = new Patchy();
    }
}
