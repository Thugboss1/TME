// 
// Decompiled by Procyon v0.6.0
// 

package squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore;

import org.objectweb.asm.util.Textifier;
import com.google.common.collect.HashMultimap;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.commons.RemappingMethodAdapter;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.LocalVariableNode;
import java.util.Map;
import java.util.HashMap;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LabelNode;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import java.util.Set;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.File;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.util.TraceMethodVisitor;
import org.objectweb.asm.util.Printer;
import com.google.common.collect.Multimap;

public class ASMHelper
{
    public static InsnComparator insnComparator;
    private static final Multimap<String, String> INTERFACE_LOOKUP_CACHE;
    private static Printer printer;
    private static TraceMethodVisitor methodprinter;
    
    public static String toInternalClassName(final String className) {
        return className.replace('.', '/');
    }
    
    public static boolean isDescriptor(final String descriptor) {
        return descriptor.length() == 1 || (descriptor.startsWith("L") && descriptor.endsWith(";"));
    }
    
    public static String toDescriptor(final String className) {
        return isDescriptor(className) ? className : ("L" + toInternalClassName(className) + ";");
    }
    
    public static String toMethodDescriptor(final String returnType, final String... paramTypes) {
        final StringBuilder paramDescriptors = new StringBuilder();
        for (final String paramType : paramTypes) {
            paramDescriptors.append(toDescriptor(paramType));
        }
        return "(" + paramDescriptors.toString() + ")" + toDescriptor(returnType);
    }
    
    public static ClassNode readClassFromBytes(final byte[] bytes) {
        return readClassFromBytes(bytes, 0);
    }
    
