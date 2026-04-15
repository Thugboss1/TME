// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.arcfurnace;

import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import java.util.HashMap;
import blusunrize.immersiveengineering.common.util.compat.jei.MultiblockRecipeWrapper;

public class ArcFurnaceRecipeWrapper extends MultiblockRecipeWrapper
{
    public String specialRecipeType;
    int time;
    int energy;
    private static HashMap<String, Class<? extends ArcFurnaceRecipeWrapper>> dynamicSubclasses;
    
    public ArcFurnaceRecipeWrapper(final ArcFurnaceRecipe recipe) {
        super(recipe);
        final String name = this.getClass().getName();
        final int idx = name.indexOf("ArcFurnaceRecipeWrapper");
        if (idx >= 0 && idx + "ArcFurnaceRecipeWrapper".length() < name.length()) {
            this.specialRecipeType = name.substring(idx + "ArcFurnaceRecipeWrapper".length());
        }
        this.time = recipe.getTotalProcessTime();
        this.energy = recipe.getTotalProcessEnergy() / this.time;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        String s = this.energy + " IF/t";
        minecraft.field_71466_p.func_78276_b(s, 54, 35, 7829367);
        s = Utils.formatDouble(this.time / 20.0f, "0.##") + " Seconds";
        minecraft.field_71466_p.func_78276_b(s, 54, 44, 7829367);
    }
    
    public static ArcFurnaceRecipeWrapper getWrapper(final ArcFurnaceRecipe recipe) {
        if (recipe.specialRecipeType == null) {
            return new ArcFurnaceRecipeWrapper(recipe);
        }
        try {
            return (ArcFurnaceRecipeWrapper)getWrapperClass(recipe.specialRecipeType).getConstructor(ArcFurnaceRecipe.class).newInstance(recipe);
        }
        catch (final Exception e) {
            IELogger.error((Object)("Adding an ArcFurnaceRecipe: " + recipe.specialRecipeType + ", threw an error! Report this!"));
            e.printStackTrace();
            return new ArcFurnaceRecipeWrapper(recipe);
        }
    }
    
    public static Class<? extends ArcFurnaceRecipeWrapper> getWrapperClass(final String subtype) {
        if (subtype == null) {
            return ArcFurnaceRecipeWrapper.class;
        }
        if (ArcFurnaceRecipeWrapper.dynamicSubclasses.containsKey(subtype)) {
            return ArcFurnaceRecipeWrapper.dynamicSubclasses.get(subtype);
        }
        try {
            final Class<? extends ArcFurnaceRecipeWrapper> subWrapper = createSubWrapper(subtype);
            if (subWrapper != null) {
                ArcFurnaceRecipeWrapper.dynamicSubclasses.put(subtype, subWrapper);
                return subWrapper;
            }
        }
        catch (final Exception e) {
            IELogger.error((Object)("The dynamic JEI recipe handler for the ArcFurnace - " + subtype + ", threw an error! Report this!"));
            e.printStackTrace();
        }
        return ArcFurnaceRecipeWrapper.class;
    }
    
    private static Class<? extends ArcFurnaceRecipeWrapper> createSubWrapper(final String subtype) throws Exception {
        final String entitySuperClassName = Type.getInternalName((Class)ArcFurnaceRecipeWrapper.class);
        final String entityProxySubClassName = ArcFurnaceRecipeWrapper.class.getSimpleName().concat(subtype);
        final ClassWriter cw = new ClassWriter(1);
        cw.visit(50, 33, entityProxySubClassName, (String)null, entitySuperClassName, (String[])null);
        cw.visitSource(entityProxySubClassName.concat(".java"), (String)null);
        final String methodDescriptor = "(L" + Type.getInternalName((Class)ArcFurnaceRecipe.class) + ";)V";
        final MethodVisitor mv = cw.visitMethod(1, "<init>", methodDescriptor, (String)null, (String[])null);
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitVarInsn(25, 1);
        mv.visitMethodInsn(183, entitySuperClassName, "<init>", methodDescriptor, false);
        mv.visitInsn(177);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
        cw.visitEnd();
        return (Class<? extends ArcFurnaceRecipeWrapper>)new ProxyClassLoader(Thread.currentThread().getContextClassLoader(), cw.toByteArray()).loadClass(entityProxySubClassName.replaceAll("/", "."));
    }
    
    static {
        ArcFurnaceRecipeWrapper.dynamicSubclasses = new HashMap<String, Class<? extends ArcFurnaceRecipeWrapper>>();
    }
    
    public static class ProxyClassLoader extends ClassLoader
    {
        private byte[] rawClassBytes;
        
        public ProxyClassLoader(final ClassLoader parentClassLoader, final byte[] classBytes) {
            super(parentClassLoader);
            this.rawClassBytes = classBytes;
        }
        
        public Class findClass(final String name) {
            return this.defineClass(name, this.rawClassBytes, 0, this.rawClassBytes.length);
        }
    }
}
