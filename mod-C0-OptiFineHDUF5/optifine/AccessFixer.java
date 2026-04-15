// 
// Decompiled by Procyon v0.6.0
// 

package optifine;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;

public class AccessFixer
{
    public static void fixMemberAccess(final ClassNode classOld, final ClassNode classNew) {
        final List<FieldNode> fieldsOld = classOld.fields;
        final List<FieldNode> fieldsNew = classNew.fields;
        final Map<String, FieldNode> mapFieldsOld = getMapFields(fieldsOld);
        for (final FieldNode fieldNew : fieldsNew) {
            final String idNew = fieldNew.name;
            final FieldNode fieldOld = mapFieldsOld.get(idNew);
            if (fieldOld == null) {
                continue;
            }
            if (fieldNew.access == fieldOld.access) {
                continue;
            }
            fieldNew.access = combineAccess(fieldNew.access, fieldOld.access);
        }
        final List<MethodNode> methodsOld = classOld.methods;
        final List<MethodNode> methodsNew = classNew.methods;
        final Map<String, MethodNode> mapMethodsOld = getMapMethods(methodsOld);
        for (final MethodNode methodNew : methodsNew) {
            final String idNew2 = String.valueOf(methodNew.name) + methodNew.desc;
            final MethodNode methodOld = mapMethodsOld.get(idNew2);
            if (methodOld == null) {
                continue;
            }
            if (methodNew.access == methodOld.access) {
                continue;
            }
            methodNew.access = combineAccess(methodNew.access, methodOld.access);
        }
        final List<InnerClassNode> innerClassesOld = classOld.innerClasses;
        final List<InnerClassNode> innerClassesNew = classNew.innerClasses;
        final Map<String, InnerClassNode> mapInnerClassesOld = getMapInnerClasses(innerClassesOld);
        for (final InnerClassNode innerClassNew : innerClassesNew) {
            final String idNew3 = innerClassNew.name;
            final InnerClassNode innerClassOld = mapInnerClassesOld.get(idNew3);
            if (innerClassOld == null) {
                continue;
            }
            if (innerClassNew.access == innerClassOld.access) {
                continue;
            }
            final int accessNew = combineAccess(innerClassNew.access, innerClassOld.access);
            innerClassNew.access = accessNew;
        }
        if (classNew.access != classOld.access) {
            final int accessClassNew = combineAccess(classNew.access, classOld.access);
            classNew.access = accessClassNew;
        }
    }
    
    private static int combineAccess(final int access, final int access2) {
        if (access == access2) {
            return access;
        }
        final int MASK_ACCESS = 7;
        int accessClean = access & ~MASK_ACCESS;
        if (!isSet(access, 16) || !isSet(access2, 16)) {
            accessClean &= 0xFFFFFFEF;
        }
        if (isSet(access, 1) || isSet(access2, 1)) {
            return accessClean | 0x1;
        }
        if (isSet(access, 4) || isSet(access2, 4)) {
            return accessClean | 0x4;
        }
        if (isSet(access, 2) || isSet(access2, 2)) {
            return accessClean | 0x2;
        }
        return accessClean;
    }
    
    private static boolean isSet(final int access, final int flag) {
        return (access & flag) != 0x0;
    }
    
    public static Map<String, FieldNode> getMapFields(final List<FieldNode> fields) {
        final Map<String, FieldNode> map = new LinkedHashMap<String, FieldNode>();
        for (final FieldNode fieldNode : fields) {
            final String id = fieldNode.name;
            map.put(id, fieldNode);
        }
        return map;
    }
    
    public static Map<String, MethodNode> getMapMethods(final List<MethodNode> methods) {
        final Map<String, MethodNode> map = new LinkedHashMap<String, MethodNode>();
        for (final MethodNode methodNode : methods) {
            final String id = String.valueOf(methodNode.name) + methodNode.desc;
            map.put(id, methodNode);
        }
        return map;
    }
    
    public static Map<String, InnerClassNode> getMapInnerClasses(final List<InnerClassNode> innerClasses) {
        final Map<String, InnerClassNode> map = new LinkedHashMap<String, InnerClassNode>();
        for (final InnerClassNode innerClassNode : innerClasses) {
            final String id = innerClassNode.name;
            map.put(id, innerClassNode);
        }
        return map;
    }
}
