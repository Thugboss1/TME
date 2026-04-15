// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.coremod;

import org.objectweb.asm.commons.Method;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.GeneratorAdapter;
import org.objectweb.asm.MethodVisitor;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.apache.logging.log4j.Logger;
import net.minecraft.launchwrapper.IClassTransformer;

public class KeybindingMigrationHelper implements IClassTransformer
{
    private static final Logger LOGGER;
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (!transformedName.equals("net.minecraft.client.settings.GameSettings")) {
            return basicClass;
        }
        final ClassWriter cw = new ClassWriter(0);
        new ClassReader(basicClass).accept((ClassVisitor)new Visitor((ClassVisitor)cw), 8);
        return cw.toByteArray();
    }
    
    static {
        LOGGER = LogManager.getLogger("Mekanism KeybindingMigrationHelper");
    }
    
    private static class Visitor extends ClassVisitor
    {
        private static final String DATAFIX_SIG = "(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;";
        private String datafixMethodName;
        
        Visitor(final ClassVisitor parent) {
            super(327680, parent);
            this.datafixMethodName = FMLDeobfuscatingRemapper.INSTANCE.mapMethodName("net/minecraft/client/settings/GameSettings", "func_189988_a", "(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;");
            KeybindingMigrationHelper.LOGGER.debug("Looking for " + this.datafixMethodName + "(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;");
        }
        
        public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
            final MethodVisitor visitor = super.visitMethod(access, name, desc, signature, exceptions);
            if (name.equals(this.datafixMethodName) && desc.equals("(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;")) {
                KeybindingMigrationHelper.LOGGER.info("Patching GameSettings.datafix");
                return (MethodVisitor)new GeneratorAdapter(327680, visitor, access, name, desc) {
                    public void visitCode() {
                        super.visitCode();
                        this.loadArg(0);
                        this.invokeStatic(Type.getObjectType("mekanism/common/fixers/KeybindingFixer"), new Method("runFix", "(Lnet/minecraft/nbt/NBTTagCompound;)V"));
                    }
                };
            }
            return visitor;
        }
    }
}
