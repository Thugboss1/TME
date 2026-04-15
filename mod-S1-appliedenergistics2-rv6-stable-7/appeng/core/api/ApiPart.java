// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import appeng.core.AppEng;
import appeng.api.parts.CableRenderMode;
import appeng.parts.PartPlacement;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.World;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.lang.reflect.Method;
import org.objectweb.asm.tree.MethodInsnNode;
import java.io.InputStream;
import java.io.IOException;
import org.objectweb.asm.ClassReader;
import java.util.Iterator;
import org.objectweb.asm.tree.ClassNode;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.networking.TileCableBus;
import appeng.api.parts.LayerBase;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.commons.RemappingClassAdapter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassWriter;
import appeng.core.AELog;
import java.util.ArrayList;
import java.util.HashMap;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.List;
import java.util.Map;
import appeng.tile.AEBaseTile;
import com.google.common.cache.LoadingCache;
import appeng.api.parts.IPartHelper;

public class ApiPart implements IPartHelper
{
    private final LoadingCache<CacheKey, Class<? extends AEBaseTile>> cache;
    private final Map<Class<?>, String> interfaces2Layer;
    private final List<String> desc;
    
    public ApiPart() {
        this.cache = (LoadingCache<CacheKey, Class<? extends AEBaseTile>>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<CacheKey, Class<? extends AEBaseTile>>() {
            public Class<? extends AEBaseTile> load(final CacheKey key) throws Exception {
                return ApiPart.this.generateCombinedClass(key);
            }
        });
        this.interfaces2Layer = new HashMap<Class<?>, String>();
        this.desc = new ArrayList<String>();
    }
    
    public Class<? extends AEBaseTile> getCombinedInstance(final Class<? extends AEBaseTile> baseClass) {
        if (this.desc.isEmpty()) {
            return baseClass;
        }
        return (Class)this.cache.getUnchecked((Object)new CacheKey((Class)baseClass, (List)this.desc));
    }
    
    private Class<? extends AEBaseTile> generateCombinedClass(final CacheKey cacheKey) {
        final List<String> remainingInterfaces = cacheKey.getInterfaces().subList(1, cacheKey.getInterfaces().size());
        Class<? extends AEBaseTile> parentClass;
        if (!remainingInterfaces.isEmpty()) {
            final CacheKey parentKey = new CacheKey(cacheKey.getBaseClass(), (List)remainingInterfaces);
            parentClass = (Class)this.cache.getUnchecked((Object)parentKey);
        }
        else {
            parentClass = cacheKey.getBaseClass();
        }
        final String interfaceName = cacheKey.getInterfaces().get(0);
        try {
            final Class<?> interfaceClass = Class.forName(interfaceName);
            final String layerImpl = this.interfaces2Layer.get(interfaceClass);
            return this.getClassByDesc(parentClass, layerImpl);
        }
        catch (final Throwable t) {
            AELog.warn("Error loading " + interfaceName, new Object[0]);
            AELog.debug(t);
            return parentClass;
        }
    }
    
    private Class<? extends AEBaseTile> getClassByDesc(final Class<? extends AEBaseTile> baseClass, final String next) {
        final ClassWriter cw = new ClassWriter(1);
        final ClassNode n = this.getReader(next);
        final String originalName = n.name;
        try {
            n.name = n.name + '_' + baseClass.getSimpleName();
            n.superName = baseClass.getName().replace('.', '/');
        }
        catch (final Throwable t) {
            AELog.debug(t);
        }
        for (final MethodNode mn : n.methods) {
            final Iterator<AbstractInsnNode> i = mn.instructions.iterator();
            while (i.hasNext()) {
                this.processNode(i.next(), n.superName);
            }
        }
        final DefaultPackageClassNameRemapper remapper = new DefaultPackageClassNameRemapper();
        remapper.inputOutput.put("appeng/api/parts/LayerBase", n.superName);
        remapper.inputOutput.put(originalName, n.name);
        n.accept((ClassVisitor)new RemappingClassAdapter((ClassVisitor)cw, (Remapper)remapper));
        final byte[] byteArray = cw.toByteArray();
        final int size = byteArray.length;
        final Class clazz = this.loadClass(n.name.replace("/", "."), byteArray);
        try {
            final Object fish = clazz.newInstance();
            boolean hasError = false;
            if (!baseClass.isInstance(fish)) {
                hasError = true;
                AELog.error("Error, Expected layer to implement " + baseClass + " did not.", new Object[0]);
            }
            if (fish instanceof LayerBase) {
                hasError = true;
                AELog.error("Error, Expected layer to NOT implement LayerBase but it DID.", new Object[0]);
            }
            if (!(fish instanceof TileCableBus)) {
                hasError = true;
                AELog.error("Error, Expected layer to implement TileCableBus did not.", new Object[0]);
            }
            if (!(fish instanceof TileEntity)) {
                hasError = true;
                AELog.error("Error, Expected layer to implement TileEntity did not.", new Object[0]);
            }
            if (!hasError) {
                AELog.info("Layer: " + n.name + " loaded successfully - " + size + " bytes", new Object[0]);
            }
        }
        catch (final Throwable t2) {
            AELog.error("Layer: " + n.name + " Failed.", new Object[0]);
            AELog.debug(t2);
        }
        return clazz;
    }
    
