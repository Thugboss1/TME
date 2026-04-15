// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import java.util.ArrayList;
import java.io.IOException;
import com.bloodnbonesgaming.bnbgamingcore.core.BNBGamingCorePlugin;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ObfHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import org.objectweb.asm.ClassReader;
import java.util.List;

public class ClassExtensionHelper
{
    private static String currentClass;
    private static final List<String> superclasses;
    
    public static boolean doesClassExtend(final String className, final String targetSuperInternalClassName, final byte[] basicClass) {
        if (!className.equals(ClassExtensionHelper.currentClass)) {
            ClassExtensionHelper.currentClass = className;
            fillSuperclassArray(basicClass);
        }
        return ClassExtensionHelper.superclasses.contains(targetSuperInternalClassName);
    }
    
    private static void fillSuperclassArray(final byte[] basicClass) {
        ClassExtensionHelper.superclasses.clear();
        try {
            ClassReader classReader = new ClassReader(basicClass);
            while (classReader != null && ASMHelper.classHasSuper(classReader)) {
                final String immediateSuperName = classReader.getSuperName();
                ClassExtensionHelper.superclasses.add(immediateSuperName);
                try {
                    classReader = ASMHelper.getClassReaderForClassName(ObfHelper.getInternalClassName(immediateSuperName));
                }
                catch (final IOException e) {
                    BNBGamingCorePlugin.log.debug("Caught IOException while creating ClassReader for " + ObfHelper.getInternalClassName(immediateSuperName));
                    break;
                }
            }
        }
        catch (final Exception e2) {
            BNBGamingCorePlugin.log.debug("Caught Exception while attempting to get class extensions for " + ClassExtensionHelper.currentClass);
        }
    }
    
    static {
        superclasses = new ArrayList<String>();
    }
}