    public static ClassNode readClassFromBytes(final byte[] bytes, final int flags) {
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, flags);
        return classNode;
    }
    
    public static byte[] writeClassToBytes(final ClassNode classNode) {
        return writeClassToBytes(classNode, 1);
    }
    
    public static byte[] writeClassToBytes(final ClassNode classNode, final int flags) {
        if (ObfHelper.isObfuscated() && !ObfHelper.runsAfterDeobfRemapper()) {
            final ClassWriter writer = new ObfRemappingClassWriter(flags);
            classNode.accept((ClassVisitor)writer);
            return writer.toByteArray();
        }
        return writeClassToBytesNoDeobf(classNode, flags);
    }
    
    public static byte[] writeClassToBytesNoDeobf(final ClassNode classNode) {
        return writeClassToBytesNoDeobf(classNode, 1);
    }
    
    public static byte[] writeClassToBytesNoDeobf(final ClassNode classNode, final int flags) {
        final ClassWriter writer = new ClassWriter(flags);
        classNode.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
    
    public static void writeClassToFile(final ClassNode classNode, final File file) throws IOException {
        final FileOutputStream fos = new FileOutputStream(file);
        fos.write(writeClassToBytes(classNode));
        fos.close();
    }
    
    public static InputStream getClassAsStreamFromClassLoader(final String className, final ClassLoader classLoader) {
        return classLoader.getResourceAsStream(className.replace('.', '/') + ".class");
    }
    
    public static ClassReader getClassReaderForClassName(final String className) throws IOException {
        return new ClassReader(getClassAsStreamFromClassLoader(className, ASMHelper.class.getClassLoader()));
    }
    
    public static boolean classHasSuper(final ClassReader classReader) {
        return classReader.getSuperName() != null && !classReader.getSuperName().equals("java/lang/Object");
    }
    
    private static Collection<String> findAllInterfaces(final ClassReader classReader) {
        final Set<String> interfaces = Sets.newHashSet((Object[])classReader.getInterfaces());
        try {
            if (classHasSuper(classReader)) {
                final String className2 = ObfHelper.getInternalClassName(classReader.getSuperName());
                if (ASMHelper.INTERFACE_LOOKUP_CACHE.containsKey((Object)className2)) {
                    interfaces.addAll(ASMHelper.INTERFACE_LOOKUP_CACHE.get((Object)className2));
                }
                else {
                    interfaces.addAll(findAllInterfaces(getClassReaderForClassName(className2)));
                }
            }
        }
        catch (final IOException ex) {}
        ASMHelper.INTERFACE_LOOKUP_CACHE.putAll((Object)classReader.getClassName(), (Iterable)interfaces);
        return interfaces;
    }
    
    public static boolean doesClassImplement(final ClassReader classReader, final String targetInterfaceInternalClassName) {
        if (!ASMHelper.INTERFACE_LOOKUP_CACHE.containsKey((Object)classReader.getClassName())) {
            findAllInterfaces(classReader);
        }
        return ASMHelper.INTERFACE_LOOKUP_CACHE.get((Object)classReader.getClassName()).contains(targetInterfaceInternalClassName);
    }
    
    public static boolean doesClassExtend(final ClassReader classReader, final String targetSuperInternalClassName) {
        if (!classHasSuper(classReader)) {
            return false;
        }
        final String immediateSuperName = ObfHelper.getInternalClassName(classReader.getSuperName());
        if (immediateSuperName.equals(targetSuperInternalClassName)) {
            return true;
        }
        try {
            return doesClassExtend(getClassReaderForClassName(immediateSuperName), targetSuperInternalClassName);
        }
        catch (final IOException ex) {
            return false;
        }
    }
    
    public static boolean isLabelOrLineNumber(final AbstractInsnNode insn) {
        return insn.getType() == 8 || insn.getType() == 15;
    }
    
    public static AbstractInsnNode getOrFindInstructionOfType(final AbstractInsnNode firstInsnToCheck, final int type) {
        return getOrFindInstructionOfType(firstInsnToCheck, type, false);
    }
    
    public static AbstractInsnNode getOrFindInstructionOfType(final AbstractInsnNode firstInsnToCheck, final int type, final boolean reverseDirection) {
        for (AbstractInsnNode instruction = firstInsnToCheck; instruction != null; instruction = (reverseDirection ? instruction.getPrevious() : instruction.getNext())) {
            if (instruction.getType() == type) {
                return instruction;
            }
        }
        return null;
    }
    
    public static AbstractInsnNode getOrFindInstructionWithOpcode(final AbstractInsnNode firstInsnToCheck, final int opcode) {
        return getOrFindInstructionWithOpcode(firstInsnToCheck, opcode, false);
    }
    
    public static AbstractInsnNode getOrFindInstructionWithOpcode(final AbstractInsnNode firstInsnToCheck, final int opcode, final boolean reverseDirection) {
        for (AbstractInsnNode instruction = firstInsnToCheck; instruction != null; instruction = (reverseDirection ? instruction.getPrevious() : instruction.getNext())) {
            if (instruction.getOpcode() == opcode) {
                return instruction;
            }
        }
        return null;
    }
    
    public static AbstractInsnNode getOrFindLabelOrLineNumber(final AbstractInsnNode firstInsnToCheck) {
        return getOrFindInstruction(firstInsnToCheck, false);
    }
    
    public static AbstractInsnNode getOrFindLabelOrLineNumber(final AbstractInsnNode firstInsnToCheck, final boolean reverseDirection) {
        for (AbstractInsnNode instruction = firstInsnToCheck; instruction != null; instruction = (reverseDirection ? instruction.getPrevious() : instruction.getNext())) {
            if (isLabelOrLineNumber(instruction)) {
                return instruction;
            }
        }
        return null;
    }
    
    public static AbstractInsnNode getOrFindInstruction(final AbstractInsnNode firstInsnToCheck) {
        return getOrFindInstruction(firstInsnToCheck, false);
    }
    
    public static AbstractInsnNode getOrFindInstruction(final AbstractInsnNode firstInsnToCheck, final boolean reverseDirection) {
        for (AbstractInsnNode instruction = firstInsnToCheck; instruction != null; instruction = (reverseDirection ? instruction.getPrevious() : instruction.getNext())) {
            if (!isLabelOrLineNumber(instruction)) {
                return instruction;
            }
        }
        return null;
    }
    
    public static AbstractInsnNode findFirstInstruction(final MethodNode method) {
        return getOrFindInstruction(method.instructions.getFirst());
    }
    
    public static AbstractInsnNode findFirstInstructionWithOpcode(final MethodNode method, final int opcode) {
        return getOrFindInstructionWithOpcode(method.instructions.getFirst(), opcode);
    }
    
    public static AbstractInsnNode findLastInstructionWithOpcode(final MethodNode method, final int opcode) {
        return getOrFindInstructionWithOpcode(method.instructions.getLast(), opcode, true);
    }
    
    public static AbstractInsnNode findNextInstruction(final AbstractInsnNode instruction) {
        return getOrFindInstruction(instruction.getNext());
    }
    
    public static AbstractInsnNode findNextInstructionWithOpcode(final AbstractInsnNode instruction, final int opcode) {
        return getOrFindInstructionWithOpcode(instruction.getNext(), opcode);
    }
    
    public static AbstractInsnNode findNextLabelOrLineNumber(final AbstractInsnNode instruction) {
        return getOrFindLabelOrLineNumber(instruction.getNext());
    }
    
    public static AbstractInsnNode findPreviousInstruction(final AbstractInsnNode instruction) {
        return getOrFindInstruction(instruction.getPrevious(), true);
    }
    
    public static AbstractInsnNode findPreviousInstructionWithOpcode(final AbstractInsnNode instruction, final int opcode) {
        return getOrFindInstructionWithOpcode(instruction.getPrevious(), opcode, true);
    }
    
    public static AbstractInsnNode findPreviousLabelOrLineNumber(final AbstractInsnNode instruction) {
        return getOrFindLabelOrLineNumber(instruction.getPrevious(), true);
    }
    
    public static MethodNode findMethodNodeOfClass(final ClassNode classNode, final String methodName, final String methodDesc) {
        for (final MethodNode method : classNode.methods) {
            if (method.name.equals(methodName) && (methodDesc == null || method.desc.equals(methodDesc))) {
                return method;
            }
        }
        return null;
    }
    
    public static MethodNode findMethodNodeOfClass(final ClassNode classNode, final String srgMethodName, final String mcpMethodName, final String methodDesc) {
        for (final MethodNode method : classNode.methods) {
            if ((method.name.equals(srgMethodName) || method.name.equals(mcpMethodName)) && (methodDesc == null || method.desc.equals(methodDesc))) {
                return method;
            }
        }
        return null;
    }
    
    public static boolean isMethodAbstract(final MethodNode method) {
        return (method.access & 0x400) != 0x0;
    }
    
    public static LabelNode findEndLabel(final MethodNode method) {
        for (AbstractInsnNode instruction = method.instructions.getLast(); instruction != null; instruction = instruction.getPrevious()) {
            if (instruction instanceof LabelNode) {
                return (LabelNode)instruction;
            }
        }
        return null;
    }
    
    public static int removeFromInsnListUntil(final InsnList insnList, final AbstractInsnNode startInclusive, final AbstractInsnNode endNotInclusive) {
        AbstractInsnNode insnToRemove = startInclusive;
        int numDeleted = 0;
        while (insnToRemove != null && insnToRemove != endNotInclusive) {
            ++numDeleted;
            insnToRemove = insnToRemove.getNext();
            insnList.remove(insnToRemove.getPrevious());
        }
        return numDeleted;
    }
    
    public static void skipInstructions(final InsnList insnList, final AbstractInsnNode startInclusive, final AbstractInsnNode endNotInclusive) {
        final LabelNode skipLabel = new LabelNode();
        final JumpInsnNode gotoInsn = new JumpInsnNode(167, skipLabel);
        insnList.insertBefore(startInclusive, (AbstractInsnNode)gotoInsn);
        insnList.insertBefore(endNotInclusive, (AbstractInsnNode)skipLabel);
    }
    
    public static AbstractInsnNode move(final AbstractInsnNode start, final int distance) {
        AbstractInsnNode movedTo = start;
        for (int i = 0; i < Math.abs(distance) && movedTo != null; movedTo = ((distance > 0) ? movedTo.getNext() : movedTo.getPrevious()), ++i) {}
        return movedTo;
    }
    
    public static boolean instructionsMatch(final AbstractInsnNode first, final AbstractInsnNode second) {
        return ASMHelper.insnComparator.areInsnsEqual(first, second);
    }
    
    public static boolean patternMatches(final InsnList checkFor, final AbstractInsnNode checkAgainst) {
        return checkForPatternAt(checkFor, checkAgainst).getFirst() != null;
    }
    
    public static InsnList checkForPatternAt(final InsnList checkFor, AbstractInsnNode checkAgainst) {
        final InsnList foundInsnList = new InsnList();
        boolean firstNeedleFound = false;
        AbstractInsnNode lookFor = checkFor.getFirst();
        while (lookFor != null) {
            if (checkAgainst == null) {
                return new InsnList();
            }
            if (isLabelOrLineNumber(lookFor)) {
                lookFor = lookFor.getNext();
            }
            else if (isLabelOrLineNumber(checkAgainst)) {
                if (firstNeedleFound) {
                    foundInsnList.add(checkAgainst);
                }
                checkAgainst = checkAgainst.getNext();
            }
            else {
                if (!instructionsMatch(lookFor, checkAgainst)) {
                    return new InsnList();
                }
                foundInsnList.add(checkAgainst);
                lookFor = lookFor.getNext();
                checkAgainst = checkAgainst.getNext();
                firstNeedleFound = true;
            }
        }
        return foundInsnList;
    }
    
    public static InsnList findAndGetFoundInsnList(final AbstractInsnNode haystackStart, final InsnList needle) {
        final int needleStartOpcode = needle.getFirst().getOpcode();
        for (AbstractInsnNode checkAgainstStart = getOrFindInstructionWithOpcode(haystackStart, needleStartOpcode); checkAgainstStart != null; checkAgainstStart = findNextInstructionWithOpcode(checkAgainstStart, needleStartOpcode)) {
            final InsnList found = checkForPatternAt(needle, checkAgainstStart);
            if (found.getFirst() != null) {
                return found;
            }
        }
        return new InsnList();
    }
    
    public static AbstractInsnNode find(final InsnList haystack, final InsnList needle) {
        return find(haystack.getFirst(), needle);
    }
    
    public static AbstractInsnNode find(final AbstractInsnNode haystackStart, final InsnList needle) {
        if (needle.getFirst() == null) {
            return null;
        }
        final InsnList found = findAndGetFoundInsnList(haystackStart, needle);
        return found.getFirst();
    }
    
    public static AbstractInsnNode find(final InsnList haystack, final AbstractInsnNode needle) {
        return find(haystack.getFirst(), needle);
    }
    
    public static AbstractInsnNode find(final AbstractInsnNode haystackStart, final AbstractInsnNode needle) {
        final InsnList insnList = new InsnList();
        insnList.add(needle);
        return find(haystackStart, insnList);
    }
    
    public static AbstractInsnNode findAndReplace(final InsnList haystack, final InsnList needle, final InsnList replacement) {
        return findAndReplace(haystack, needle, replacement, haystack.getFirst());
    }
    
    public static AbstractInsnNode findAndReplace(final InsnList haystack, final InsnList needle, final InsnList replacement, final AbstractInsnNode haystackStart) {
        final InsnList found = findAndGetFoundInsnList(haystackStart, needle);
        if (found.getFirst() != null) {
            haystack.insertBefore(found.getFirst(), replacement);
            final AbstractInsnNode afterNeedle = found.getLast().getNext();
            removeFromInsnListUntil(haystack, found.getFirst(), afterNeedle);
            return afterNeedle;
        }
        return null;
    }
    
    public static int findAndReplaceAll(final InsnList haystack, final InsnList needle, final InsnList replacement) {
        return findAndReplaceAll(haystack, needle, replacement, haystack.getFirst());
    }
    
    public static int findAndReplaceAll(final InsnList haystack, final InsnList needle, final InsnList replacement, AbstractInsnNode haystackStart) {
        int numReplaced = 0;
        while ((haystackStart = findAndReplace(haystack, needle, cloneInsnList(replacement), haystackStart)) != null) {
            ++numReplaced;
        }
        return numReplaced;
    }
    
    public static InsnList cloneInsnList(final InsnList source) {
        final InsnList clone = new InsnList();
        final Map<LabelNode, LabelNode> labelMap = new HashMap<LabelNode, LabelNode>();
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction instanceof LabelNode) {
                labelMap.put((LabelNode)instruction, new LabelNode());
            }
        }
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            clone.add(instruction.clone((Map)labelMap));
        }
        return clone;
    }
    
    public static LocalVariableNode findLocalVariableOfMethod(final MethodNode method, final String varName, final String varDesc) {
        for (final LocalVariableNode localVar : method.localVariables) {
            if (localVar.name.equals(varName) && localVar.desc.equals(varDesc)) {
                return localVar;
            }
        }
        return null;
    }
    
    public static MethodNode copyAndRenameMethod(final ClassNode classNode, final MethodNode method, final String newMethodName) {
        final MethodVisitor methodCopyVisitor = classNode.visitMethod(method.access, newMethodName, method.desc, method.signature, (String[])method.exceptions.toArray(new String[method.exceptions.size()]));
        method.accept((MethodVisitor)new RemappingMethodAdapter(method.access, method.desc, methodCopyVisitor, (Remapper)new Remapper() {}));
        return (methodCopyVisitor instanceof MethodNode) ? methodCopyVisitor : null;
    }
    
    public static String getInsnListAsString(final InsnList insnList) {
        insnList.accept((MethodVisitor)ASMHelper.methodprinter);
        final StringWriter sw = new StringWriter();
        ASMHelper.printer.print(new PrintWriter(sw));
        ASMHelper.printer.getText().clear();
        return sw.toString();
    }
    
    public static String getMethodAsString(final MethodNode method) {
        method.accept((MethodVisitor)ASMHelper.methodprinter);
        final StringWriter sw = new StringWriter();
        ASMHelper.printer.print(new PrintWriter(sw));
        ASMHelper.printer.getText().clear();
        return sw.toString();
    }
    
    static {
        ASMHelper.insnComparator = new InsnComparator();
        INTERFACE_LOOKUP_CACHE = (Multimap)HashMultimap.create();
        ASMHelper.printer = (Printer)new Textifier();
        ASMHelper.methodprinter = new TraceMethodVisitor(ASMHelper.printer);
    }
}