    private ClassNode getReader(final String name) {
        final String path = '/' + name.replace(".", "/") + ".class";
        final InputStream is = this.getClass().getResourceAsStream(path);
        try {
            final ClassReader cr = new ClassReader(is);
            final ClassNode cn = new ClassNode();
            cr.accept((ClassVisitor)cn, 8);
            return cn;
        }
        catch (final IOException e) {
            throw new IllegalStateException("Error loading " + name, e);
        }
    }
    
    private void processNode(final AbstractInsnNode next, final String nePar) {
        if (next instanceof MethodInsnNode) {
            final MethodInsnNode min = (MethodInsnNode)next;
            if (min.owner.equals("appeng/api/parts/LayerBase")) {
                min.owner = nePar;
            }
        }
    }
    
    private Class loadClass(final String name, byte[] b) {
        Class clazz = null;
        try {
            final ClassLoader loader = this.getClass().getClassLoader();
            final Class<ClassLoader> root = ClassLoader.class;
            final Class<? extends ClassLoader> cls = loader.getClass();
            final Method defineClassMethod = root.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE);
            final Method runTransformersMethod = cls.getDeclaredMethod("runTransformers", String.class, String.class, byte[].class);
            runTransformersMethod.setAccessible(true);
            defineClassMethod.setAccessible(true);
            try {
                final Object[] argsA = { name, name, b };
                b = (byte[])runTransformersMethod.invoke(loader, argsA);
                final Object[] args = { name, b, 0, b.length };
                clazz = (Class)defineClassMethod.invoke(loader, args);
            }
            finally {
                runTransformersMethod.setAccessible(false);
                defineClassMethod.setAccessible(false);
            }
        }
        catch (final Exception e) {
            AELog.debug(e);
            throw new IllegalStateException("Unable to manage part API.", e);
        }
        return clazz;
    }
    
    @Override
    public boolean registerNewLayer(final String layer, final String layerInterface) {
        try {
            final Class<?> layerInterfaceClass = Class.forName(layerInterface);
            if (this.interfaces2Layer.get(layerInterfaceClass) == null) {
                this.interfaces2Layer.put(layerInterfaceClass, layer);
                this.desc.add(layerInterface);
                return true;
            }
            AELog.info("Layer " + layer + " not registered, " + layerInterface + " already has a layer.", new Object[0]);
        }
        catch (final Throwable t) {}
        return false;
    }
    
    @Override
    public EnumActionResult placeBus(final ItemStack is, final BlockPos pos, final EnumFacing side, final EntityPlayer player, final EnumHand hand, final World w) {
        return PartPlacement.place(is, pos, side, player, hand, w, PartPlacement.PlaceType.PLACE_ITEM, 0);
    }
    
    @Override
    public CableRenderMode getCableRenderMode() {
        return AppEng.proxy.getRenderMode();
    }
    
    private static class DefaultPackageClassNameRemapper extends Remapper
    {
        private final HashMap<String, String> inputOutput;
        
        private DefaultPackageClassNameRemapper() {
            this.inputOutput = new HashMap<String, String>();
        }
        
        public String map(final String typeName) {
            final String o = this.inputOutput.get(typeName);
            if (o == null) {
                return typeName;
            }
            return o;
        }
    }
    
    private static class CacheKey
    {
        private final Class<? extends AEBaseTile> baseClass;
        private final List<String> interfaces;
        
        private CacheKey(final Class<? extends AEBaseTile> baseClass, final List<String> interfaces) {
            this.baseClass = baseClass;
            this.interfaces = (List<String>)ImmutableList.copyOf((Collection)interfaces);
        }
        
        private Class<? extends AEBaseTile> getBaseClass() {
            return this.baseClass;
        }
        
        private List<String> getInterfaces() {
            return this.interfaces;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return this.baseClass.equals(cacheKey.baseClass) && this.interfaces.equals(cacheKey.interfaces);
        }
        
        @Override
        public int hashCode() {
            int result = this.baseClass.hashCode();
            result = 31 * result + this.interfaces.hashCode();
            return result;
        }
    }
}
